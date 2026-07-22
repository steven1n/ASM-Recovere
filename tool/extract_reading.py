#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
模块精读材料提取脚本
--------------------
把 decompile_clean/ 按模块切分成适合"深度精读"的材料，解决信息传输瓶颈。

对每个模块，为每个类生成一份精读卡片：
  - 类声明（继承/接口）
  - 字段清单
  - 方法签名清单
  - 【重点】自动标记出"算法密集"的长方法（行数 > 阈值 或 含循环/数学运算），
    这些是值得逐行精读的核心，其余简单getter/setter折叠

输出：reading_material/<模块名>/<类名>.md
每个文件是整理好的、可直接贴给AI精读的材料。

用法：
    python3 extract_reading.py                 # 处理全部模块（按依赖顺序）
    python3 extract_reading.py vector          # 只处理某个模块
    python3 extract_reading.py --list          # 列出所有模块和建议顺序
"""

import os
import sys
import re

# ============ CONFIG ============
PROJECT_ROOT = os.path.expanduser("~/IdeaProjects/ASM-Recovere")
SRC_DIR = os.path.join(PROJECT_ROOT, "decompile_clean")
OUT_DIR = os.path.join(PROJECT_ROOT, "reading_material")
# 从 decompile_clean 里，实际源码根是 asm/
SRC_ROOT = os.path.join(SRC_DIR, "asm")
# ================================

# 按 01_ModuleMap.md 的依赖层级排的推荐精读顺序（从底层到上层）
RECOMMENDED_ORDER = [
    # 第一层：基础工具
    "vector", "matrix", "exception", "enums",
    # 第二层：横切基础设施
    "cable", "cable/serializer", "observer",
    # 第三层：平台
    "coreMod", "hooks", "modelLoader", "debug",
    # 第四层：网络
    "network", "network/tileSync", "network/li", "network/gunLi",
    "network/radar", "network/missile", "network/link11", "network/other",
    "datalink",
    # 第五层：工具结构（混杂，放在领域之前）
    "toolStruct",
    # 第六层：雷达实体
    "radarEntity", "radarEntity/server", "radarEntity/client",
    "radarEntity/recording", "radarEntity/debugPoint",
    # 第七层：雷达
    "radar", "radar/lsd", "radar/spy1d_V5", "radar/spy1d_V6",
    "radar/sps49", "radar/ops28", "radar/ops24b", "radar/ops20",
    # 第八层：machineO 外围设备
    "machineO", "machineO/spg62", "machineO/usc42", "machineO/nora1",
    # 第九层：machineI 计算机（枢纽，靠后）
    "machineI/uyq21", "machineI/anuyh3", "machineI/cicClearBoard",
    "machineI/electric", "machineI/uyk44", "machineI/uyk43",
    # 第十层：武器
    "weapon", "weapon/base", "weapon/vls", "weapon/ciwsBlock1B",
    "weapon/otoM127mm", "weapon/mk455inchGun", "weapon/mk137CHLauncher",
    "weapon/mk141HMLauncher",
    # 第十一层：导弹
    "missile", "missile/entity", "missile/item", "missile/client",
    # 第十二层：内容与表现
    "acts", "block", "block/cable", "block/hitBox", "recipe",
    "gui", "gui/newGui", "gui/radarGui", "gui/toastAlert", "particle",
]

# 判定"算法密集/值得深读"的方法的启发式
ALGO_KEYWORDS = [
    "for ", "while ", "Math.", "sqrt", "cos", "sin", "atan", "sqrt",
    "predictedSpeed", "Collision", "distance", "* (double)", "+ (double)",
    ".map(", ".filter(", "SequencesKt", "calc", "predict",
]
LONG_METHOD_LINES = 15  # 方法体超过这么多行就标记为"值得看"


def find_method_ranges(lines):
    """粗略找出每个方法的起止行（基于花括号平衡）。
    返回 [(method_signature_line_idx, start_idx, end_idx), ...]"""
    methods = []
    i = 0
    n = len(lines)
    # 匹配方法签名行：含 "fun " 或 Java式 "public/private ... (...)"
    sig_pattern = re.compile(
        r'^\s*(public|private|protected|internal|final|override|fun\b|@).*\(.*\)'
    )
    while i < n:
        line = lines[i]
        # 找到疑似方法签名且该行或后续几行有 '{'
        if ("fun " in line or re.match(r'^\s*(public|private|protected).*\(', line)):
            # 找到方法体开始的 '{'
            brace_line = i
            found_brace = False
            for j in range(i, min(i + 4, n)):
                if "{" in lines[j]:
                    brace_line = j
                    found_brace = True
                    break
            if found_brace:
                # 从brace_line开始做花括号平衡
                depth = 0
                start = brace_line
                k = brace_line
                started = False
                while k < n:
                    depth += lines[k].count("{") - lines[k].count("}")
                    if lines[k].count("{") > 0:
                        started = True
                    if started and depth <= 0:
                        methods.append((i, i, k))
                        i = k
                        break
                    k += 1
        i += 1
    return methods


def is_algo_dense(method_lines):
    """判断一个方法是否算法密集（值得深读）"""
    body = "\n".join(method_lines)
    if len(method_lines) >= LONG_METHOD_LINES:
        return True
    hits = sum(1 for kw in ALGO_KEYWORDS if kw in body)
    return hits >= 2


def extract_class_card(filepath):
    """为单个类文件生成精读卡片"""
    with open(filepath, "r", encoding="utf-8") as f:
        lines = f.read().split("\n")

    class_name = os.path.basename(filepath).rsplit(".", 1)[0]
    out = []
    out.append(f"# 精读材料: {class_name}")
    out.append(f"> 源文件: {os.path.relpath(filepath, SRC_DIR)}  总行数: {len(lines)}")
    out.append("")

    # 类声明行
    for i, line in enumerate(lines):
        if re.match(r'^\s*(public |final |open |abstract )*class ', line) or \
           re.match(r'^\s*(public |)(final |)class ', line):
            # 收集类声明及其extends/implements（可能跨行）
            decl = [line]
            j = i + 1
            while j < len(lines) and "{" not in lines[j] and j < i + 8:
                decl.append(lines[j])
                j += 1
            out.append("## 类声明")
            out.append("```")
            out.extend(l.strip() for l in decl)
            out.append("```")
            out.append("")
            break

    # 方法分析
    methods = find_method_ranges(lines)
    algo_methods = []
    simple_methods = []
    for sig_idx, start, end in methods:
        method_lines = lines[start:end + 1]
        sig = lines[sig_idx].strip()
        if is_algo_dense(method_lines):
            algo_methods.append((sig, start + 1, end + 1, method_lines))
        else:
            simple_methods.append((sig, start + 1))

    out.append(f"## 算法密集方法（{len(algo_methods)}个，建议逐行精读）")
    out.append("")
    for sig, start_ln, end_ln, mlines in algo_methods:
        out.append(f"### `{sig}`  (行 {start_ln}-{end_ln}, {len(mlines)}行)")
        out.append("```kotlin")
        out.extend(mlines)
        out.append("```")
        out.append("")

    out.append(f"## 简单方法（{len(simple_methods)}个，getter/setter/短方法，折叠）")
    for sig, ln in simple_methods:
        out.append(f"- `{sig}` (行{ln})")
    out.append("")

    return "\n".join(out), len(algo_methods)


def process_module(module_path):
    """处理一个模块目录（不递归到子模块，子模块单独处理）"""
    full_dir = os.path.join(SRC_ROOT, module_path)
    if not os.path.isdir(full_dir):
        return 0, 0

    # 只取本级目录的文件，不递归（子模块在ORDER里单独列了）
    files = [f for f in os.listdir(full_dir)
             if (f.endswith(".kt") or f.endswith(".java")) and
             os.path.isfile(os.path.join(full_dir, f))]

    if not files:
        return 0, 0

    out_module_dir = os.path.join(OUT_DIR, module_path.replace("/", "__"))
    os.makedirs(out_module_dir, exist_ok=True)

    total_algo = 0
    for fn in sorted(files):
        filepath = os.path.join(full_dir, fn)
        # 跳过编译器合成的小文件（$WhenMappings 等）
        stem = fn.rsplit(".", 1)[0]
        if "$" in stem and ("WhenMappings" in stem or re.search(r'\$\d+$', stem)):
            continue
        try:
            card, algo_count = extract_class_card(filepath)
        except Exception as e:
            card, algo_count = f"# {fn}\n提取失败: {e}", 0
        out_path = os.path.join(out_module_dir, stem + ".md")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(card)
        total_algo += algo_count

    return len(files), total_algo


def main():
    if len(sys.argv) > 1 and sys.argv[1] == "--list":
        print("推荐精读顺序（按依赖层级，从底层到上层）：")
        for i, m in enumerate(RECOMMENDED_ORDER, 1):
            print(f"  {i:2d}. {m}")
        return

    if not os.path.isdir(SRC_ROOT):
        print(f"[错误] 找不到源码目录: {SRC_ROOT}")
        sys.exit(1)

    targets = sys.argv[1:] if len(sys.argv) > 1 else RECOMMENDED_ORDER

    print(f"输出目录: {OUT_DIR}\n")
    grand_files = 0
    grand_algo = 0
    for module in targets:
        nfiles, nalgo = process_module(module)
        if nfiles > 0:
            grand_files += nfiles
            grand_algo += nalgo
            print(f"  {module}: {nfiles}个类, {nalgo}个算法密集方法")

    print(f"\n[完成] 共处理 {grand_files} 个类，标记 {grand_algo} 个算法密集方法")
    print(f"精读材料在: {OUT_DIR}/")
    print("\n建议：一次处理一个模块，把该模块目录下的.md逐个（或打包）贴给AI深度精读。")
    print("从 vector 开始（零依赖，最简单），按推荐顺序往上。")


if __name__ == "__main__":
    main()