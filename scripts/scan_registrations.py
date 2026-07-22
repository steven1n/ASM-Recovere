#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
ASM-Recovere 注册调用扫描器 (纯Python, 零依赖)
------------------------------------------------
在 scan_bytecode.py 的基础上，进一步解析方法体的 Code 属性，
提取 INVOKESTATIC / INVOKEVIRTUAL 指令中调用了 GameRegistry / NetworkRegistry /
LanguageRegistry / EntityRegistry 等 Forge 注册API的位置。

目的：找出"游戏内容注册骨架"—— 谁在什么地方注册了什么 Block/Item/Entity/Packet，
这是恢复"内容清单"的关键数据，无法从类的静态结构（继承/字段/方法签名）里得到，
必须解析方法体的字节码指令。

用法:
    python3 scan_registrations.py /path/to/unpacked_classes_dir

输出（当前目录下）:
    registration_calls.csv   —— (调用者类, 调用者方法, 被调用的注册API, 目标描述符)
    registration_summary.txt —— 按API分类的摘要
"""

import os
import sys
import struct
import csv
from collections import defaultdict

CONSTANT_Utf8 = 1
CONSTANT_Integer = 3
CONSTANT_Float = 4
CONSTANT_Long = 5
CONSTANT_Double = 6
CONSTANT_Class = 7
CONSTANT_String = 8
CONSTANT_Fieldref = 9
CONSTANT_Methodref = 10
CONSTANT_InterfaceMethodref = 11
CONSTANT_NameAndType = 12
CONSTANT_MethodHandle = 15
CONSTANT_MethodType = 16
CONSTANT_InvokeDynamic = 18
DOUBLE_SLOT_TAGS = {CONSTANT_Long, CONSTANT_Double}

# 我们关心的、通常意味着"注册游戏内容"的类名关键字（内部名，用 / 分隔）
# 注意：这里刻意去掉了泛用的 "TileEntity" 关键词——它会把继承链上对父类构造函数的
# super()调用也误判为"注册调用"，噪音远大于信号。真正有价值的注册API通常来自
# GameRegistry / NetworkRegistry / LanguageRegistry / EntityRegistry / ClientRegistry。
INTERESTING_OWNER_KEYWORDS = [
    "GameRegistry",
    "NetworkRegistry",
    "LanguageRegistry",
    "EntityRegistry",
    "ClientRegistry",
    "MinecraftForge",       # EVENT_BUS.register 等
    "FMLCommonHandler",
    "RenderingRegistry",    # 1.7.10常见的渲染器注册API
]

# 我们只关心"方法调用"，不关心构造函数调用(<init>)——构造函数调用绝大多数是
# 继承链上的 super() 调用，跟"注册游戏内容"无关，会严重稀释真实的注册调用信号。
EXCLUDE_METHOD_NAMES = {"<init>", "<clinit>"}

# 调用指令的 opcode（我们只关心方法调用相关的4种）
OP_INVOKEVIRTUAL = 0xB6
OP_INVOKESPECIAL = 0xB7
OP_INVOKESTATIC = 0xB8
OP_INVOKEINTERFACE = 0xB9
OP_INVOKEDYNAMIC = 0xBA

# 各指令后面跟随的额外操作数字节数（不含指令本身的1字节）
# 我们不需要完整的指令表，只需要能"跳过"每条指令走到下一条，
# 所以要对全部256种opcode的操作数长度有基本覆盖。
# 这里使用JVM规范 Table 6.5 的操作数长度表（-1表示可变长度，需要特殊处理）
FIXED_OPERAND_SIZE = {
    0x00: 0, 0x01: 0, 0x02: 0, 0x03: 0, 0x04: 0, 0x05: 0, 0x06: 0, 0x07: 0, 0x08: 0,
    0x09: 0, 0x0a: 0, 0x0b: 0, 0x0c: 0, 0x0d: 0, 0x0e: 0, 0x0f: 0,
    0x10: 1, 0x11: 2, 0x12: 1, 0x13: 2, 0x14: 2,
    0x15: 1, 0x16: 1, 0x17: 1, 0x18: 1, 0x19: 1,
    0x1a: 0, 0x1b: 0, 0x1c: 0, 0x1d: 0,
    0x1e: 0, 0x1f: 0, 0x20: 0, 0x21: 0,
    0x22: 0, 0x23: 0, 0x24: 0, 0x25: 0,
    0x26: 0, 0x27: 0, 0x28: 0, 0x29: 0,
    0x2a: 0, 0x2b: 0, 0x2c: 0, 0x2d: 0,
    0x2e: 0, 0x2f: 0, 0x30: 0, 0x31: 0,
    0x32: 0, 0x33: 0, 0x34: 0, 0x35: 0,
    0x36: 1, 0x37: 1, 0x38: 1, 0x39: 1, 0x3a: 1,
    0x3b: 0, 0x3c: 0, 0x3d: 0, 0x3e: 0,
    0x3f: 0, 0x40: 0, 0x41: 0, 0x42: 0,
    0x43: 0, 0x44: 0, 0x45: 0, 0x46: 0,
    0x47: 0, 0x48: 0, 0x49: 0, 0x4a: 0,
    0x4b: 0, 0x4c: 0, 0x4d: 0, 0x4e: 0,
    0x4f: 0, 0x50: 0, 0x51: 0, 0x52: 0,
    0x53: 0, 0x54: 0, 0x55: 0, 0x56: 0,
    0x57: 0, 0x58: 0, 0x59: 0, 0x5a: 0,
    0x5b: 0, 0x5c: 0, 0x5d: 0, 0x5e: 0,
    0x5f: 0, 0x60: 0, 0x61: 0, 0x62: 0,
    0x63: 0, 0x64: 0, 0x65: 0, 0x66: 0,
    0x67: 0, 0x68: 0, 0x69: 0, 0x6a: 0,
    0x6b: 0, 0x6c: 0, 0x6d: 0, 0x6e: 0,
    0x6f: 0, 0x70: 0, 0x71: 0, 0x72: 0,
    0x73: 0, 0x74: 0, 0x75: 0, 0x76: 0,
    0x77: 0, 0x78: 0, 0x79: 0, 0x7a: 0,
    0x7b: 0, 0x7c: 0, 0x7d: 0, 0x7e: 0,
    0x7f: 0, 0x80: 0, 0x81: 0, 0x82: 0,
    0x83: 0, 0x84: 2, 0x85: 0, 0x86: 0,
    0x87: 0, 0x88: 0, 0x89: 0, 0x8a: 0,
    0x8b: 0, 0x8c: 0, 0x8d: 0, 0x8e: 0,
    0x8f: 0, 0x90: 0, 0x91: 0, 0x92: 0,
    0x93: 0, 0x94: 0, 0x95: 0, 0x96: 0,
    0x97: 0, 0x98: 0, 0x99: 2, 0x9a: 2,
    0x9b: 2, 0x9c: 2, 0x9d: 2, 0x9e: 2,
    0x9f: 2, 0xa0: 2, 0xa1: 2, 0xa2: 2,
    0xa3: 2, 0xa4: 2, 0xa5: 2, 0xa6: 2,
    0xa7: 2, 0xa8: 2,
    0xa9: 1,
    # 0xaa (tableswitch), 0xab (lookupswitch) 是可变长度，特殊处理
    0xac: 0, 0xad: 0, 0xae: 0, 0xaf: 0,
    0xb0: 0, 0xb1: 0,
    0xb2: 2, 0xb3: 2, 0xb4: 2, 0xb5: 2,
    0xb6: 2, 0xb7: 2, 0xb8: 2,
    0xb9: 4,  # invokeinterface: 2字节索引 + 1字节count + 1字节0
    0xba: 4,  # invokedynamic: 2字节索引 + 2字节0
    0xbb: 2, 0xbc: 1, 0xbd: 2,
    0xbe: 0, 0xbf: 0,
    0xc0: 2, 0xc1: 2,
    0xc2: 0, 0xc3: 0,
    0xc4: -2,  # wide，特殊处理（后面跟一个opcode+操作数，长度依赖被修饰的指令）
    0xc5: 3,   # multianewarray
    0xc6: 2, 0xc7: 2,
    0xc8: 4, 0xc9: 4,
}


class ClassFileReader:
    def __init__(self, data: bytes):
        self.data = data
        self.pos = 0

    def u1(self):
        v = self.data[self.pos]
        self.pos += 1
        return v

    def u2(self):
        v = struct.unpack_from(">H", self.data, self.pos)[0]
        self.pos += 2
        return v

    def u4(self):
        v = struct.unpack_from(">I", self.data, self.pos)[0]
        self.pos += 4
        return v

    def bytes_(self, n):
        v = self.data[self.pos:self.pos + n]
        self.pos += n
        return v


def parse_constant_pool(r: ClassFileReader):
    count = r.u2()
    pool = {}
    idx = 1
    while idx < count:
        tag = r.u1()
        if tag == CONSTANT_Utf8:
            length = r.u2()
            raw = r.bytes_(length)
            try:
                text = raw.decode("utf-8")
            except UnicodeDecodeError:
                text = raw.decode("utf-8", errors="replace")
            pool[idx] = ("Utf8", text)
        elif tag == CONSTANT_Class:
            pool[idx] = ("Class", r.u2())
        elif tag == CONSTANT_String:
            pool[idx] = ("String", r.u2())
        elif tag in (CONSTANT_Fieldref, CONSTANT_Methodref, CONSTANT_InterfaceMethodref):
            class_index = r.u2()
            nat_index = r.u2()
            pool[idx] = ("Ref", tag, class_index, nat_index)
        elif tag == CONSTANT_NameAndType:
            name_index = r.u2()
            desc_index = r.u2()
            pool[idx] = ("NameAndType", name_index, desc_index)
        elif tag == CONSTANT_Integer:
            r.u4(); pool[idx] = ("Integer",)
        elif tag == CONSTANT_Float:
            r.u4(); pool[idx] = ("Float",)
        elif tag == CONSTANT_Long:
            r.u4(); r.u4(); pool[idx] = ("Long",)
        elif tag == CONSTANT_Double:
            r.u4(); r.u4(); pool[idx] = ("Double",)
        elif tag == CONSTANT_MethodHandle:
            r.u1(); r.u2(); pool[idx] = ("MethodHandle",)
        elif tag == CONSTANT_MethodType:
            r.u2(); pool[idx] = ("MethodType",)
        elif tag == CONSTANT_InvokeDynamic:
            r.u2(); r.u2(); pool[idx] = ("InvokeDynamic",)
        else:
            raise ValueError(f"未知常量池tag: {tag}")

        idx += 2 if tag in DOUBLE_SLOT_TAGS else 1
    return pool


def resolve_utf8(pool, index):
    e = pool.get(index)
    return e[1] if e and e[0] == "Utf8" else None


def resolve_class_name(pool, class_index):
    e = pool.get(class_index)
    if e is None or e[0] != "Class":
        return None
    return resolve_utf8(pool, e[1])


def resolve_methodref(pool, ref_index):
    """返回 (owner_internal_name, method_name, method_descriptor) 或 None"""
    e = pool.get(ref_index)
    if e is None or e[0] != "Ref":
        return None
    _, tag, class_index, nat_index = e
    owner = resolve_class_name(pool, class_index)
    nat = pool.get(nat_index)
    if nat is None or nat[0] != "NameAndType":
        return None
    name = resolve_utf8(pool, nat[1])
    desc = resolve_utf8(pool, nat[2])
    return owner, name, desc


def skip_switch_padding(r: ClassFileReader, instr_start_pos):
    """tableswitch/lookupswitch 指令后面有0~3字节padding，让操作数从4字节对齐开始"""
    offset_from_start = r.pos - instr_start_pos
    padding = (4 - (offset_from_start % 4)) % 4
    r.pos += padding


def scan_code_for_calls(code_bytes, pool):
    """在方法的Code字节数组里线性扫描，提取所有invoke*指令调用的方法引用"""
    calls = []
    r = ClassFileReader(code_bytes)
    n = len(code_bytes)
    while r.pos < n:
        instr_start = r.pos
        opcode = r.u1()

        if opcode in (0xaa, 0xab):  # tableswitch / lookupswitch，可变长度，特殊处理
            skip_switch_padding(r, instr_start)
            if opcode == 0xaa:  # tableswitch
                default = r.u4()
                low = struct.unpack(">i", struct.pack(">I", r.u4()))[0]
                high = struct.unpack(">i", struct.pack(">I", r.u4()))[0]
                count = high - low + 1
                if count > 0:
                    r.pos += 4 * count
            else:  # lookupswitch
                default = r.u4()
                npairs = r.u4()
                r.pos += 8 * npairs
            continue

        if opcode == 0xc4:  # wide
            modified_opcode = r.u1()
            if modified_opcode == 0x84:  # iinc
                r.pos += 4
            else:
                r.pos += 2
            continue

        operand_size = FIXED_OPERAND_SIZE.get(opcode, 0)

        if opcode in (OP_INVOKEVIRTUAL, OP_INVOKESPECIAL, OP_INVOKESTATIC):
            index = r.u2()
            resolved = resolve_methodref(pool, index)
            if resolved:
                calls.append(resolved)
        elif opcode == OP_INVOKEINTERFACE:
            index = r.u2()
            r.u1(); r.u1()  # count + 0
            resolved = resolve_methodref(pool, index)
            if resolved:
                calls.append(resolved)
        elif opcode == OP_INVOKEDYNAMIC:
            r.u2(); r.u2()
        else:
            r.pos += operand_size

    return calls


def parse_attributes_for_code(r: ClassFileReader, pool, count):
    """解析attributes，找到Code属性并返回其code字节数组；其余属性跳过"""
    code_bytes = None
    for _ in range(count):
        name_index = r.u2()
        length = r.u4()
        attr_name = resolve_utf8(pool, name_index)
        start_pos = r.pos
        if attr_name == "Code":
            r.u2()  # max_stack
            r.u2()  # max_locals
            code_length = r.u4()
            code_bytes = r.bytes_(code_length)
            # Code属性内部还有异常表和子属性，我们不需要，直接跳到Code属性总长度结束处
        r.pos = start_pos + length
    return code_bytes


def parse_class_file_for_registrations(filepath):
    with open(filepath, "rb") as f:
        data = f.read()

    r = ClassFileReader(data)
    magic = r.u4()
    if magic != 0xCAFEBABE:
        raise ValueError(f"不是有效class文件: {filepath}")

    r.u2(); r.u2()  # minor, major version
    pool = parse_constant_pool(r)

    r.u2()  # access_flags
    this_class_index = r.u2()
    r.u2()  # super_class_index
    this_class = resolve_class_name(pool, this_class_index)
    this_class_readable = this_class.replace('/', '.') if this_class else "?"

    interfaces_count = r.u2()
    for _ in range(interfaces_count):
        r.u2()

    fields_count = r.u2()
    for _ in range(fields_count):
        r.u2()  # access_flags
        r.u2()  # name_index
        r.u2()  # descriptor_index  <- 此前遗漏了这一读取，导致后续全部错位
        attr_count = r.u2()
        parse_attributes_for_code(r, pool, attr_count)  # 字段没有Code，但走同样的跳过逻辑安全

    results = []
    methods_count = r.u2()
    for _ in range(methods_count):
        r.u2()  # access_flags
        m_name_index = r.u2()
        r.u2()  # descriptor_index
        m_name = resolve_utf8(pool, m_name_index)
        attr_count = r.u2()
        code_bytes = parse_attributes_for_code(r, pool, attr_count)
        if code_bytes:
            calls = scan_code_for_calls(code_bytes, pool)
            for owner, method_name, method_desc in calls:
                if method_name in EXCLUDE_METHOD_NAMES:
                    continue
                if owner and any(kw in owner for kw in INTERESTING_OWNER_KEYWORDS):
                    results.append({
                        "caller_class": this_class_readable,
                        "caller_method": m_name,
                        "target_owner": owner.replace('/', '.'),
                        "target_method": method_name,
                        "target_descriptor": method_desc,
                    })

    return results


def scan_directory(root_dir):
    all_results = []
    errors = []
    root_dir = os.path.abspath(root_dir)

    class_files = []
    for dirpath, _, filenames in os.walk(root_dir):
        for fn in filenames:
            if fn.endswith(".class"):
                class_files.append(os.path.join(dirpath, fn))

    print(f"发现 {len(class_files)} 个 .class 文件，开始扫描注册调用...")
    for i, filepath in enumerate(class_files):
        if i % 500 == 0 and i > 0:
            print(f"  已处理 {i}/{len(class_files)}...")
        try:
            results = parse_class_file_for_registrations(filepath)
            all_results.extend(results)
        except Exception as e:
            errors.append({"file": filepath, "error": str(e)})

    return all_results, errors


def write_outputs(results, errors, out_dir):
    os.makedirs(out_dir, exist_ok=True)

    csv_path = os.path.join(out_dir, "registration_calls.csv")
    with open(csv_path, "w", encoding="utf-8", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["caller_class", "caller_method", "target_owner", "target_method", "target_descriptor"])
        for r in results:
            writer.writerow([r["caller_class"], r["caller_method"], r["target_owner"], r["target_method"], r["target_descriptor"]])

    summary_path = os.path.join(out_dir, "registration_summary.txt")
    by_api = defaultdict(int)
    by_caller = defaultdict(set)
    for r in results:
        key = f"{r['target_owner']}.{r['target_method']}"
        by_api[key] += 1
        by_caller[r["caller_class"]].add(key)

    with open(summary_path, "w", encoding="utf-8") as f:
        f.write(f"总注册相关调用点数: {len(results)}\n")
        f.write(f"解析失败数: {len(errors)}\n")
        f.write("=" * 60 + "\n")
        f.write("按API方法统计调用次数:\n")
        for api, cnt in sorted(by_api.items(), key=lambda kv: -kv[1]):
            f.write(f"  {api}: {cnt}次\n")
        f.write("=" * 60 + "\n")
        f.write("按调用者类统计（谁调用了注册API，及调用了哪些）:\n")
        for caller, apis in sorted(by_caller.items(), key=lambda kv: -len(kv[1])):
            f.write(f"  {caller}: {len(apis)}种API调用\n")
            for api in sorted(apis):
                f.write(f"      - {api}\n")

    return csv_path, summary_path


def main():
    if len(sys.argv) < 2:
        print("用法: python3 scan_registrations.py /path/to/unpacked_classes_dir")
        sys.exit(1)

    root = sys.argv[1]
    if not os.path.isdir(root):
        print(f"错误: 目录不存在: {root}")
        sys.exit(1)

    results, errors = scan_directory(root)
    out_dir = os.path.join(os.getcwd(), "registration_scan_output")
    csv_path, summary_path = write_outputs(results, errors, out_dir)

    print(f"\n[完成] 提取到 {len(results)} 条注册相关调用，解析失败 {len(errors)} 个文件")
    if errors:
        print("失败示例（最多5个）:")
        for e in errors[:5]:
            print(f"  {e['file']}: {e['error']}")
    print(f"\n输出文件:\n  - {csv_path}\n  - {summary_path}")
    print("\n请把这两个文件都发给我。")


if __name__ == "__main__":
    main()