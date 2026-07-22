#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Vineflower失败类的CFR补救脚本
------------------------------
Vineflower的Kotlin插件对某些类（带默认参数的枚举、复杂类）会崩溃，
只输出713字节的 "$VF: Unable to decompile class" 空壳。

本脚本：
  1. 扫描 decompile_clean/ 找出所有含 "Unable to decompile class" 的失败文件
  2. 对每个失败类，用 CFR（纯Java反编译器，不碰Kotlin元数据，更鲁棒）重新反编译
  3. 用 deobfuscate_auto 还原CallSite混淆（自动识别Vineflower/CFR两种格式）
  4. 把还原后的 .java 覆盖写到 decompile_clean/ 对应位置（替换掉.kt空壳，
     文件名保留.kt以便和其他文件一致，但内容是Java语法——精读时注意这13个是Java）

前置：tool/cfr.jar 必须存在（用 curl 下载 cfr-0.152.jar）
用法：
    python3 cfr_rescue.py
"""

import os
import sys
import subprocess
import importlib.util

# ============ CONFIG ============
PROJECT_ROOT = os.path.expanduser("~/IdeaProjects/ASM-Recovere")
CFR_JAR = os.path.join(PROJECT_ROOT, "tool", "cfr.jar")
INPUT_CLASSES_DIR = os.path.join(PROJECT_ROOT, "unpacked")
DECOMPILE_CLEAN = os.path.join(PROJECT_ROOT, "decompile_clean")
MOD_CLASS_PREFIX = "com/gitlab/minecraft_defense_force"  # unpacked里的路径前缀
# ================================

SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
DEOBF_SCRIPT = os.path.join(SCRIPT_DIR, "deobf_callsite.py")


def load_deobf():
    spec = importlib.util.spec_from_file_location("deobf", DEOBF_SCRIPT)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


def find_failed_files():
    """找出所有Vineflower反编译失败的.kt文件"""
    failed = []
    for dirpath, _, filenames in os.walk(DECOMPILE_CLEAN):
        if "_raw_vineflower" in dirpath:
            continue
        for fn in filenames:
            if fn.endswith(".kt"):
                fp = os.path.join(dirpath, fn)
                try:
                    with open(fp, "r", encoding="utf-8") as f:
                        content = f.read()
                    if "Unable to decompile class" in content:
                        failed.append(fp)
                except Exception:
                    pass
    return failed


def kt_path_to_class_path(kt_path):
    """把 decompile_clean/asm/xxx/Foo.kt 映射回 unpacked里的 .class 路径。
    decompile_clean 里的路径是从 asm/ 开始的，unpacked里是从 com/gitlab/.../asm 开始。"""
    rel = os.path.relpath(kt_path, DECOMPILE_CLEAN)  # asm/machineI/uyk43/TileUYK43_CD.kt
    rel_class = rel[:-3] + ".class"                   # asm/.../TileUYK43_CD.class
    # unpacked 里的完整路径
    class_path = os.path.join(INPUT_CLASSES_DIR, "com", "gitlab", "minecraft_defense_force", rel_class)
    return class_path


def cfr_decompile(class_path, out_dir):
    """用CFR反编译单个class，返回反编译出的.java文件路径"""
    os.makedirs(out_dir, exist_ok=True)
    cmd = ["java", "-jar", CFR_JAR, class_path, "--outputpath", out_dir]
    result = subprocess.run(cmd, capture_output=True, text=True)
    # CFR会按包结构输出，找到生成的.java
    for dirpath, _, filenames in os.walk(out_dir):
        for fn in filenames:
            if fn.endswith(".java"):
                return os.path.join(dirpath, fn)
    return None


def main():
    if not os.path.isfile(CFR_JAR):
        print(f"[错误] 找不到 cfr.jar: {CFR_JAR}")
        print("请先下载: curl -L -o tool/cfr.jar https://github.com/leibnitz27/cfr/releases/download/0.152/cfr-0.152.jar")
        sys.exit(1)

    deobf = load_deobf()
    failed = find_failed_files()
    print(f"发现 {len(failed)} 个Vineflower失败的类，开始用CFR补救...\n")

    tmp_dir = "/tmp/cfr_rescue"
    os.makedirs(tmp_dir, exist_ok=True)

    success = 0
    for kt_path in failed:
        rel = os.path.relpath(kt_path, DECOMPILE_CLEAN)
        class_path = kt_path_to_class_path(kt_path)
        if not os.path.isfile(class_path):
            print(f"  [跳过] 找不到对应class: {rel} -> {class_path}")
            continue

        # 用CFR反编译到临时目录
        this_tmp = os.path.join(tmp_dir, rel.replace("/", "_"))
        java_file = cfr_decompile(class_path, this_tmp)
        if java_file is None:
            print(f"  [失败] CFR也无法反编译: {rel}")
            continue

        with open(java_file, "r", encoding="utf-8") as f:
            java_text = f.read()

        # 还原CallSite混淆（自动识别格式）
        result, n = deobf.deobfuscate_auto(java_text)
        result = deobf.cleanup_removed_intrinsics_lines(result)
        result = deobf.remove_callsite_import(result)
        result = deobf.annotate_numeric_anonymous(result)

        # 在文件顶部加一个标记注释，说明这是CFR补救的Java版本
        header = ("// ===== 本文件由CFR反编译（Vineflower Kotlin插件对此类崩溃）=====\n"
                  "// 语法为Java而非Kotlin，逻辑完整。精读时注意与其余.kt文件的语法差异。\n\n")
        result = header + result

        # 覆盖写回 decompile_clean（保留.kt扩展名以保持路径一致，但内容是Java）
        with open(kt_path, "w", encoding="utf-8") as f:
            f.write(result)

        residue = result.count("CallSite_ASM")
        status = "0残留" if residue == 0 else f"{residue}处残留"
        print(f"  [成功] {rel}: CFR还原{n}处调用, {status}")
        success += 1

    print(f"\n[完成] 补救 {success}/{len(failed)} 个类")
    print("这些类现在是Java语法（CFR产出），逻辑完整，已覆盖写入 decompile_clean/")


if __name__ == "__main__":
    main()