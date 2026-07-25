# Agent 运行登记簿

> **只追加，不改别人的条目。** 协作契约见 `.claude/agents/README.md`。
>
> 这里记的是"谁跑过、覆盖了什么范围、产出在哪、发现了什么该由别人管的事"。
> 目的有三：让下一个 agent 不重复劳动；让越界发现不烂在回报里；
> 让主控换会话之后还能接上。
>
> **条目格式**：
>
> ```markdown
> ## YYYY-MM-DD · <agent 名> · 第 N 次
>
> **范围**：这次覆盖了哪些目录/包/类。**没覆盖的也要写清楚。**
> **产出**：文件路径 + 行数/条目数。
> **结论**：一两句话。
> **移交**：发现的、该由别人做的事（没有就写"无"）。
> **偏差**：与自己定义不符的地方（没有就写"无"）。
> ```
>
> ⚠️ 并发写入风险见协作契约第 3 节：写前后各 `Read` 一遍确认。

---

## 2026-07-25 · enum-arg-extractor · 第 1 次

**范围**：`decompile_clean/asm/enums/`（33 个 `.kt`）。
**未覆盖**：其余包里散落的枚举（`machineI`/`machineO`/`weapon`/`gui` 等尚未扫）。
`radarEntity` 的 3 个 + `toolStruct.Link11Mode` 是更早由主控单独核实的，
已并入总表第零节。

**产出**：`docs/04_enums/enum-wire-values.md`（308 行）
- 10 个真 `enum class`，javap 复原构造实参
- 13 个 sealed-class + object 单例（`CanisterType` 家族 6 + `MissileType` 家族 7）
  ——这类不受枚举实参丢失影响，做了字节码交叉验证，与反编译源码一致
- 10 个正确判定为非枚举跳过（合成类/文件门面/零常量抽象基类/memberID 是计算公式的数据类）

**结论**：可信，已采纳。**主控独立抽验三条全部对上**——`ActsMode` 偏移（正面断言）、
`LauncherType` 无额外参数（负面断言，最易漏）、`GunLaunchItemPhase` 默认参数掩码
（最微妙）。第三条证明它确实在读字节码，不是照源码誊抄。

**关键发现**：
1. `ActsMode` 是本批唯一 memberID≠ordinal 的（`Normal=1, ACTS=2`）
2. `MissileLaunchItemPhase.getType()` 用的是**第三套独立线协议编号**
   （约 `15-memberID`，9 号故意留空抛异常），极易与 memberID 混淆，已在总表标注
3. **`LaunchableMissileType` 的 5/7 个 object 用了 Kotlin 默认参数位掩码**——
   反编译源码里那些**物理参数字面值不保证是生效值**
4. `MissileType.NONE`/`NONECanister` 是从未被赋值的 `@Nullable` 静态字段，恒为 null

**移交**：
- 第 3 条（`LaunchableMissileType` 默认参数）需要逐个 javap 核实实际传入值。
  那些是射程/升限/速度，直接喂给 `motion()` 和拦截解算，抄错会让弹道整体失真，
  且**编译和测试都未必抓得到**。→ 已进 `TODO.md` **P3.5**，阶段4 写 `missile`
  之前必须解决。
- 其余包里散落的枚举尚未扫，需要再派一次本 agent。

**偏差**（均已由主控修正）：
1. 产出写去了 `docs/99_rebuild/enum-wire-values-batch2.md`，
   而非定义指定的 `docs/04_enums/enum-wire-values.md`。已挪回并改名。
2. **自检只做了声明未做演示**——只在开头写了一句"方法与第一批相同"，
   没有真的重跑那 4 个已知答案。自检因此形同虚设，是主控事后补验的。
   agent 定义已收紧：不接受"方法与之前相同"这类声明，必须重跑并贴证据，
   自检不过就停下报告。

---

## 2026-07-25 · resugar-sweeper · 第 1 次

**范围**：`decompile_clean/asm/radarEntity/` + `radar/`。
**未覆盖**：其余全部包（`machineI`/`machineO`/`weapon`/`missile`/`gui`/`acts`/
`block`/`particle` 等），需要再派。`ServerRadarEntityData.kt` 的 5 处 `downTo`
它主动跳过了（判定为主控已核实，不重复劳动）——**决定是对的，但这也意味着
预设的三个验收锚点里有两个没被测到**。

**产出**：`docs/00_project/05_resugar-table.md`（160 行）
判定分布：**7 ARTIFACT / 1 REAL_BUG / 0 FAITHFUL / 0 UNCERTAIN**。

**结论**：可信，已采纳。锚点 2（`posBuffClear` 应判 `REAL_BUG`）命中，且它
额外指出该方法的调用分支不可达、"从未在原 mod 里被真正执行过"——与主控此前
独立发现的 `underCnt == 10` 死分支互相印证。

**🔑 最有价值的发现（新知识，不是复核）**：
`// $VF: Unable to resugar` 这条注释底下**盖着至少两种不同的 resugar 缺陷**：
1. 边界颠倒（已知）——`downTo` 方向/初值被搞反
2. **布尔极性反转（新）**——内联 `while(cond){}` 丢了取反号，
   渲染成 `if (cond) break`，语义完全相反。
   实例：`RadarDataRecorder.removeDuplicates:212`

它还用 `ComplexServerRadarEntityData.checkIsSpited` 的原始字节码转储做了独立
交叉印证（那段同样用 `NextOp.has()`，字节码是 `ifeq exit`）。
**已把这条方法论更新写进 `AI_ONBOARDING.md` 6.1。**

**主控后续核查**：受此影响的 `toolStruct/container/NextOp.kt` 已重写，
查得重写版是 `while (direction.has(iterator))`，**极性正确**，未受该 artifact 影响。

**移交**：
- `ComplexServerRadarEntityData.checkIsSpited` 整个方法反编译失败（源码里全是
  原始字节码转储），超出循环扫描范围 → 派 `decompile-rescuer`
- 其余包尚未扫，需再派本 agent

**偏差**（已由主控修正）：
1. **产出又写去了 `docs/99_rebuild/resugar-sweep-radarEntity-radar.md`**，
   而非定义指定的 `docs/00_project/05_resugar-table.md`。
   **这是两次 B 组运行、两次都跑偏**——已判定为定义的结构缺陷（产出路径埋在
   正文 60 行之后），现已提到 frontmatter `description` + 正文第一屏的 ⛔ 横幅。
2. 本次运行时定义里还没有协作契约与登记簿协议（跑的是旧定义），本条由主控代填。
