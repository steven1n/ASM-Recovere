# 待办事项清单

> **归档状态（2026-08-30）**：本清单保留逆向阶段产生的P0–P7详细欠账，不再是当前
> Agent的派工入口。当前工作包与积压的权威版位于`Aegis-System-Mod/docs/tasks/`；
> 只有被提升为含范围、禁区、验收和验证命令的工作包后才能实施。

> 汇总整个逆向工程+前期重写过程中产生的全部具体行动项，按优先级分类。
> 完成一项请打勾，并在对应的详细文档里同步标记状态。

---

## P0 — 最小可运行闭环（✅ 2026-08-30完成）

> 2026-08-29代码质量审计曾确认工程尚未形成游戏内闭环；以下整改项现已全部
> 在2026-08-30关闭。完成边界、验收证据和后续欠账见
> `docs/00_project/07_code-quality-audit.md`。

### P0.1 启动骨架与注册

- [x] 合并`AegisSystemMod`与占位`ModAegisSystem`，全工程只保留一个权威Mod入口
- [x] 在正确阶段接通`Logger.registry`、`ASMConfigCore.loadConfig`、
      `PacketHandlerASM.init`、`proxy.init`及客户端renderer注册
- [x] 注册Tick/config/ServerEntityRadarAccess事件和GUI handler
- [x] 修复creative tab图标及所有Block的tab引用
- [x] 注册当前已迁入的六种雷达Block/Tile，并建立注册清单测试
- [x] Forge客户端烟雾验收：Mod/CoreMod/8个Block及renderer初始化成功；进入
      集成世界后用创意模式取得UYK43/OPS20、完成放置，并在正常退出重载后按
      原坐标验证两者仍存在；早期重写误用的`tile.UYK-43/44`方块/物品ID也已迁移

### P0.2 cable运行时闭环

- [x] 实现`TickEventManager`的服务端/客户端队列、更新标记、三阶段屏障、
      失效Tile裁剪与世界卸载清理（commit 576c156，5项生命周期测试）
- [x] 实现`PortsContainer.doResetPhase/doConnectPhase`及基于物理`CableNetwork`
      的邻接解析算法（同commit，3项新增端口/拓扑测试）
- [x] 把`WorldCableConnectionResolver`接入真实Cable Block/Tile的世界查找与
      放置/拆除注册；同时修复不兼容颜色屏障错误合并信号网络的问题
- [x] 实现PacketId 96/99消息、原版final-id协议、分片发送与重组
- [x] 实现D1客户端全量清空后按坐标恢复连接；先应用端口状态再建连接，
      不复用服务端拓扑搜索且不依赖Tile记录顺序
- [x] 集成烟雾：White/Gray/Black三种Cable放置、Packet 96/99入服同步、
      正常退出与重载持久化通过；真实设备连接业务场景并入P0.4验收

### P0.3 radar热路径重新验证

- [x] 对`EntityRadar.updateRadar/autoWeaponRadarInternal`逐段跑javap，重写而非
      局部修补：修正集合包裹、订阅作用域、错误iterator、反向区间和二次射线
- [x] 消除`EntityRadar`中的`Any`、危险强转、标签循环和反编译临时变量
- [x] 测试航迹新增/更新/丢失、编队分裂、玩家同步和录像器各恰好一次
- [x] 测试火炮目标选择、遮挡、俯仰/方位限制及提前量边界

完成于重写工程commit `f9cb580`；新增11项radar/formation回归，JDK 8下完整
103/103测试及`assemble`通过。真实CD驱动的游戏内探测链并入P0.4验收。

### P0.4 UYK43真实状态机

- [x] UYK43模式切换创建/替换9种真实Tile子类，并覆盖NBT与Packet 73往返
      （重写工程commit `518c5c6`）
- [x] `ServerEntityRadarAccess`在CD首tick绑定真实Tile及坐标，不再默认`(0,0,0)`
- [x] 接通CD/WCS及表面雷达→UYK44→CD端口容器、三阶段业务回退和本机
      `RadarSystemInfo`，只把已连接的真实物理天线交给雷达引擎
- [x] 恢复`TileUYK43_SPY1D.canSeeEntityAt`地平线/方位/遮挡算法，并完成
      SPY-1D×4→UYK43→CD的探测回归
