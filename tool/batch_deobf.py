#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
ASM-Recovere 批量高质量反编译脚本
------------------------------------
两步合一，把整个 unpacked/ 重新生成为高质量的 .kt 源码：
  第1步：用带正确依赖classpath的 Vineflower 反编译所有 .class（开启Kotlin支持 -dcl=1）
  第2步：对所有反编译出的 .kt 跑 CallSite_ASM 混淆还原（deobf_callsite.py）

结果放到一个新目录 decompile_clean/，不覆盖你现有的 decompile/，方便对比。

前置要求：
  - deobf_callsite.py 和本脚本在同一目录
  - 已安装 java
  - vineflower.jar 路径正确
  - Kotlin stdlib 和 Forge jar 路径正确

用法（先按需修改下面 CONFIG 区的路径）:
    python3 batch_deobf.py
"""

import os
import sys
import subprocess
import shutil

# ============ CONFIG：按你的实际路径修改这几行 ============
PROJECT_ROOT = os.path.expanduser("~/IdeaProjects/ASM-Recovere")
VINEFLOWER_JAR = os.path.join(PROJECT_ROOT, "tool", "vineflower.jar")
INPUT_CLASSES_DIR = os.path.join(PROJECT_ROOT, "unpacked")   # 原始.class目录
OUTPUT_DIR = os.path.join(PROJECT_ROOT, "decompile_clean")   # 输出目录（新建，不覆盖decompile/）

# 依赖jar，用于让Vineflower正确解析类型（invokedynamic的目标等）
KOTLIN_STDLIB = "/Users/akiyama/.gradle/wrapper/dists/gradle-7.6.6-bin/aydn8q38kqlkxn206um7mzfmf/gradle-7.6.6/lib/kotlin-stdlib-1.7.10.jar"
FORGE_JAR = "/Users/akiyama/.gradle/caches/modules-2/files-2.1/net.minecraftforge/forge/1.7.10-10.13.4.1614-1.7.10/5670a6438e76598e1d6e4e190982d80a0d626a7c/forge-1.7.10-10.13.4.1614-1.7.10-userdev.jar"

# 只反编译 mod 自己的包，避免把 assets/META-INF 里的东西也带进来
MOD_PACKAGE_SUBPATH = "com/gitlab/minecraft_defense_force"
# =========================================================

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
DEOBF_SCRIPT = os.path.join(SCRIPT_DIR, "deobf_callsite.py")


def check_prerequisites():
    problems = []
    if not os.path.isfile(VINEFLOWER_JAR):
        problems.append(f"找不到 vineflower.jar: {VINEFLOWER_JAR}")
    if not os.path.isdir(INPUT_CLASSES_DIR):
        problems.append(f"找不到输入class目录: {INPUT_CLASSES_DIR}")
    if not os.path.isfile(DEOBF_SCRIPT):
        problems.append(f"找不到 deobf_callsite.py（应与本脚本同目录）: {DEOBF_SCRIPT}")
    if not os.path.isfile(KOTLIN_STDLIB):
        problems.append(f"找不到 kotlin-stdlib（可继续但反编译质量可能下降）: {KOTLIN_STDLIB}")
    if not os.path.isfile(FORGE_JAR):
        problems.append(f"找不到 forge jar（可继续但反编译质量可能下降）: {FORGE_JAR}")
    return problems


def run_vineflower():
    """第1步：反编译。只处理 mod 自己的包。"""
    mod_classes_dir = os.path.join(INPUT_CLASSES_DIR, MOD_PACKAGE_SUBPATH)
    if not os.path.isdir(mod_classes_dir):
        # 如果按子路径找不到，退回到整个unpacked
        mod_classes_dir = INPUT_CLASSES_DIR
        print(f"[提示] 未找到 {MOD_PACKAGE_SUBPATH}，改为反编译整个 {INPUT_CLASSES_DIR}")

    raw_output = os.path.join(OUTPUT_DIR, "_raw_vineflower")
    os.makedirs(raw_output, exist_ok=True)

    cmd = ["java", "-jar", VINEFLOWER_JAR, "-dcl=1"]
    # 添加依赖classpath
    if os.path.isfile(KOTLIN_STDLIB):
        cmd.append(f"-e={KOTLIN_STDLIB}")
    if os.path.isfile(FORGE_JAR):
        cmd.append(f"-e={FORGE_JAR}")
    cmd.append(mod_classes_dir)
    cmd.append(raw_output)

    print("[第1步] 运行 Vineflower 反编译（可能需要几分钟）...")
    print("  命令:", " ".join(cmd))
    result = subprocess.run(cmd, capture_output=True, text=True)
    if result.returncode != 0:
        print("  Vineflower 返回非0，stderr尾部:")
        print(result.stderr[-2000:])
    else:
        print("  Vineflower 完成")
    return raw_output


def run_deobf_on_all(raw_output):
    """第2步：对所有反编译出的 .kt 跑 CallSite 还原。"""
    # 动态导入 deobf 逻辑（避免子进程开销）
    sys.path.insert(0, SCRIPT_DIR)
    import importlib.util
    spec = importlib.util.spec_from_file_location("deobf_callsite", DEOBF_SCRIPT)
    deobf = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(deobf)

    kt_files = []
    for dirpath, _, filenames in os.walk(raw_output):
        for fn in filenames:
            if fn.endswith(".kt") or fn.endswith(".java"):
                kt_files.append(os.path.join(dirpath, fn))

    print(f"\n[第2步] 对 {len(kt_files)} 个反编译文件做 CallSite 还原...")

    total_restored = 0
    files_with_residue = []
    for i, filepath in enumerate(kt_files):
        if i % 100 == 0 and i > 0:
            print(f"  已处理 {i}/{len(kt_files)}...")
        try:
            with open(filepath, "r", encoding="utf-8") as f:
                text = f.read()
        except Exception as e:
            print(f"  读取失败 {filepath}: {e}")
            continue

        if deobf.CALLSITE_MARKER not in text:
            # 没有混淆调用，直接原样复制到最终目录
            _copy_to_final(filepath, raw_output, text)
            continue

        result, iters = deobf.deobfuscate(text)
        result = deobf.cleanup_removed_intrinsics_lines(result)
        result = deobf.remove_callsite_import(result)
        result = deobf.annotate_numeric_anonymous(result)
        total_restored += iters
        residue = result.count(deobf.CALLSITE_MARKER)
        if residue > 0:
            files_with_residue.append((filepath, residue))
        _copy_to_final(filepath, raw_output, result)

    print(f"\n[完成] 共还原 {total_restored} 处调用")
    if files_with_residue:
        print(f"[警告] {len(files_with_residue)} 个文件仍有CallSite残留（可能是特殊语法，需人工检查）:")
        for fp, r in files_with_residue[:20]:
            print(f"    {os.path.relpath(fp, raw_output)}: {r}处")
    else:
        print("[完成] 所有文件100%还原，无残留")


def _copy_to_final(raw_filepath, raw_root, content):
    """把处理后的内容写到最终目录（保持包目录结构）"""
    rel = os.path.relpath(raw_filepath, raw_root)
    final_path = os.path.join(OUTPUT_DIR, rel)
    os.makedirs(os.path.dirname(final_path), exist_ok=True)
    with open(final_path, "w", encoding="utf-8") as f:
        f.write(content)


def main():
    print("=" * 60)
    print("ASM-Recovere 批量高质量反编译")
    print("=" * 60)

    problems = check_prerequisites()
    fatal = [p for p in problems if "找不到 vineflower" in p or "找不到输入" in p or "找不到 deobf" in p]
    if fatal:
        print("[致命错误] 无法继续:")
        for p in fatal:
            print("  -", p)
        sys.exit(1)
    for p in problems:
        print("[警告]", p)

    if os.path.isdir(OUTPUT_DIR):
        print(f"\n[提示] 输出目录已存在，将被覆盖: {OUTPUT_DIR}")

    raw_output = run_vineflower()
    run_deobf_on_all(raw_output)

    print(f"\n最终高质量源码在: {OUTPUT_DIR}")
    print("（保留了中间产物 _raw_vineflower/ 供对比，确认无误后可删除）")
    print("\n建议：对比 decompile_clean/ 和原 decompile/ 里同一个文件，确认质量提升后，")
    print("再决定是否用 decompile_clean/ 替换 decompile/ 作为后续精读的基准。")


if __name__ == "__main__":
    main()
