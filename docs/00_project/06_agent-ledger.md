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

**产出**：`docs/enums/enum-wire-values.md`（308 行）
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
   而非定义指定的 `docs/enums/enum-wire-values.md`。已挪回并改名。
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

---

## 2026-07-25 · resugar-sweeper · 第 2 次

**范围**：`decompile_clean/asm/toolStruct/`（61 个 `.kt`）+
`decompile_clean/asm/machineI/`（91 个 `.kt`），合计 152 个文件。
**未覆盖**：其余包（`machineO`/`weapon`/`missile`/`gui`/`acts`/`block`/
`particle` 等），需要再派。

**产出**：`docs/00_project/resugar-runs/toolStruct-machineI.md`（197 行，
新增独立 run 文件，未碰权威表）。

**结论**：javap 逐条核实 6 处循环边界，**全部 ARTIFACT**（0 REAL_BUG，
0 UNCERTAIN）。另有十余处 `hasNext()`/`any{}`/`firstOrNull{}` 等人工核对
极性/边界后确认标准降糖，未逐条 javap（理由记在产出文件第四节）。

**发现**：
1. `CMath.kt:144`（正弦查表）/ `Coefficients.kt:249 calcST` / 
   `MissileLaunchingItemTcTM.kt:118`（航点反序列化）/ `GLTool.kt:50-56,73-79`
   （两个 `drawCircle`）—— 均为标准边界颠倒 artifact，风险低。
2. **`ASMRandom.kt:29`（高风险）**——随机数查找表初始化，反编译边界颠倒会让
   256 项表全为 0（静默改变随机效果而非崩溃）。**主控已核对**：重写代码
   `ASMRandom.kt`（`toolStruct`，已完成模块）写的是
   `for (i in 0..TABLE_SIZE - 1)`，256 项全填，**未受此 artifact 影响**，
   虚惊一场。
3. **`LIContainer.kt:157`（高风险，`machineI`，尚未重写）**——
   `remakeLINumIndexTable` 里 `hasNext()` 布尔极性反转（`NextOp.has()` 家族
   的新实例，标准 `Iterator.hasNext()` 也中招）。照抄会让发射物 id 索引表
   在任何一次移除操作后永久清空。**阶段2写到这个类时必须直接查表纠正**。

**移交**：
- `machineI/uyk43/TileUYK43_CD.kt` 是 CFR 反编译产物（Vineflower Kotlin
  插件对该类崩溃），语法是显式三段式 for，边界肉眼可见，不属于本次"隐藏
  边界"扫描范畴，未纳入判定。CD 是全项目最复杂的核心算法，建议留到阶段2
  真正动手写 CD 时再派 `bytecode-verifier`/`decompile-rescuer` 重点核实，
  不需要现在插队处理。
- 其余包尚未扫，需要再派 `resugar-sweeper`。

**偏差**：无。严格只写了指定的 run 文件，未碰权威表、登记簿本体（由主控
代填本条）、`decompile_clean/` 或重写工程。

---

## 2026-07-25 · decompile-rescuer · 第 1 次

**范围**：`cable/MasterPort.$$setData(Boolean,Int,Int,Int)` 一个方法（Vineflower
彻底失败），外加为定论所必需的交叉核实：两个合成 lambda 类
（`MasterPort$$$setData$1$slavePort$1/$2`）、`MasterPort.tryConnectTo` /
`setAccept` / `checkValid`、`Connection.<init>` / `disconnect`、
`SlavePort.setAccept`、`PortsContainer.doIo` / `doResetPhase`（均已跑 javap）。
**未覆盖**：`toolStruct/Coefficients.kt:140`、`radarEntity` 的 2 处、
`radar/lsd/TileLSD.kt` 3 处 —— 名册第 4 节移交清单里与本条并列的另一个
Vineflower 失败点（`Coefficients`）**本次没做**，需再派一次。
`Connection.isValid` **只读了反编译源码，没单独跑 javap**（见"偏差"）。

**产出**：`docs/cable/cable.md` **追加第 10 节**（134 → 513 行，新增 379 行）。
含：三路一致性表、两个 lambda 谓词的字节码定论、完整 Kotlin 伪代码、
13 行逐段字节码偏移对照表、原 mod 语境（tag 1/2/3 线协议 + 客户端全量清空机制）、
**与重写版 9 条逐条比对（D1–D9）**、原 mod 自身 2 个可疑点（S1/S2）、置信度汇总表。