- [x] 完成自动WCS目标分配和Packet 18/19 LaunchingItem全量/增量同步；使用
      真实`MissileId`索引、bounded gzip线格式、首次全量快照和后续增量
- [x] 删除随机UUID注销stub；缺失/死亡实体按`listMissiles`真实UUID移出map
- [x] 恢复飞行中导弹目标点/制导更新；无实体、死亡、失踪超时、越界和不支持
      制导的导弹均安全退出
- [x] `GunLIController`在weapon依赖落地前显式禁用，返回稳定原因且有回归测试
- [x] 最小玩家入口：UYK43/UYK44模式GUI、CD观察者订阅、物理雷达右键电源、
      Power 69/71同步；模式、电源、Link11/ACTS状态可持久化

### P0.5 网络与验收门槛

- [x] 所有当前注册的服务端handler校验方向、玩家距离、GUI会话/权限和payload边界
- [x] 核实SimpleImpl线程模型，world/tile修改统一切回Minecraft主线程
- [x] 修复`ServerEntityRadarAccess`弱引用及玩家观察列表的跨线程访问
- [x] 建立模块Definition of Done：源码无未登记stub、已注册、tick/network/NBT
      接通、单元测试+游戏happy path、JDK 8下test+assemble全绿

P0最终验收：重写工程commit `10a1d69`；JDK 8下155/155测试、`assemble`、
reobf/shadow打包通过。Forge客户端连续两次加载同一集成世界，4个Mod、CoreMod、
客户端/服务端握手、Packet 96/99、保存重载均正常；当时设备使用标准方块渲染兜底。

## P0.6 — 已知局部bug与原mod行为核实

- [x] 修复 `vector/Vec3IRange.contains` 逻辑反转（已用javap确认是真实bug，
  越界返回true、范围内返回false）→ **重写代码里已修复**，原mod代码若要
  参考需注意这个坑
- [x] 修复 cable 端口D3-D6语义差异（2026-08-29）：`Connection.disconnect()`
  双向释放、`accept=false`自动断连、`tryConnectTo`返回极性、`isValid`两端
  accept/世界对象校验；新增5项回归测试
- [x] `javap -p -c`确认`weapon.vls/TileVLS.init()`确实先按弹药写入
      `NONE/STARE`，随后在字节码267–325无条件新建全`NONE`数组覆盖；是真实
      原mod bug而非反编译artifact。weapon阶段重写时只保留一次正确初始化
- [x] 修复`fireLivingAttackEvent`永久去重缺陷：重写改为线程内调用链深度，
      最外层`attackEntityFrom`恰好发一次事件，并在每条返回/显式异常路径退出；
      相同参数的下一次独立攻击不再被历史记录影响（commit `dd1a5e9`）

## M1 — 模型导入、渲染与贴图（当前表现层主线）

- [x] 安全重写MQO导入：厘米→方块缩放、多边形三角化、UV、facet平滑法线、
      UTF-8/Windows-31J自动识别及严格错误定位
- [x] 向Forge `AdvancedModelLoader`注册MQO适配器；OBJ继续使用Forge原生加载器
- [x] CPU模型缓存与资源包重载清理；Display List只在渲染线程创建，不复现原版
      “后台线程触碰OpenGL”的隐患
- [x] 恢复UYK43、UYK44、OPS-20/24B/28、SPS-49、SPY-1D V5/V6真实TESR，
      包含方块朝向、OPS-28/SPS-49旋转部件、原始缩放和规范化`asm:`贴图路径
- [x] 45个MQO全部解析、18张模型贴图全部解码；P0设备动画组与TESR契约有测试
- [x] JDK 8下163/163测试及`clean test assemble`通过；Forge两轮进入世界，
      现场确认模型/贴图/Display List渲染，无新增模型或OpenGL异常
- [x] OPS-28、SPS-49旋转部件改为partial-tick短弧插值；跨0°不反向跳转，角度
      归一化与环绕行为有单测（commit `aeb28bc`）
- [x] 保持物品栏、手持和掉落物使用原版方块贴图图标；不为当前设备引入3D物品模型
- [ ] 为控制台屏幕与电源状态补充发光/关闭视觉，并建立覆盖世界模型、原始物品贴图
      图标和资源包重载的截图验收场景
- [ ] 随后续设备迁入扩展13个OBJ与weapon/missile/machineI_other renderer；
      未注册、无Tile运行时的模型暂不制造脱离业务的展示壳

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

