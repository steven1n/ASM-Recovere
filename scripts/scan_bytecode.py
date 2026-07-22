#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
ASM-Recovere 字节码结构扫描器 (纯Python实现，零依赖)
------------------------------------------------------
直接解析 JVM .class 文件的二进制格式（常量池/字段表/方法表/注解），
不依赖反编译产物、不需要安装 Java/Maven/Gradle/ASM库。

原理：手工实现 .class 文件格式解析器（JVM Spec 4.1节），提取：
  - 类名、超类、实现的接口
  - 字段签名（含类型）
  - 方法签名（含参数/返回类型）
  - 类级注解（RuntimeVisibleAnnotations），用于识别 @Mod / @SidedProxy 等
  - access_flags（public/final/interface/abstract/synthetic等）

为什么不直接读.kt反编译源码：Kotlin语法复杂（companion/扩展函数/内联），
反编译器的猜测可能失真；.class字节码的类型签名是编译器生成的真值，
100%准确，适合做结构性分析（继承图/依赖图/接口实现图）。

用法:
    python3 scan_bytecode.py /path/to/unpacked_classes_dir

    /path/to/unpacked_classes_dir 应指向解压jar后包含 .class 文件的目录
    （即你项目里的 unpacked/ 目录，注意不是 decompile/）

输出（当前目录下）:
    bytecode_structure.json   完整结构化数据：每个类的超类/接口/字段/方法/注解
    inheritance_edges.csv     继承关系边表 (子类, 父类)
    interface_edges.csv       接口实现边表 (类, 接口)
    dependency_edges.csv      类型依赖边表 (类, 依赖的类型) —— 用于聚合成包依赖图