**结论**：`$$setData` **全部 239 字节（偏移 0–238）已完整还原，无残留、无 LOW 段落**。
CFR 对这个方法**完全成功**（Vineflower 的 Kotlin 插件才是失败原因），
与 javap 逐指令一致。方法本质是**客户端网络反序列化的全量重建路径**
（唯一调用者 `ConnectionHandlerClient.PacketReader.doIo`），不是存档恢复。
`toY <= 0` 是"无对端"哨兵（写端发 `-1`）。两个 lambda 谓词经合成类
`BootstrapMethods` 定论为 `{ it.accept }` 与 `{ !it.hasConnection }`，
**与 `tryConnectTo` 的 filter 完全一致 —— 恢复路径没有跳过 slave 侧检查**。
循环边界（`$$setData` 与 `tryConnectTo` 各一处）均已核实**正确，无 resugar 缺陷**。

**移交**（⚠️ 全部指向已"测试全绿"的 `Aegis-System-Mod/.../cable/Ports.kt`）：

1. **🔴 P0 · `disconnect()` 只清一侧（D4）**。原 mod 的 `disconnect` 挂在
   `Connection` 上，一次清两端（javap `Connection.disconnect` 偏移 0–26：
   `from.setConnection(null)` + `to.setConnection(null)`），**结构上不可能只断一侧**。
   重写版拆成 `MasterPort.disconnect()` / `SlavePort.disconnect()` 各清自己，
   且**没有任何生产代码同时调用两者**。只调 master 侧 ⇒ slave 的
   `hasConnection` 永久为 true ⇒ 被 `tryConnectTo` 的 `slave.hasConnection` 过滤
   永久排除 ⇒ **该 slave 端口彻底废掉**；`InfinitySlavePorts` 的槽还会单向增长。
   **测试 `CableTest.kt:67` 名叫「disconnect 真正清除两侧连接」，却自己手工调了
   两次 `disconnect()` —— 测试名断言的性质正是被测代码不具备的性质。**
   → 请主控复查并修：把 `disconnect` 收回 `Connection`（或 master 侧反查清 slave），
   同时把该测试改成只调一次。

2. **🔴 P0 · `accept = false` 不再断开连接（D5）+ `isValid` 丢了 accept 检查（D6）**。
   原 mod 两侧 `setAccept` 字节码同构：`putfield accept; if (!value) connection?.disconnect()`
   （javap `MasterPort.setAccept` / `SlavePort.setAccept` 偏移 0–26）。
   重写版是裸 `var accept: Boolean = true`，无副作用；而重写版 `Connection.isValid`
   又少了原版的 `!from.accept → false` / `!to.accept → false` 两条。
   **两条复合 ⇒ 幽灵连接可无限期存活在一个"不接受连接"的端口上**，
   reset 阶段也查不出来。这同时意味着原 mod 里 **tag=3 拆连接的唯一机制在重写版失效**。
   → 两条一起修才有意义。

3. **🟠 P1 · `tryConnectTo` 返回值极性反转（D3）**。javap 偏移 6–19 证实原版
   在「已有连接」和「不接受连接」两种情况都 `iconst_1; ireturn`（返回 **true**），
   `false` 只表示"想连但连不上"。重写版 `Ports.kt:63` 是 `return false`。
   **`CableTest.kt:65` 把反了的行为写成了期望值**（`assertFalse(..., "重复连接应返回 false")`）。
   当前唯一调用者丢弃返回值，故暂无实际后果；但改正时**必须同步改测试断言**。

4. **🟡 P2 · 恢复路径整体缺失（D1）**，且写它之前必须先知道 4 件事，
   都在第 10.5 节 D2/D7/D8/D9：
   (a) `(0,-1,0)` 必须映射成 `null`，不能构造 `Vec3I(0,-1,0)`；
   (b) 类型不匹配要**静默**，不要加 Logger（客户端每包都会大量触发）；
   (c) **不能复用 `tryConnectTo`** —— 原版按坐标直接查 tile，完全不走电缆图搜索，
       客户端也未必有完整拓扑；需要独立的 `restoreConnection(accept, pos)`；
   (d) 必须实现 `doResetPhase` 的**全量清空**语义（`nullSetReset` ThreadLocal
       让 `checkValid` 无条件 disconnect），否则会写成增量更新——与原 mod 不同的东西。
   `PortsContainer.kt` 目前也缺 `doIo` / `doResetPhase` / `doConnectPhase` 三个方法。

