# 待办事项清单

> 汇总整个逆向工程+前期重写过程中产生的全部具体行动项，按优先级分类。
> 完成一项请打勾，并在对应的详细文档里同步标记状态。

---

## P0 — 明确的bug修复（成本低，建议最先做）

- [x] 修复 `vector/Vec3IRange.contains` 逻辑反转（已用javap确认是真实bug，
  越界返回true、范围内返回false）→ **重写代码里已修复**，原mod代码若要
  参考需注意这个坑
- [ ] 验证 `weapon.vls/TileVLS.init()` 里 `cellMissileStatus` 被覆盖两次的
  疑似bug（预装弹药的STARE初始状态设计可能从未生效，待javap验证是否
  是真实缺陷还是反编译artifact）→ 走到阶段4写`weapon`时同步做
- [ ] **决定 `fireLivingAttackEvent` 的去重缺陷怎么处理**（2026-07-25 javap
  核实的原mod真实行为，非artifact）：去重集合从不清空，导致第二次发生
  同样 `(entity, source, amount)` 的攻击时会在调用链第一层就触发事件。
  重写已照实复现 + KDoc 标注，**未擅自修**——正确的修法（如按tick清空）
  会改变可观察行为，需要先确认原作者意图。详见
  `docs/99_rebuild/need-to-be-done.md` 第4.1节

## P1 — 已确认的功能缺陷（玩家可实际触发，优先级高）

- [ ] **ESSM可选但无实体类**——`UYQ21MissileLaunchSetGui.selectableWeaponTypes`
  列表里包含ESSM，但`mqiLaunchSer`没有处理ESSM分支，玩家选择后发射会
  静默失败。重写时至少先从可选列表移除，或尽快实现
- [ ] 检查其余可选武器列表（如果有类似列表）是否也包含了SM-3/SM2Block4/
  SRBOC/VLA这些已知无实体类的型号，一并处理

## P2 — 核心导弹型号补全（影响拦截系统的可玩性核心）

- [ ] **SM-3**（反导拦截弹）：需要
    - [ ] 完整的性能参数（参照`docs/99_rebuild/99_all-needed.md`装备参照表：
      射程/拦截高度按Block IA/IB/IIA分级）
    - [ ] 全新的`EntityXXX`导弹实体类（参照EntitySM2/EntityTcTM模式）
    - [ ] `motion()`所需的m(质量)/Th(推力)/CD0(阻力系数)三元组推进参数——
      可复用通用的跨音速阻力系数曲线，早期助推段可参照SM2Block4曲线，
      后期二三级+LEAP阶段需要全新设计（推力显著更高）
- [ ] **ESSM**（点防御导弹）：同上，参照 `docs/99_rebuild/99_all-needed.md`
  装备参照表的50G机动/短射程特性设计
- [ ] **SM2Block4**：同上，沿用SM-2曲线+Mk72助推器修正的思路
- [ ] **SRBOC**（干扰弹）：确认是否真的需要独立EntityXXX（也可能不需要复杂
  弹道，只需简单抛物线）
- [ ] **VLA**（反潜火箭ASROC）：同上

## P3 — machineO/machineI 空壳设备补全

- [ ] machineO的9个空壳设备（BMD/BMDL/BMDR/FCS2_31/NOLQ2/NORQ1/ORQ1/STR/TACAN）
  —— 参照`TileGunFCSBase`或`TileSPG62`的模式补充真实探测/瞄准逻辑
- [ ] machineI.uyk44的"纯枚举占位"6项（已用户实测确认）：
    - [ ] LAMPS（反潜直升机数据链）
    - [ ] VLA（uyk44语境反潜控制单元）
    - [ ] DataLINK4A（Link 4A协议，需要新的datalink实现，参照Link11模式）
    - [ ] TomahawkMissile（**最大的缺口**，需要设计一整套战斧巡航导弹系统：
      专属UYK44 Tile类override createTE + 发射平台 + 导弹实体 + 制导逻辑）
    - [ ] STR（表面天线，与machineO的`TileSTR`空壳是同一个东西，两处一起补）
    - [ ] HarpoonMissile（⚠️代码层面显示"完整实现"，但用户实测不可用——需要
      排查是否是下游EntityHarpoonMissile缺失，参照验证SM-3的方法确认）

## P3.5 — 反编译可信度缺口（写对应模块前必须先解决）