"""

import os
import sys
import struct
import json
import csv
from collections import defaultdict

# ---------- 常量池 tag 定义 (JVM Spec Table 4.4-A) ----------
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

# 这些 tag 在常量池中占用 2 个 slot（JVM 规范的历史遗留怪癖）
DOUBLE_SLOT_TAGS = {CONSTANT_Long, CONSTANT_Double}

ACC_PUBLIC = 0x0001
ACC_FINAL = 0x0010
ACC_SUPER = 0x0020
ACC_INTERFACE = 0x0200
ACC_ABSTRACT = 0x0400
ACC_SYNTHETIC = 0x1000
ACC_ANNOTATION = 0x2000
ACC_ENUM = 0x4000


class ClassFileParseError(Exception):
    pass


class ClassFileReader:
    """对单个 .class 文件的字节流做顺序读取"""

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

    def skip(self, n):
        self.pos += n


def parse_constant_pool(r: ClassFileReader):
    """解析常量池，返回 index -> parsed_entry 的字典（1-indexed，index 0 保留不用）"""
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
                # Java的Modified UTF-8在极少数情况下会踩到坑，容错处理
                text = raw.decode("utf-8", errors="replace")
            pool[idx] = ("Utf8", text)
        elif tag == CONSTANT_Class:
            name_index = r.u2()
            pool[idx] = ("Class", name_index)
        elif tag == CONSTANT_String:
            string_index = r.u2()
            pool[idx] = ("String", string_index)
        elif tag in (CONSTANT_Fieldref, CONSTANT_Methodref, CONSTANT_InterfaceMethodref):
            class_index = r.u2()
            name_and_type_index = r.u2()
            pool[idx] = ("Ref", class_index, name_and_type_index)
        elif tag == CONSTANT_NameAndType:
            name_index = r.u2()
            descriptor_index = r.u2()
            pool[idx] = ("NameAndType", name_index, descriptor_index)
        elif tag == CONSTANT_Integer:
            r.u4()
            pool[idx] = ("Integer",)
        elif tag == CONSTANT_Float:
            r.u4()
            pool[idx] = ("Float",)
        elif tag == CONSTANT_Long:
            r.u4(); r.u4()
            pool[idx] = ("Long",)
        elif tag == CONSTANT_Double:
            r.u4(); r.u4()
            pool[idx] = ("Double",)
        elif tag == CONSTANT_MethodHandle:
            r.u1(); r.u2()
            pool[idx] = ("MethodHandle",)
        elif tag == CONSTANT_MethodType:
            r.u2()
            pool[idx] = ("MethodType",)
        elif tag == CONSTANT_InvokeDynamic:
            r.u2(); r.u2()
            pool[idx] = ("InvokeDynamic",)
        else:
            raise ClassFileParseError(f"未知的常量池tag: {tag} (位置idx={idx})")

        if tag in DOUBLE_SLOT_TAGS:
            idx += 2
        else:
            idx += 1
    return pool


def resolve_utf8(pool, index):
    entry = pool.get(index)
    if entry is None:
        return None
    if entry[0] == "Utf8":
        return entry[1]
    return None


def resolve_class_name(pool, class_index):
    """CONSTANT_Class -> 内部名 (如 com/gitlab/.../Foo)"""
    entry = pool.get(class_index)
    if entry is None or entry[0] != "Class":
        return None
    return resolve_utf8(pool, entry[1])


def parse_attributes(r: ClassFileReader, pool, count):
    """解析attributes表，我们只关心注解相关的两个属性，其余跳过"""
    annotations = []
    for _ in range(count):
        name_index = r.u2()
        length = r.u4()
        attr_name = resolve_utf8(pool, name_index)
        start_pos = r.pos
        if attr_name in ("RuntimeVisibleAnnotations", "RuntimeInvisibleAnnotations"):
            num_annotations = r.u2()
            for _ in range(num_annotations):
                ann = parse_annotation(r, pool)
                annotations.append(ann)
        # 不论是否解析了内容，都跳到属性声明的结尾，避免因为漏处理子结构而错位
        r.pos = start_pos + length
    return annotations


def parse_annotation(r: ClassFileReader, pool):
    type_index = r.u2()
    type_descriptor = resolve_utf8(pool, type_index)
    num_pairs = r.u2()
    for _ in range(num_pairs):
        r.u2()  # element_name_index
        skip_element_value(r, pool)
    return type_descriptor


def skip_element_value(r: ClassFileReader, pool):
    tag = chr(r.u1())
    if tag in ("B", "C", "D", "F", "I", "J", "S", "Z", "s"):
        r.u2()
    elif tag == "e":
        r.u2(); r.u2()
    elif tag == "c":
        r.u2()
    elif tag == "@":
        parse_annotation(r, pool)
    elif tag == "[":
        num_values = r.u2()
        for _ in range(num_values):
            skip_element_value(r, pool)
    else:
        raise ClassFileParseError(f"未知的element_value tag: {tag}")


def descriptor_to_types(descriptor):
    """把JVM类型描述符转换为可读类型名列表（用于依赖提取）
    例如: (Lcom/foo/Bar;I)Lcom/foo/Baz; -> ['com.foo.Bar', 'com.foo.Baz']
    基础类型 (I, J, Z, 等) 被忽略，因为它们不构成"依赖"
    """
    types = []
    i = 0
    n = len(descriptor)
    while i < n:
        c = descriptor[i]
        if c == 'L':
            end = descriptor.index(';', i)
            internal_name = descriptor[i + 1:end]
            types.append(internal_name.replace('/', '.'))
            i = end + 1
        elif c == '[':
            i += 1
            continue
        else:
            i += 1
    return types


def parse_class_file(filepath):
    with open(filepath, "rb") as f:
        data = f.read()

    r = ClassFileReader(data)
    magic = r.u4()
    if magic != 0xCAFEBABE:
        raise ClassFileParseError(f"不是有效的class文件 (magic={hex(magic)}): {filepath}")

    minor_version = r.u2()
    major_version = r.u2()
    pool = parse_constant_pool(r)

    access_flags = r.u2()
    this_class_index = r.u2()
    super_class_index = r.u2()

    this_class = resolve_class_name(pool, this_class_index)
    super_class = resolve_class_name(pool, super_class_index) if super_class_index != 0 else None

    interfaces_count = r.u2()
    interfaces = []
    for _ in range(interfaces_count):
        iface_index = r.u2()
        iface_name = resolve_class_name(pool, iface_index)
        if iface_name:
            interfaces.append(iface_name.replace('/', '.'))

    fields = []
    field_dependency_types = set()
    fields_count = r.u2()
    for _ in range(fields_count):
        f_access_flags = r.u2()
        f_name_index = r.u2()
        f_descriptor_index = r.u2()
        f_attributes_count = r.u2()
        f_name = resolve_utf8(pool, f_name_index)
        f_descriptor = resolve_utf8(pool, f_descriptor_index)
        parse_attributes(r, pool, f_attributes_count)  # 跳过字段的属性(如ConstantValue)
        types_in_field = descriptor_to_types(f_descriptor) if f_descriptor else []
        field_dependency_types.update(types_in_field)
        fields.append({
            "name": f_name,
            "descriptor": f_descriptor,
            "is_static": bool(f_access_flags & 0x0008),
            "is_final": bool(f_access_flags & ACC_FINAL),
        })

    methods = []
    method_dependency_types = set()
    methods_count = r.u2()
    for _ in range(methods_count):
        m_access_flags = r.u2()
        m_name_index = r.u2()
        m_descriptor_index = r.u2()
        m_attributes_count = r.u2()
        m_name = resolve_utf8(pool, m_name_index)
        m_descriptor = resolve_utf8(pool, m_descriptor_index)
        parse_attributes(r, pool, m_attributes_count)  # 跳过Code/Exceptions等属性，我们不做方法体分析
        types_in_method = descriptor_to_types(m_descriptor) if m_descriptor else []
        method_dependency_types.update(types_in_method)
        methods.append({
            "name": m_name,
            "descriptor": m_descriptor,
            "is_static": bool(m_access_flags & 0x0008),
            "is_abstract": bool(m_access_flags & ACC_ABSTRACT),
        })

    class_attributes_count = r.u2()
    class_annotations = parse_attributes(r, pool, class_attributes_count)

    all_dependency_types = field_dependency_types | method_dependency_types
    # 排除自身类型和java.lang等JDK基础类型，保留mod自身及Minecraft/Forge相关依赖
    all_dependency_types.discard(this_class.replace('/', '.') if this_class else None)

    return {
        "class_name": this_class.replace('/', '.') if this_class else None,
        "super_class": super_class.replace('/', '.') if super_class else None,
        "interfaces": interfaces,
        "is_interface": bool(access_flags & ACC_INTERFACE),
        "is_abstract": bool(access_flags & ACC_ABSTRACT),
        "is_final": bool(access_flags & ACC_FINAL),
        "is_enum": bool(access_flags & ACC_ENUM),
        "is_annotation": bool(access_flags & ACC_ANNOTATION),
        "is_synthetic": bool(access_flags & ACC_SYNTHETIC),
        "class_annotations": class_annotations,
        "field_count": len(fields),
        "method_count": len(methods),
        "fields": fields,
        "methods": methods,
        "dependency_types": sorted(t for t in all_dependency_types if t),
    }


def scan_directory(root_dir):
    results = []
    errors = []
    root_dir = os.path.abspath(root_dir)

    class_files = []
    for dirpath, _, filenames in os.walk(root_dir):
        for fn in filenames:
            if fn.endswith(".class"):
                class_files.append(os.path.join(dirpath, fn))

    print(f"发现 {len(class_files)} 个 .class 文件，开始解析...")

    for i, filepath in enumerate(class_files):
        if i % 500 == 0 and i > 0:
            print(f"  已处理 {i}/{len(class_files)}...")
        try:
            info = parse_class_file(filepath)
            results.append(info)
        except Exception as e:
            errors.append({"file": filepath, "error": str(e)})

    return results, errors


def write_outputs(results, errors, out_dir):
    os.makedirs(out_dir, exist_ok=True)

    json_path = os.path.join(out_dir, "bytecode_structure.json")
    with open(json_path, "w", encoding="utf-8") as f:
        json.dump({"classes": results, "parse_errors": errors}, f, ensure_ascii=False, indent=2)

    inherit_path = os.path.join(out_dir, "inheritance_edges.csv")
    with open(inherit_path, "w", encoding="utf-8", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["class", "super_class"])
        for c in results:
            if c["super_class"] and c["super_class"] != "java.lang.Object":
                writer.writerow([c["class_name"], c["super_class"]])

    iface_path = os.path.join(out_dir, "interface_edges.csv")
    with open(iface_path, "w", encoding="utf-8", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["class", "interface"])
        for c in results:
            for iface in c["interfaces"]:
                writer.writerow([c["class_name"], iface])

    dep_path = os.path.join(out_dir, "dependency_edges.csv")
    with open(dep_path, "w", encoding="utf-8", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["class", "depends_on_type"])
        for c in results:
            for dep in c["dependency_types"]:
                writer.writerow([c["class_name"], dep])

    # 按包统计的简要摘要，方便快速核对
    pkg_class_count = defaultdict(int)
    for c in results:
        cn = c["class_name"] or ""
        pkg = cn.rsplit(".", 1)[0] if "." in cn else "(default)"
        pkg_class_count[pkg] += 1

    summary_path = os.path.join(out_dir, "bytecode_package_summary.txt")
    with open(summary_path, "w", encoding="utf-8") as f:
        f.write(f"总解析成功class数: {len(results)}\n")
        f.write(f"解析失败数: {len(errors)}\n")
        f.write("=" * 60 + "\n")
        for pkg, cnt in sorted(pkg_class_count.items(), key=lambda kv: -kv[1]):
            f.write(f"{pkg}: {cnt}个class\n")

    return json_path, inherit_path, iface_path, dep_path, summary_path


def main():
    if len(sys.argv) < 2:
        print("用法: python3 scan_bytecode.py /path/to/unpacked_classes_dir")
        print("提示: 该目录应包含解压后的 .class 文件（通常是 unpacked/ 目录）")
        sys.exit(1)

    root = sys.argv[1]
    if not os.path.isdir(root):
        print(f"错误: 目录不存在: {root}")
        sys.exit(1)

    results, errors = scan_directory(root)

    out_dir = os.path.join(os.getcwd(), "bytecode_scan_output")
    paths = write_outputs(results, errors, out_dir)

    print(f"\n[完成] 成功解析 {len(results)} 个类，失败 {len(errors)} 个")
    if errors:
        print(f"失败示例（最多显示5个）:")
        for e in errors[:5]:
            print(f"  {e['file']}: {e['error']}")

    print(f"\n输出文件（都在 {out_dir}/ 目录下）:")
    for p in paths:
        print(f"  - {p}")
    print(f"\n请把 {paths[0]} (bytecode_structure.json) 和 {paths[-1]} (package_summary) 发给我。")
    print("如果文件太大无法上传，也可以只发 inheritance_edges.csv / interface_edges.csv / dependency_edges.csv 三个小文件。")


if __name__ == "__main__":
    main()