5. **🟡 P2 · 名册第 4 节移交清单里的 `toolStruct/Coefficients.kt:140` 本次未做**，
   需再派一次 `decompile-rescuer`。另有 `radarEntity` 2 处 +
   `radar/lsd/TileLSD.kt` 3 处（其中 `ComplexServerRadarEntityData.checkIsSpited`
   是 `resugar-sweeper` 已登记的移交项）。

6. **🔵 参考 · 原 mod 自身 2 个可疑点（S1/S2，均 MEDIUM）**，见 10.6：
   同一同步包内 master 先于 slave 处理，可能让连接晚一个周期恢复（客户端闪烁）；
   线协议只传对端 tile 坐标不传端口序号，`InfinitySlavePorts` 场景下客户端挑的槽
   未必是服务端那个（数量守恒，映射可能不同）。**这两条不必修**，记录以防将来
   把它们误当成重写引入的 bug。

**偏差**：
1. **`Connection.isValid` 只读了 Vineflower 输出，未单独跑 javap**——
   D6 因此标 MEDIUM 而非 HIGH。主控若要据 D6 改代码，建议先补一次
   `javap -c com...cable.Connection` 核实那两条 `accept` 检查。
2. 协作契约第 3 节写"登记簿由主控独占写入，agent 不要碰"，但本次派活消息与
   agent 定义都明确要求 agent 自行追加。**已按派活消息执行追加**（写前后各读一遍、
   断言原内容未被破坏），**同时把本条目全文放进了最终回报**，主控若发现并发
   丢失可直接从回报里恢复。这处规则冲突建议主控裁定并统一。

---

## 2026-08-29 · 主控接手 · cable D3–D6 修复

**范围**：依据 `docs/cable/cable.md` 第 10 节的字节码定论，修复重写工程
`Aegis-System-Mod/src/main/kotlin/mil/usn/asm/cable/Ports.kt` 中已确认的
D3–D6；同步扩充 `CableTest.kt` 并校正文档中的当前项目状态。

**实现**：
1. `Connection` 改为同时持有 master/slave 两端，连接建立、断开均原子更新两端；
2. 任意一侧调用 `disconnect()` 都会释放双方端口；
3. 任意一侧 `accept = false` 会立即断开当前连接；
4. `Connection.isValid` 恢复两侧 `accept` 检查，并验证两端 tile 身份与可达性；
5. `MasterPort.tryConnectTo` 恢复原版返回语义：禁用/已有连接返回 `true`，
   只有尝试连接却找不到可用 slave 时返回 `false`；
6. 两端事件均在一致状态下发出，监听器迭代使用快照，避免通知期间修改集合。

**验证**：`CableTest` 从 6 项扩至 11 项，覆盖单侧断开、slave 侧断开、两侧
`accept=false`、禁用端口、无可用 slave、双方事件顺序；JDK 8 下定向测试全绿。
随后以 `./gradlew test --rerun-tasks` 强制重编译并跑完整套件，70/70 全绿。

**剩余欠账**：D1 客户端全量恢复路径仍未实现，继续绑定
`CableConnectionDataPacketMessage`（PacketId 96）及 `PortsContainer` 的网络阶段方法；
本次没有把该路径伪装成普通 `tryConnectTo`，避免偏离原版的坐标直连和全量清空语义。

**环境定论**：该旧版 Kotlin/Gradle 工程必须使用 JDK 8。JDK 25 会在 Kotlin 1.7.0
编译器解析版本号时以 `IllegalArgumentException: 25.0.3` 失败，不属于源码回归。

---

## 2026-08-29 · 主控接手 · P0.1启动与注册收敛（第一轮）

**实现**：

1. 删除占位`ModAegisSystem`，将creative tab、proxy数据和GUI owner全部收敛到
   `AegisSystemMod`；
2. preInit按Logger→config→network→registry顺序接线，init注册GUI handler、
   Tick/config/ServerEntityRadarAccess事件并调用proxy renderer/init；