- [ ] **`LaunchableMissileType` 的 5/7 个 object 用了 Kotlin 默认参数位掩码**
      （2026-07-25 `enum-arg-extractor` 发现）——**反编译源码里那些物理参数字面值
      不保证是实际生效值**。走合成构造器时，被掩码标记的参数会在构造器内部被
      默认值覆盖，而 Vineflower 照抄的是形参默认值表，不是实际传入值。
      **阶段4 写 `missile` 之前必须逐个 javap 核实**——这些是射程/升限/速度这类
      直接影响弹道的数，抄错了拦截解算全盘失真。
      参照 `docs/enums/enum-wire-values.md` 里 `GunLaunchItemPhase` 的判别方法：
      看 `invokespecial` 走的是真构造器还是带 `DefaultConstructorMarker` 的合成版

- [ ] ⚠️ **抢救两处"已重写但当时看不到原方法体"的方法**（2026-07-25 扫描发现）：
      `cable/MasterPort.kt:84` 和 `toolStruct/Coefficients.kt:140` 是 Vineflower
      彻底反编译失败的方法（源码里只剩 `$VF: Couldn't be decompiled` + 字节码注释），
      **而 `cable` 和 `toolStruct` 都已经重写完并通过测试**——说明当时是在没有
      原方法体的情况下写的，正确性没有依据。
      派 `decompile-rescuer` 用 CFR + javap 抢救出来，**与重写版本逐条比对**。
      这是验证既有代码，不只是补资料。全部受影响文件：
      `grep -rn "Couldn't be decompiled" decompile_clean/`（11 个文件）

- [ ] 用 `resugar-sweeper` 跑一次全语料循环边界扫描，产出对照表
      （`enum-arg-extractor` 已验证 agent 产出可信，这个可以放心跑）

## P4 — 架构级优化（重写时的设计改进机会，非bug）

- [ ] `TileVLS.init()`里可以移除对`cellMissileStatus`的多余覆盖（如果P0
  验证后确认是真实bug）
- [ ] mqo模型解析层的预烘焙优化——把canister类重复率高的模型，从运行时
  文本解析改为构建时转换成二进制格式（注意：渲染层已用Display List
  缓存，不需要改动，只需优化解析层）
- [ ] `radarEntity/recording`的录像回放缺少关键帧机制——建议加入周期性
  完整快照（如每500帧一次），把倒退录像的最坏情况从O(录像总长度)
  降到O(关键帧间隔)
- [ ] `missile.item`的15个空壳委托类可合并为参数化实现，减少重复样板代码
- [ ] `Tool.getMSItemStack`的巨型if-else链可改写成`when`表达式或Map查找

## P5 — 设计扩展（你之前提出的新想法，长期规划）

- [ ] IR/热信号导引头机制（SM-3/SM2Block4末端自主寻的，脱离CD指令制导）
- [ ] 按飞行速度+高度计算摩擦热的模型，喂给上面的热信号系统
- [ ] 完善的导弹能量/燃料账本（真正的火箭方程：燃料消耗→质量减少→推重比
  变化），目前只有运动学层面的`predictedSpeed`/`motion()`，没有真正的
  能量学账本

## P6 — 重写代码进度（权威版见根目录 `progress.md`，此处只留粗粒度索引）

**阶段0 地基 ✅ / 阶段1 横切基础设施 ✅（均已收尾并提交）**

- [x] `vector` — Vec2D/Vec3D/Vec3I/Vec3IRange + 序列化扩展（含bug修复）
- [x] `matrix` — Mat3x3D
- [x] `enums` — 状态机去反射化 + SM-2完整模型 + WeaponType修正为4种真实类型
      + CanisterType家族 + LauncherType/VLSType/RadarType修正
- [x] `cable` — 端口协议 + BFS遍历 + 物理电缆洪水填充 + GZIP分片序列化
- [x] `toolStruct` — 9个子包 + 补齐的4个类；5类因跨阶段依赖转欠账
      （math/diagnostics/container/tick/launchingitem/power/aiming/radar/capability）
- [x] `observer` / `exception`（commit 2e959ec）
- [x] `network` **A层基础设施**（commit 623046d）——B层64个消息类按约定
      随各业务模块补，见下
- [x] `coreMod` + `hooks` — ASM字节码注入（commit d8f356b），
      同时回补 `sendToLoadingPlayers` 欠账
