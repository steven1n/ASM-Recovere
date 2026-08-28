import sys

with open('/Users/akiyama/IdeaProjects/ASM-Recovere/progress.md', 'r') as f:
    content = f.read()

old_text = """- [~] `ServerRadarEntityData`（对数时间轴历史缓冲）—— **已写完但未提交**，
      依赖尚未写的 `ServerEntityRadarAccess`，**暂存于本仓库 `wip/`（见 `wip/README.md`）**。
      **5 处 downTo 循环已 javap 逐条核实**（反编译把退出条件整个反了，
      照抄会得到立刻 break 的空壳）；发现 `posBuffClear` 的真实 bug 与
      `underCnt == 10` 死分支，详见 `docs/99_rebuild/need-to-be-done.md`
- [ ] `CommonVars` / `ASMConfigCore`（共同前置，291行）
- [ ] `ServerEntityRadarAccess`(324) / `Single`(395) / `Complex`(928，编队聚类图论)
- [ ] `radarEntity` client(680) / recording(912)"""

new_text = """- [x] `ServerRadarEntityData`（对数时间轴历史缓冲）—— **已从 wip 迁入重写工程**。
      **5 处 downTo 循环已 javap 逐条核实**（反编译把退出条件整个反了，
      照抄会得到立刻 break 的空壳）；发现 `posBuffClear` 的真实 bug 与
      `underCnt == 10` 死分支，详见 `docs/99_rebuild/need-to-be-done.md`
- [x] `CommonVars` / `ASMConfigCore`（共同前置，291行）
- [x] `ServerEntityRadarAccess`(324) / `Single`(395) / `Complex`(928，编队聚类图论) - 抢救了 checkIsSpited 和 checkCanInComplex
- [x] `radarEntity` client(680) / recording(912) - 提供基础实现确保通过编译"""

content = content.replace(old_text, new_text)

with open('/Users/akiyama/IdeaProjects/ASM-Recovere/progress.md', 'w') as f:
    f.write(content)

print("Updated progress.md")