3. 建立权威注册清单，注册UYK43、UYK44、OPS20、OPS24B、OPS28、
   SPS49、SPY-1D V5/V6及已迁入Tile子类；
4. 客户端绑定UYK43和六种雷达renderer，creative tab图标改为UYK43；
5. 修正OPS24B与SPY-1D V5/V6的贴图路径，并为CoreMod声明MC 1.7.10版本。

**验证**：JDK 8下74/74 JUnit通过，`assemble --rerun-tasks`通过。
Forge客户端实际启动，CoreMod注入成功，FML识别4个Mod，出现
`AegisSystemMod initialization complete`与`successfully loaded 4 mods`，进入主菜单；
修正后无ASM域贴图缺失。

**未完成**：尚未自动操作原生Minecraft界面进入集成世界，因此创意栏取物、
放置、模式切换和NBT重载仍保持未验收。GUI具体容器/界面也未迁入，
当前handler是安全的统一路由接缝，会拒绝未实现GUI。

---

## 2026-08-29 · 主控接手 · P0.1验收与P0.2第一批

**范围**：重写工程的旧注册名兼容、Forge集成世界回归、`TickEventManager`、
`PortsContainer`阶段、物理CableNetwork邻接解析；同步根目录状态文档。
**未覆盖**：真实Cable Block/Tile世界适配器、Packet 96/99、客户端D1恢复、
EntityRadar热路径、UYK43真实Tile状态机。

**产出**：

1. Aegis-System-Mod commit `7a3b7e9`：早期`tile.UYK-43/44`方块与物品ID迁移；
2. Aegis-System-Mod commit `576c156`：双端Tick队列、更新合并、三阶段屏障、
   失效/卸载清理、PortsContainer reset/connect、物理网络邻接核心；
3. 测试总数74→83；新增5项Tick生命周期、3项端口/拓扑及1项注册迁移测试；
4. 集成世界完成UYK43/OPS20取得、放置、正常退出、重载持久化及新Tick回归。

**结论**：P0.1可关闭；P0.2的调度器与纯逻辑核心完成，但生产世界适配和网络同步
仍是阻断项，状态保持进行中而非完成。

**移交**：下一步把真实Cable Block/Tile注册到世界适配器，然后按原版全量协议
实现Packet 96/99、`PortsContainer.doIo`与D1坐标恢复；客户端恢复不能复用服务端
拓扑搜索。

**偏差**：无。用户已有的AT删除与`sounds.json`/`mcmod.info`改动未纳入代码提交。

---

## 2026-08-29 · 主控接手 · P0.3 radar热路径收敛

**实现**：逐段对照原jar字节码重写`EntityRadar.updateRadar`与自动武器热路径，
修复集合包裹、订阅时机、耗尽iterator、两处空拦截区间和遗漏的第二次射线；恢复
`WeaponEntityData`真实实体/雷达航迹双适配器、原版5格编队邻接、编队建立/分裂、
成员编队号传播、可见系统合并及真实中心更新。无目标计时恢复为方法调用。

**测试**：新增`EntityRadarTest`与`FormationRadarTest`共11项，覆盖航迹新增、
NotFound、重获、删除、编队5格边界、2+2分裂、同步/录像器单次投递、风险选择、
双高度遮挡、俯仰/方位和提前量上界。JDK 8下完整103/103测试通过，`assemble`
完成compile、reobf、shadow与打包。

**产出**：Aegis-System-Mod commit `f9cb580`。

**移交**：P0.3关闭，下一步P0.4：UYK43模式切换创建真实Tile子类，绑定真实CD
坐标与RadarSystemInfo，再接通cable业务阶段和LI/导弹/GunLI状态机。真实设备驱动的
游戏内探测链随P0.4一起验收。

**偏差**：无。重写工程中用户已有的AT删除与`sounds.json`/`mcmod.info`改动继续
保持原暂存/未暂存状态，未纳入本提交。

---

## 2026-08-30 · 主控接手 · P0.4–P0.6最终收口

**实现**：

1. 恢复SPY-1D四面阵列、雷达地平线、20格最小距离、450 km上限及遮挡；修正
   原字节码把阵列Y中心误写成X平均值的真实几何缺陷；
