#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
CallSite_ASM invokedynamic 混淆还原器
--------------------------------------
你的mod原始jar经过了 invokedynamic 调用混淆：所有正常的方法调用
   receiver.method(args)
都被改写成了
   CallSite_ASM.m<"no_mName_method...", FLAG, TargetType, (signature)Ret, "methodName">(receiver, args)

真实的调用信息（目标类型、方法签名、方法名）全部保留在 m<...> 的参数里，
所以可以机械地还原回正常的方法调用语法。

还原规则（基于观察到的样本）：
- FLAG=0（虚方法/实例方法）: m<..., 0, T, sig, "method">(receiver, args...) -> receiver.method(args...)
- FLAG=1（静态方法）:        m<..., 1, T, sig, "method">(args...)          -> T.method(args...)
- Kotlin编译器插入的空检查（Intrinsics.checkParameterIsNotNull /
  checkExpressionValueIsNotNull / throwUninitializedPropertyAccessException）
  不是原作者代码，直接删除以提升可读性。

难点：m<...>(...) 的参数里可能嵌套另一个 CallSite_ASM.m<...>(...)，
所以必须用递归的、括号平衡的解析器，不能用正则。

用法（单文件测试）:
    python3 deobf_callsite.py input.kt output.kt

用法（批量，见 batch_deobf.py）
"""

import sys
import re

CALLSITE_MARKER = "CallSite_ASM.m<"

# Kotlin编译器自动插入的空检查方法名，还原时直接删除整句
INTRINSICS_NOISE_METHODS = {
    "checkParameterIsNotNull",
    "checkExpressionValueIsNotNull",
    "checkNotNullParameter",
    "checkNotNullExpressionValue",
    "throwUninitializedPropertyAccessException",
    "checkReturnedValueIsNotNull",
    "checkFieldIsNotNull",
}


def find_matching_paren(text, open_pos):
    """给定 '(' 的位置，返回配对 ')' 的位置。正确处理字符串字面量和嵌套。"""
    depth = 0
    i = open_pos
    n = len(text)
    in_string = False
    string_char = None
    while i < n:
        c = text[i]
        if in_string:
            if c == '\\':
                i += 2
                continue
            if c == string_char:
                in_string = False
            i += 1
            continue
        else:
            if c == '"' or c == "'":
                in_string = True
                string_char = c
            elif c == '(':
                depth += 1
            elif c == ')':
                depth -= 1
                if depth == 0:
                    return i
        i += 1
    return -1


def find_matching_angle(text, open_pos):
    """给定 '<' 的位置，返回配对 '>' 的位置。
    注意 m<...> 内部的签名里有 (...) 但不含尖括号，且字符串里可能有任意字符。
    我们按字符串感知 + 尖括号深度来匹配。"""
    depth = 0
    i = open_pos
    n = len(text)
    in_string = False
    string_char = None
    while i < n:
        c = text[i]
        if in_string:
            if c == '\\':
                i += 2
                continue
            if c == string_char:
                in_string = False
            i += 1
            continue
        else:
            if c == '"' or c == "'":
                in_string = True
                string_char = c
            elif c == '<':
                depth += 1
            elif c == '>':
                depth -= 1
                if depth == 0:
                    return i
        i += 1
    return -1


def split_top_level_commas(text):
    """按顶层逗号切分参数（忽略括号内、尖括号内、字符串内的逗号）"""
    parts = []
    depth_paren = 0
    depth_angle = 0
    in_string = False
    string_char = None
    current = []
    i = 0
    n = len(text)
    while i < n:
        c = text[i]
        if in_string:
            current.append(c)
            if c == '\\':
                if i + 1 < n:
                    current.append(text[i+1])
                i += 2
                continue
            if c == string_char:
                in_string = False
            i += 1
            continue
        if c == '"' or c == "'":
            in_string = True
            string_char = c
            current.append(c)
        elif c == '(':
            depth_paren += 1
            current.append(c)
        elif c == ')':
            depth_paren -= 1
            current.append(c)
        elif c == '<':
            depth_angle += 1
            current.append(c)
        elif c == '>':
            depth_angle -= 1
            current.append(c)
        elif c == ',' and depth_paren == 0 and depth_angle == 0:
            parts.append("".join(current).strip())
            current = []
        else:
            current.append(c)
        i += 1
    if current:
        tail = "".join(current).strip()
        if tail:
            parts.append(tail)
    return parts


def parse_angle_params(angle_content):
    """解析 m<...> 尖括号里的参数。
    格式: "no_mName_method...", FLAG, TargetType, (sig)Ret, "methodName"
    返回 (flag, target_type, method_name) 或 None
    注意 TargetType 可能是全限定名 com.xxx.Yyy.Companion，methodName是最后一个字符串。
    """
    parts = split_top_level_commas(angle_content)
    if len(parts) < 5:
        return None
    # parts[0] 是 "no_mName_method..." 描述串，忽略
    flag_str = parts[1].strip()
    target_type = parts[2].strip()
    # parts[3] 是签名 (...)Ret，忽略（我们不需要）
    method_name_raw = parts[-1].strip()  # 最后一个是 "methodName"
    # 去掉方法名外层引号
    m = re.match(r'^"(.*)"$', method_name_raw)
    if not m:
        return None
    method_name = m.group(1)
    try:
        flag = int(flag_str)
    except ValueError:
        flag = None
    return flag, target_type, method_name


def _is_marker_on_ignorable_line(text, marker_pos):
    """判断 marker_pos 处的 CallSite_ASM 是否位于应忽略的行（注释行 // 或 import 行）。
    这类位置不应参与还原：
    - Vineflower反编译失败时会把原始字节码作为 `// ... invokedynamic ... CallSite_ASM ...` 注释输出
    - import 行 `import ...CallSite_ASM` 是混淆器注入的bootstrap类引用
    如果不跳过它们，rfind会一直命中这些位置，阻塞正常调用的还原。"""
    # 找到该位置所在行的起始
    line_start = text.rfind("\n", 0, marker_pos) + 1
    line_prefix = text[line_start:marker_pos]
    # 该行在marker之前是否出现过 //（说明marker在注释里）
    if "//" in line_prefix:
        return True
    # 该行是否是 import 行
    stripped_prefix = line_prefix.lstrip()
    if stripped_prefix.startswith("import "):
        return True
    return False


def _find_last_reeducible_marker(text):
    """从后往前找第一个"可还原"的 CallSite_ASM marker 位置（跳过注释/import行里的）。
    返回位置索引，找不到返回 -1。"""
    search_end = len(text)
    while True:
        pos = text.rfind(CALLSITE_MARKER, 0, search_end)
        if pos == -1:
            return -1
        if not _is_marker_on_ignorable_line(text, pos):
            return pos
        # 这个marker在注释/import行里，跳过它继续往前找
        search_end = pos


def deobfuscate_once(text):
    """找到文本中一个可还原的 CallSite_ASM.m<...>(...)，还原它。
    返回 (new_text, changed_bool)。因为可能嵌套，采用反复调用直到无变化。
    采用"找最内层优先"策略（从后往前找），保证嵌套自底向上正确展开。
    会跳过注释行和import行里的marker（那些是Vineflower失败残留或混淆器注入的import）。"""
    last_idx = _find_last_reeducible_marker(text)
    if last_idx == -1:
        return text, False

    # 定位尖括号
    angle_open = text.find("<", last_idx)
    angle_close = find_matching_angle(text, angle_open)
    if angle_close == -1:
        return text, False
    angle_content = text[angle_open+1:angle_close]

    # 定位紧跟的圆括号（可能中间有空白/换行）
    j = angle_close + 1
    while j < len(text) and text[j] in " \t\r\n":
        j += 1
    if j >= len(text) or text[j] != "(":
        return text, False
    paren_open = j
    paren_close = find_matching_paren(text, paren_open)
    if paren_close == -1:
        return text, False
    args_content = text[paren_open+1:paren_close].strip()

    parsed = parse_angle_params(angle_content)
    if parsed is None:
        # 无法解析，为避免死循环，把marker临时改名（不应发生，保底）
        return text[:last_idx] + "CallSite_UNPARSED.m<" + text[last_idx+len(CALLSITE_MARKER):], True

    flag, target_type, method_name = parsed
    args = split_top_level_commas(args_content) if args_content else []

    # 删除Kotlin编译器插入的空检查噪音
    if method_name in INTRINSICS_NOISE_METHODS:
        replacement = "/* removed Intrinsics." + method_name + " */"
        # 如果这句是独立一行的语句，尽量整体删除；这里保守地替换成注释
        new_text = text[:last_idx] + replacement + text[paren_close+1:]
        return new_text, True

    # 取短类名（去掉包前缀），但保留 .Companion 后缀信息
    def short_type(t):
        # com.gitlab.xxx.Link11.Companion -> Link11.Companion
        # FMLCommonHandler -> FMLCommonHandler
        if "." in t:
            # 处理 .Companion 结尾
            if t.endswith(".Companion"):
                base = t[:-len(".Companion")]
                base_short = base.split(".")[-1]
                return base_short + ".Companion"
            return t.split(".")[-1]
        return t

    if flag == 1:
        # 静态方法: T.method(args...)
        tt = short_type(target_type)
        call = f"{tt}.{method_name}({', '.join(args)})"
    else:
        # 实例方法: receiver.method(rest_args...)
        if len(args) >= 1:
            receiver = args[0]
            rest = args[1:]
            call = f"{receiver}.{method_name}({', '.join(rest)})"
        else:
            # 没有接收者的情况（罕见），退化为静态形式
            tt = short_type(target_type)
            call = f"{tt}.{method_name}()"

    new_text = text[:last_idx] + call + text[paren_close+1:]
    return new_text, True


def deobfuscate(text, max_iterations=100000):
    """反复还原直到没有"可还原的"CallSite_ASM为止。
    注意：注释行/import行里的marker会被保留（无法还原），不作为循环条件。"""
    count = 0
    while count < max_iterations:
        if _find_last_reeducible_marker(text) == -1:
            break  # 没有可还原的marker了（可能还剩注释里的，但那些不处理）
        text, changed = deobfuscate_once(text)
        if not changed:
            break
        count += 1
    return text, count


def remove_callsite_import(text):
    """删除混淆器注入的 import ...CallSite_ASM 行（还原后已无用）"""
    lines = text.split("\n")
    result = [ln for ln in lines
              if not (ln.strip().startswith("import ") and "CallSite_ASM" in ln)]
    return "\n".join(result)


def cleanup_removed_intrinsics_lines(text):
    """把只剩 /* removed Intrinsics.xxx */ 的空行整行删掉，让输出更干净。
    同时把 if(x==null){ /* removed */ } 这种空的null检查块也简化掉。"""
    lines = text.split("\n")
    result = []
    for line in lines:
        stripped = line.strip()
        # 整行只有removed注释 -> 删除整行
        if stripped.startswith("/* removed Intrinsics.") and stripped.endswith("*/") and \
           stripped.count("/*") == 1:
            continue
        result.append(line)
    text = "\n".join(result)
    # 简化 if (xxx == null) { } 这种还原后变空的检查块（保守：只处理明显的空块）
    text = re.sub(
        r'if\s*\([^)]*==\s*null\s*\)\s*\{\s*\}\s*',
        '',
        text
    )
    return text


def annotate_numeric_anonymous(text):
    """混淆把匿名类名替换成了数字（如 1.INSTANCE），反编译器无法还原。
    在这些位置加注释标记，方便人工精读时识别。"""
    # 匹配 数字.INSTANCE 或 数字.方法名
    def repl(m):
        return m.group(0) + " /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */"
    text = re.sub(r'(?<![\w.])[0-9]+\.INSTANCE\b(?! /\* FIXME)', repl, text)
    return text


# ============ CFR格式支持 ============
# CFR（Java反编译器）产出的CallSite格式与Vineflower不同：
#   CallSite_ASM.m("no mName method", FLAG, (Class)TargetType.class, (sig)Ret, "methodName", args...)
# 用普通括号 m(...) 而非尖括号 m<...>，目标类型写成 (Class)X.class。
# 用于处理那13个Vineflower Kotlin插件崩溃、改用CFR反编译的类。

CFR_MARKER = "CallSite_ASM.m("


def _find_last_reeducible_cfr_marker(text):
    search_end = len(text)
    while True:
        pos = text.rfind(CFR_MARKER, 0, search_end)
        if pos == -1:
            return -1
        if not _is_marker_on_ignorable_line(text, pos):
            return pos
        search_end = pos


def _strip_cast(expr):
    """去掉CFR加的类型转换前缀，如 (Class)Object.class -> Object.class, (Object)string -> string"""
    expr = expr.strip()
    # 去掉开头的 (SomeType) 强转
    m = re.match(r'^\((?:[\w.$]+)\)\s*(.*)$', expr)
    if m:
        return m.group(1).strip()
    return expr


def deobfuscate_cfr_once(text):
    """还原一处CFR格式的 CallSite_ASM.m(...)。从后往前找，处理嵌套。"""
    last_idx = _find_last_reeducible_cfr_marker(text)
    if last_idx == -1:
        return text, False

    paren_open = last_idx + len("CallSite_ASM.m")  # 指向 '('
    paren_close = find_matching_paren(text, paren_open)
    if paren_close == -1:
        return text, False

    inner = text[paren_open+1:paren_close]
    parts = split_top_level_commas(inner)
    # 格式: "desc", FLAG, (Class)Type.class, (sig)Ret, "method", args...
    if len(parts) < 5:
        return text, False

    flag_str = parts[1].strip()
    target_raw = parts[2].strip()   # (Class)TypeIntrinsics.class
    # parts[3] 是签名，忽略
    method_raw = parts[4].strip()   # "methodName"
    real_args = parts[5:]           # 真实参数

    try:
        flag = int(flag_str)
    except ValueError:
        flag = None

    m = re.match(r'^"(.*)"$', method_raw)
    if not m:
        return text, False
    method_name = m.group(1)

    # 从 (Class)TypeIntrinsics.class 提取 TypeIntrinsics
    tm = re.search(r'([\w.$]+)\.class\s*$', target_raw)
    target_type = tm.group(1).split(".")[-1] if tm else "UNKNOWN"

    # 删除Kotlin空检查噪音
    if method_name in INTRINSICS_NOISE_METHODS:
        replacement = "/* removed Intrinsics." + method_name + " */"
        return text[:last_idx] + replacement + text[paren_close+1:], True

    # 清理参数里的CFR强转
    cleaned_args = [_strip_cast(a) for a in real_args]

    if flag == 1:
        # 静态方法: Type.method(args)
        call = f"{target_type}.{method_name}({', '.join(cleaned_args)})"
    else:
        # 实例方法: receiver.method(rest)
        if len(cleaned_args) >= 1:
            receiver = cleaned_args[0]
            rest = cleaned_args[1:]
            call = f"{receiver}.{method_name}({', '.join(rest)})"
        else:
            call = f"{target_type}.{method_name}()"

    return text[:last_idx] + call + text[paren_close+1:], True


def deobfuscate_cfr(text, max_iterations=100000):
    count = 0
    while count < max_iterations:
        if _find_last_reeducible_cfr_marker(text) == -1:
            break
        text, changed = deobfuscate_cfr_once(text)
        if not changed:
            break
        count += 1
    return text, count


def deobfuscate_auto(text):
    """自动检测格式并还原。先处理Vineflower尖括号格式，再处理CFR圆括号格式。"""
    total = 0
    text, n1 = deobfuscate(text)          # Vineflower m<...>
    text, n2 = deobfuscate_cfr(text)      # CFR m(...)
    return text, n1 + n2


def main():
    if len(sys.argv) < 3:
        print("用法: python3 deobf_callsite.py input.kt output.kt")
        sys.exit(1)
    with open(sys.argv[1], "r", encoding="utf-8") as f:
        text = f.read()
    result, iters = deobfuscate(text)
    result = cleanup_removed_intrinsics_lines(result)
    result = remove_callsite_import(result)
    result = annotate_numeric_anonymous(result)
    with open(sys.argv[2], "w", encoding="utf-8") as f:
        f.write(result)
    remaining = result.count(CALLSITE_MARKER)
    print(f"还原了 {iters} 处调用，剩余未还原 {remaining} 处")


if __name__ == "__main__":
    main()