#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
ASM-Recovere 项目结构化扫描脚本 v2
------------------------------------
只读操作，不修改/删除/移动任何文件。

用法:
    python3 scan_project.py /path/to/ASM-Recovere/decompile

输出（都在当前目录生成，不会写入被扫描的项目目录）:
    1. project_structure.json   —— 完整结构化数据（包 -> 类清单 -> 基本信息）
    2. package_summary.txt      —— 人类可读的包级别摘要（每包多少文件、多大）
    3. class_inventory.csv      —— 类清单表（包名, 类名, 文件大小, 是否为编译器合成类）

这样即使项目有上千个文件，也不会因为单个文本文件太长被截断 ——
JSON/CSV 是结构化数据，可以按包名分段读取。
"""

import os
import sys
import json
import csv
import re

SKIP_DIRS = {".git", ".idea", ".gradle", "build", "node_modules", "out", "__pycache__"}

# 识别 Kotlin 编译器合成的类名模式，比如:
#   Foo$WhenMappings.kt          -> when 表达式生成的映射表
#   Foo$bar$1.kt                 -> lambda / 匿名对象
#   Foo$Companion.kt             -> companion object
#   FooKt.kt                     -> 文件级函数容器 (file facade)
SYNTHETIC_PATTERNS = [
    (re.compile(r".*\$WhenMappings$"), "when_mappings"),
    (re.compile(r".*\$Companion$"), "companion"),
    (re.compile(r".*\$\d+$"), "anonymous_or_lambda"),
    (re.compile(r".*\$[a-zA-Z_]+\$\d+.*"), "lambda_in_method"),
    (re.compile(r".*Kt$"), "file_facade"),
]


def classify_name(stem):
    """判断这是不是编译器合成的类，返回分类标签或 None（表示是"正常"类）"""
    for pattern, label in SYNTHETIC_PATTERNS:
        if pattern.match(stem):
            return label
    return None


def scan(root_path):
    root_path = os.path.abspath(root_path)
    packages = {}  # package_path(str) -> list of file info dicts
    total_files = 0

    for dirpath, dirnames, filenames in os.walk(root_path):
        dirnames[:] = [d for d in dirnames if d not in SKIP_DIRS]

        kt_java_files = [f for f in filenames if f.endswith(".kt") or f.endswith(".java")]
        if not kt_java_files:
            continue

        rel_dir = os.path.relpath(dirpath, root_path)
        # 把路径分隔符换成 . 得到类似包名的表示，仅用于展示，
        # 真实包名应以源码里的 package 声明或 kotlin_module 为准
        package_guess = rel_dir.replace(os.sep, ".")

        entries = []
        for f in sorted(kt_java_files):
            full = os.path.join(dirpath, f)
            stem = f.rsplit(".", 1)[0]
            size = os.path.getsize(full)
            synthetic_label = classify_name(stem)
            entries.append({
                "file": f,
                "stem": stem,
                "size_bytes": size,
                "is_synthetic": synthetic_label is not None,
                "synthetic_type": synthetic_label,
                "lang": "java" if f.endswith(".java") else "kotlin",
            })
            total_files += 1

        packages[package_guess] = entries

    return packages, total_files


def write_json(packages, out_path):
    with open(out_path, "w", encoding="utf-8") as f:
        json.dump(packages, f, ensure_ascii=False, indent=2)


def write_package_summary(packages, out_path):
    lines = []
    grand_total_files = 0
    grand_total_bytes = 0
    grand_synthetic = 0

    # 按文件数从多到少排序，方便一眼看出体量最大的模块
    sorted_pkgs = sorted(packages.items(), key=lambda kv: -len(kv[1]))

    for pkg, entries in sorted_pkgs:
        total_size = sum(e["size_bytes"] for e in entries)
        synthetic_count = sum(1 for e in entries if e["is_synthetic"])
        real_count = len(entries) - synthetic_count
        java_count = sum(1 for e in entries if e["lang"] == "java")

        grand_total_files += len(entries)
        grand_total_bytes += total_size
        grand_synthetic += synthetic_count

        lines.append(
            f"{pkg or '(root)'}: "
            f"共{len(entries)}个文件 "
            f"(正常类约{real_count}个, 编译器合成约{synthetic_count}个, .java {java_count}个), "
            f"总大小 {total_size/1024:.1f}KB"
        )

    lines.append("=" * 60)
    lines.append(f"总包数: {len(packages)}")
    lines.append(f"总文件数: {grand_total_files}")
    lines.append(f"总大小: {grand_total_bytes/1024:.1f}KB")
    lines.append(f"编译器合成类估计总数: {grand_synthetic}")
    lines.append(f"正常类估计总数: {grand_total_files - grand_synthetic}")

    with open(out_path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))

    return "\n".join(lines)


def write_csv(packages, out_path):
    with open(out_path, "w", encoding="utf-8", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["package", "file", "stem", "size_bytes", "lang", "is_synthetic", "synthetic_type"])
        for pkg, entries in packages.items():
            for e in entries:
                writer.writerow([
                    pkg, e["file"], e["stem"], e["size_bytes"],
                    e["lang"], e["is_synthetic"], e["synthetic_type"] or ""
                ])


def main():
    if len(sys.argv) < 2:
        print("用法: python3 scan_project.py /path/to/decompile")
        sys.exit(1)

    root = sys.argv[1]
    packages, total_files = scan(root)

    json_path = os.path.join(os.getcwd(), "project_structure.json")
    summary_path = os.path.join(os.getcwd(), "package_summary.txt")
    csv_path = os.path.join(os.getcwd(), "class_inventory.csv")

    write_json(packages, json_path)
    summary_text = write_package_summary(packages, summary_path)
    write_csv(packages, csv_path)

    print(summary_text)
    print("\n\n[完成] 已生成以下文件（都在当前目录）:")
    print(f"  1. {json_path}     <- 完整结构化数据，请上传这个")
    print(f"  2. {summary_path}    <- 人类可读摘要")
    print(f"  3. {csv_path}    <- 类清单表格（可以用Excel/Numbers打开看）")
    print("\n请把 project_structure.json 和 package_summary.txt 都发给我。")


if __name__ == "__main__":
    main()