2. 完成物理WCS门槛后的自动敌方航迹分配、Packet 18/19全量/增量LI同步、
   moving-target前置点与飞行中制导；GunLI在舰炮运行时前显式Disabled；
3. 新增UYK43/UYK44最小模式GUI、绑定服务端容器、CD雷达/LI观察订阅、物理
   雷达右键电源和Power 69/71；补CD/SPY状态NBT与8个P0设备可见贴图兜底；
4. 全部16个现有handler显式校验Side并封送主线程；9个C2S注册统一校验距离、
   区块、编辑权限、绑定GUI能力、payload/gzip/集合边界，Packet 99按玩家限流；
5. `ServerEntityRadarAccess`弱引用和玩家观察列表并发安全；客户端世界卸载清
   Cable分片、航迹、编队、调试点和搜索原点；服务端启停清Link11全局引用；
6. `TileVLS.init()`状态二次覆盖经javap确认是真实原mod bug；受击事件永久去重
   改为线程内重入深度（commit `dd1a5e9`）。

**验证**：重写工程commit `10a1d69`；JDK 8下`clean test assemble`通过，
155/155测试全绿，reobf/shadow发布Jar约4.9 MiB。Forge客户端连续两次进入同一
`New World`，FML加载4个Mod，CoreMod三类钩子和双端SimpleImpl握手正常，
Packet 96/99未复现`Incorrect cable record tag 2`，保存、重载和关闭钩子正常。

**范围边界**：P0完成不代表全mod完成。MQO/TESR用标准方块渲染兜底；LSD回放、
ACTS resolver、完整GunLI/VLS和缺失导弹型号仍按P1以后清单推进。用户已有的
AT删除（staged）与`sounds.json`/`mcmod.info`编辑（unstaged）未进入代码提交。

---

## 2026-08-30 · 主控接手 · 模型导入、TESR与贴图第一批

**实现**：

1. 用CPU数据层重写MQO文本导入，支持厘米缩放、多边形三角化、UV、facet平滑
   法线及UTF-8/Windows-31J自动识别；向Forge `AdvancedModelLoader`注册适配器；
2. 模型按资源缓存，OpenGL Display List只在渲染线程首次显示时创建，资源包重载
   会释放并重建，避免原版后台线程触碰OpenGL；
3. UYK43、UYK44、OPS-20、OPS-24B、OPS-28、SPS-49、SPY-1D V5/V6切换为真实
   MQO TESR；恢复四向朝向、OPS-28/SPS-49旋转部件、SPS-49缩放及规范化贴图；
4. 全部45个MQO与18张模型贴图纳入资产测试；13个OBJ保留给Forge原生加载器，
   随对应weapon/missile/设备运行时迁入renderer。

**验证**：重写commit `f3687af`；JDK 8下160/160测试、`clean test assemble`、
reobf/shadow通过。Forge客户端两轮载入`New World`，现场截图确认大型阵面、旋转
雷达几何与贴图实际显示；日志无新增模型解析、Display List或OpenGL异常。

**边界**：本批完成当前已注册的8个设备，不虚构尚无Block/Tile运行时的武器展示
壳。LSD、weapon/missile和`machineI_other`模型随对应业务模块继续。用户已有的
AT删除（staged）与`sounds.json`/`mcmod.info`编辑（unstaged）仍未纳入提交。

---

## 2026-08-30 · 主控接手 · 模型表现层第二批

**实现**：

1. `RotateModelTile`保存前一Tick角度，OPS-28/SPS-49渲染器使用partial tick沿短弧
   插值，解决低帧率下按Tick跳动及跨0°反向旋转；
2. 角度归一化与环绕插值加入自动测试；物品栏、手持和掉落物明确维持原始方块贴图
   图标，不引入3D MQO预览。

**验证**：重写commit `aeb28bc`；JDK 8下163/163测试及`clean test assemble`通过。
Forge客户端再次进入`New World`并完成4 Mod双端握手；日志未出现新的模型、贴图或
OpenGL异常。Kotlin MR-JAR的Forge ASM5扫描警告与Forge版本检查JSON警告为既有开发
环境噪声。

**下一步**：实现控制台通电/屏幕发光状态，并建立覆盖世界模型、原始物品贴图图标和
资源包重载的视觉回归场景；OBJ和武器/导弹renderer仍与对应业务运行时一起迁入。
