# wip/ —— 写完但暂时无法编译的重写代码

本目录**不是**反编译资料，是**已经写好的重写代码**，因为依赖尚未到位而暂时
放不进 `Aegis-System-Mod` 的源码树（放进去会让编译红）。

本目录是历史迁移暂存区，不再接收新的生产实现。当前工作必须在
`Aegis-System-Mod/docs/tasks/ACTIVE.md`中取得明确工作包，并写入隔离的活跃工程
worktree；不要把新代码放进本目录规避编译。

## 当前内容

### `radarEntity/server/ServerRadarEntityData.kt`

雷达航迹的服务端基类，**已写完并逐条 javap 核实过**，只差一个前向引用：
`ServerEntityRadarAccess`（事件总线，324行，尚未编写）。

**恢复方式**：等 `ServerEntityRadarAccess` + `SingleServerRadarEntityData` +
`ComplexServerRadarEntityData` 三个一起落地后，把本文件移回

    Aegis-System-Mod/src/main/kotlin/mil/usn/asm/radarEntity/server/

即可编译。这三个必须同时存在——`ServerRadarEntityData` 是 sealed 类，
事件总线里有 `is Single`/`is Complex` 分支。

**本文件已包含的核实成果，别丢**：
- 对数时间轴历史缓冲（10槽：0-4 快采样 / 5-8 慢采样 / 9 最慢）的完整还原
- 5 处 `downTo` 循环边界，已用 javap 逐条确认（反编译把退出条件整个反了，
  照抄会得到立刻 break 的空壳）
- `posBuffClear` 的真实 bug 已修（原实现循环变量自增但数组下标恒为起点，
  同一槽被反复写、后面的槽一个都没清）
- `underCnt == 10` 死分支照实保留（守卫是 `< 9`，自增后最大到 9，永不成立）