- [x] **测试基础设施正规化** — `src/test/kotlin` + JUnit 5 + `kotlin.test`，
      5套烟雾测试迁移为独立`@Test`，现共62个用例，`./gradlew test` 全绿

**`toolStruct` 缺口处理结果**（2026-07-25）

曾发现 10 个类从未重写。核对依赖后：**能写的 4 项 285 行已补完**
（commit da7fc0a，12 项测试）；余下 5 项 1103 行是真实的跨阶段阻塞，
已并入下方"跨阶段约定/欠账"。

- [x] `EntityBasicInfo` / `WeaponEntityData`+`WeaponEntity` / `Link11Mode` / `ASMRandom`

**阶段2（已完成）**

- [x] `radarEntity` — 雷达追踪核心
- [x] `radar` — `EntityRadar.updateRadar` 主引擎 与 基础雷达方块
- [x] `radar` — LSD 显示系统
- [x] `radar` — 其余 6 个型号 Block/Tile
- [x] 回补 `MissileTarget.kt` 占位与网络 B 层消息类
- [x] `machineI.uyk43` — 核心枢纽CD，全项目最复杂模块
- [x] `machineI.uyk44` — 8种发射台与火控控制器
- [ ] 阶段3-5 其余模块 — 见 `REBUILD_PLAN.md`

**跨阶段约定/欠账**（每条都绑定在某个未来模块上，别漏）

- [ ] network **B层64个消息类**：每写一个业务模块，顺带把它名下的消息类
      写掉并在 `PacketHandlerASM.init()` 取消注释注册
- [x] `toolStruct/launchingitem/MissileTarget.kt` 占位 → 待 `radarEntity`
- [ ] `cable/serializer/CableWireFormat.kt` 的 `ChunkedPacketSink` → 只差 B层
      消息类 `CableConnectionDataPacketMessage`（PacketId=96），发送基础设施已就绪
- [ ] `network/TileEntityMessage.kt` 的 `ActsWorldResolver` seam →
      待 `acts` + `machineI.uyk43` 写完后安装真实 resolver
- [ ] **`toolStruct` 的 5 个跨阶段阻塞类**（1103行）：
      ~~`WeaponRadarEntityData`(98) → 待 `radarEntity.server`~~ ✅已随 `radarEntity` 补完；
      `Tool`(247)/`VlsModuleCell`(20) → 待阶段4 `weapon.vls`；
      `GunLaunchingItem`(383)/`MissileLaunchingItemViewOfGunLI`(355，适配器模式之二)
      → 待 `machineI.uyk43`+`missile`+`gui`

## P7 — 低优先级 / 锦上添花

- [x] 统计模型/贴图/音效资产清单（数量、格式、命名规律）——为重写时的
  资产迁移做准备，非紧急，可以等真正要动手迁移资产时再做 （✅已迁移至 asm DOMAIN 并完成扁平化合并）
- [ ] 查证`LSD`的全称（代码里查不到，需要外部考据或原作者笔记）
- [~] 核对`Vec3IRange.contains`修复以外，是否有其他类似的反编译artifact
  误判为bug或反过来的情况。**进行中**：截至 2026-07-25 已用 javap 核实 5 处
  （4处循环resugar：1真bug + 3假警报；1处 `fireLivingAttackEvent` 布尔
  表达式：反编译准确）。方法论已固化进 `AI_ONBOARDING.md` 6.1 节，
  后续每次遇到"诡异控制流"照做即可，不必再单列为待办
- [ ] **核对各文档里的统计数字**——已发现两处错误并修正（machineO 空壳
  设备数"7"实为 9，5+7=12≠14 是算术上的破绽；uyk44 未完成项"5项"实为 6项，
  漏了 STR）。教训：**列表里的名字是可信的，标称的数量不可信**，
  引用数字前先数一遍名字或核对真实文件列表

---

## 参考文档索引（做以上任务时对应查阅）

- 完整精读成果：`docs/00_progress.md`（全局导航，正文标题写作"00_总览"）
- 装备考据数据：`docs/99_rebuild/99_all-needed.md`（正文标题"装备参照表"）
- 完成度详情：`docs/99_rebuild/need-to-be-done.md`（正文标题"完成度总清单"，
  本清单的详细版本）
- 精读+重写进度追踪：`progress.md`（根目录）

> 早期文档提到的 `docs/00_project/01_module-map.md` 从未创建过（git 全历史
> 无该文件），引用已删除。整体架构图见 `AI_ONBOARDING.md` 第4.1节。