- [~] ⚠️ **抢救并核对两处反编译失败的方法**（2026-08-29 更新）：
  - [x] `cable/MasterPort.kt:84`：已用 CFR + javap 恢复并逐条比对，
        同步修复 D3–D6 双向断连、`accept=false`、返回值和端点校验语义。
  - [ ] `toolStruct/Coefficients.kt:140`：仍需用 CFR + javap 恢复并与重写版比对。
  - [ ] 继续处理 `decompile_clean/` 其余含 `Couldn't be decompiled`
        的文件，并将结论登记到 agent ledger。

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

**阶段0 地基 ✅ / 阶段1源码骨架已迁入，运行时闭环🟡**

- [x] `vector` — Vec2D/Vec3D/Vec3I/Vec3IRange + 序列化扩展（含bug修复）
- [x] `matrix` — Mat3x3D
- [x] `enums` — 状态机去反射化 + SM-2完整模型 + WeaponType修正为4种真实类型
      + CanisterType家族 + LauncherType/VLSType/RadarType修正
- [x] `cable` — 端口协议 + BFS遍历 + 物理电缆洪水填充 + GZIP分片序列化
- [x] `toolStruct` — 9个子包 + 已补齐`WeaponRadarEntityData`；4类因跨阶段依赖转欠账
      （math/diagnostics/container/tick/launchingitem/power/aiming/radar/capability）
- [x] `observer` / `exception`（commit 2e959ec）
- [x] `network` **A层基础设施**（commit 623046d）——B层按业务模块推进，
      radar域及当前tileSync消息已落地
- [x] `coreMod` + `hooks` — ASM字节码注入（commit d8f356b），
      同时回补 `sendToLoadingPlayers` 欠账
- [x] **测试基础设施正规化** — `src/test/kotlin` + JUnit 5 + `kotlin.test`，
      现有12个测试类、92个用例，JDK 8下`./gradlew test`全绿

**`toolStruct` 缺口处理结果**（2026-07-25）

曾发现 10 个类从未重写。核对依赖后：**能写的 4 项 285 行已补完**
（commit da7fc0a，12 项测试）；当时余下 5 项 1103 行转为跨阶段阻塞，
其中 `WeaponRadarEntityData` 已随 radarEntity 完成，当前还剩 4 项 1005 行。

- [x] `EntityBasicInfo` / `WeaponEntityData`+`WeaponEntity` / `Link11Mode` / `ASMRandom`

**阶段2（主要源码已迁入；2026-08-29审计后重新打开）**

- [~] `radarEntity` — 类型和主要算法已迁入；事件生命周期与业务测试待补
- [~] `radar` — 主引擎源码已迁入，但存在阻断级控制流残留，见P0.3
- [~] `radar` — 六型号真实MQO renderer已闭环；LSD注册与回放仍待后续
- [x] 回补 `MissileTarget.kt` 占位与当前radar网络消息类源码
- [~] `machineI.uyk43` — 核心骨架已迁入，CD/GunLI/导弹更新仍有stub，见P0.4
- [~] `machineI.uyk44` — 8种变体源码已迁入，注册/模式切换依赖P0.1/P0.4
- [ ] 阶段3-5 其余模块 — 见 `REBUILD_PLAN.md`

**跨阶段约定/欠账**（每条都绑定在某个未来模块上，别漏）

- [ ] network **剩余B层消息类**：每写一个业务模块，顺带把它名下的消息类
      写掉并在 `PacketHandlerASM.init()` 取消注释注册
- [x] `toolStruct/launchingitem/MissileTarget.kt` 占位已随 `radarEntity` 回补
- [ ] `cable/serializer/CableWireFormat.kt` 的 `ChunkedPacketSink` → 只差 B层
      消息类 `CableConnectionDataPacketMessage`（PacketId=96），发送基础设施已就绪
- [ ] `network/TileEntityMessage.kt` 的 `ActsWorldResolver` seam →
      `machineI.uyk43` 源码骨架已迁入；待 `acts` 落地且 UYK43
      稳定化后安装真实 resolver
- [ ] **`toolStruct` 的 4 个跨阶段阻塞类**：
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

> 项目依赖图见 `docs/00_project/01_module-map.md`；整体指挥链架构图见
> `AI_ONBOARDING.md` 第4.1节。
