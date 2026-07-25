# REBUILD_PLAN.md

> 重写工作的阶段/模块/优先级规划。与`docs/99_rebuild/need-to-be-done.md`
> （"mod内容缺什么"）配套使用——那份文档回答"原mod缺什么"，本文档回答
> "重写工作该按什么顺序推进"。

---

## 总体原则

1. **一个模块彻底写完（含编译验证+逻辑验证），才能进入下一个模块**——
   这是贯穿整个重写阶段的硬性规则，不因为"依赖的模块还没写"而跳过任何
   属于当前模块范围内的部分；真正被外部依赖阻塞的部分，用清晰标注的
   占位处理，并记入"欠账清单"
2. **每个模块写完后，先编译验证，再跑最小化逻辑验证脚本**（`fun main()`
    + `[PASS]/[FAIL]`断言的模式），不因为"能编译"就跳过逻辑正确性检查
3. **按依赖顺序推进**：数学/工具类地基 → 横切基础设施(cable/network) →
   核心枢纽(radarEntity/toolStruct剩余部分) → 具体业务模块(machineI/
   weapon/missile) → 表现层(gui/particle/modelLoader)

---

## 阶段划分

### 阶段0：地基（已完成）

| 模块 | 状态 | 备注 |
|---|---|---|
| `vector` | ✅ 完成，已编译+核实 | 含`rotateFromSouthAroundBlockCenter`补充 |
| `matrix` | ✅ 完成，已编译 | `Mat3x3D`全部运算 |
| `enums` | ✅ 完成，已编译 | 含`CanisterType`家族/`LauncherType`/`VLSType`
  等本轮修正 |

### 阶段1：横切基础设施（已收尾）

| 模块 | 状态 | 备注 |
|---|---|---|
| `cable`（端口协议核心） | ✅ 完成，17项逻辑验证通过 | Master/Slave/Connection/InfinitySlavePorts/PortsContainer+Walker |
| `cable`（物理电缆网络） | ✅ 完成 | CableNetwork+CableConnectionMaker洪水填充 |
| `cable.serializer`（压缩分片） | ✅ 完成，23项逻辑验证通过 | GZIP+分片核心逻辑；真实网络发送依赖`network`模块（欠账） |
| `toolStruct` | ✅ 完成（能写的部分），5类转跨阶段欠账 | 9个子包 + 2026-07-25 补齐的 `EntityBasicInfo`/`WeaponEntityData`+`WeaponEntity`/`Link11Mode`/`ASMRandom`（285行，commit da7fc0a，12项测试）。此前误标完成时漏了10个类，核对依赖后确认其中5类（1103行）真的被后续阶段阻塞（`weapon.vls`/`machineI.uyk43`/`missile`/`gui`/`radarEntity.server`），已转记为跨阶段欠账。详见`progress.md` |
| `network` | 🟡 A层基础设施完成，B层消息类待随业务模块补 | A层（2026-07-25，编译+6项烟雾测试通过）：`ByteBufOutputStream`/`NetworkSerialization`（序列化工具库，含resugar artifact修正）/`PacketHandlerASM`（channel+发送方法+`PacketId`保留全部66个discriminator分配表）/`TileEntityMessage`基类（ACTS寻址用`ActsWorldResolver`接口seam占位）。B层64个具体消息类按约定随各自业务模块重写时再写 |
| `coreMod` + `hooks` | ✅ 完成，22项逻辑验证通过，**已提交** | ASM字节码注入（8文件）+ 事件消费端`hooks`（7文件）。4个Visitor：实体受击钩子/TextureMap图标补注册/`PlayerManager`+`PlayerInstance`联手新增"查询区块观察玩家"公开API/替换`HooksKt._getLoadingPlayersAt`占位体。`build.gradle.kts`补`FMLCorePlugin`+`FMLCorePluginContainsFMLMod` manifest。同时回补`sendToLoadingPlayers`欠账（2026-07-25，Aegis-System-Mod commit d8f356b） |
| `observer` | ✅ 完成，8项逻辑验证通过，**已提交** | Observer/Observable接口 + Subject（属性委托+并发安全广播）+ subscribes{}（4文件+烟雾测试），编译+逻辑验证通过（2026-07-25，Aegis-System-Mod commit 2e959ec） |
| `exception` | ✅ 完成，已编译验证，**已提交** | `PowerCantChangeException`（1个类），编译验证通过（2026-07-25，同 commit 2e959ec） |

**阶段1收尾检查清单**（离开本阶段前必须全部打勾）：
- [x] `toolStruct`拆分后重新编译通过（2026-07-25 BUILD SUCCESSFUL）
- [x] **补完 `toolStruct` 缺口里没有依赖阻塞的部分**（2026-07-25，commit da7fc0a）：
  `EntityBasicInfo`/`WeaponEntityData`+`WeaponEntity`/`Link11Mode`/`ASMRandom`
  共285行，12项测试。余下5类1103行确认为跨阶段依赖阻塞，已转跨阶段欠账
- [x] 用"原始文件名清单 vs 重写工程实际类型名"做过文件级 diff 复核
  （方法已固化进 `AI_ONBOARDING.md` 6.2.1）
- [ ] `toolStruct`各子包的逻辑验证脚本（若有）重新跑通
- [~] `network`模块：**A层基础设施已完成**（2026-07-25，编译+烟雾测试通过）。
  **B层64个具体消息类未写**——决定按约定随各自业务模块（li/gunLi/missile/
  radar/tileSync/link11/other）重写时再补，不在阶段1一次性写完。因此本条
  在阶段1语境下视为"基础设施部分已完成"，B层消息类分散到阶段2-4各业务模块
- [x] `coreMod`完整编写（2026-07-25，commit d8f356b）。ASM注入用
  `org.ow2.asm:asm-debug-all:5.0.3`（Forge 1.7.10 自带，已在编译类路径上，
  API 常量 `ASM5`=327680 与原mod一致），沿用原mod的自定义`FMLPlugin`+
  `ClassVisitor`机制，未引入新框架
- [x] `observer`/`exception`补上（2026-07-25，已提交 commit 2e959ec）
- [x] 回头补上阶段0/1里所有标记"待`network`/`coreMod`补上"的占位代码：
  `CustomTileEntity.sendToLoadingPlayers`已接通
  （新增`PacketHandlerASM.sendPacketPlayersLoadingTheBlock`）。
  剩余两项见下方"阶段1遗留欠账"

**阶段1遗留欠账**（不阻塞进入阶段2，但必须记住）：
- [ ] `cable/serializer/CableWireFormat.kt`的`ChunkedPacketSink`仍未接真实网络层
  ——发送基础设施现已齐备，但还缺 B 层消息类
  `CableConnectionDataPacketMessage`（PacketId=96），随`cable`相关业务补
- [ ] `toolStruct/launchingitem/MissileTarget.kt`占位，待阶段2`radarEntity`
- [ ] `network/TileEntityMessage.kt`的`ActsWorldResolver` seam，待`acts`+
  `machineI.uyk43`写完后安装真实resolver

### 阶段2：雷达与核心枢纽

> **⚠️ 2026-07-25 规划变更：`radarEntity` 与 `radar` 合并为一个块一起写。**
>
> 动手写 `radarEntity` 时发现它与 `radar`、`machineI.uyk43` 之间是**真正的三方
> 循环依赖**，不是线性的：`ServerEntityRadarAccess` 持有 `TileUYK43_CD` 反向引用，
> `SingleServerRadarEntityData` 的构造要 `EntityRadar.getEntityNameForAssign`，
> 而 `EntityRadar` 反过来消费雷达航迹数据。
>
> 曾考虑用接口 seam 拆开（照 `ActsWorldResolver` 的成例），最终选择**合并**——
> 两者咬合太紧，窄接口会切在不自然的地方，且会多留两笔欠账。CD 仍排在其后。
>
> **合并块的范围**（约6800行反编译源码，是 `coreMod` 的近20倍）：
> - `radarEntity` 全部（28个真实文件4462行）
> - `radar` 的**逻辑部分**（3660 - 444 = 3216行）
>
> **`radar` 的渲染层 444 行剥离到阶段5**：6个雷达型号的 `*Model.kt`/`*Renderer.kt`
> 共12个文件，依赖 `modelLoader.DirectionModelParallelLoad` + `toolStruct.IParallelModelLoad`
> （都属阶段5）。这是个干净的天然切分，不是绕路。

| 模块 | 状态 | 备注 |
|---|---|---|
| `radarEntity` + `radar`（合并块） | 🟡 **进行中** | 见下方进度细目 |
| `machineI.uyk43` | ⬜ 未开始（精读已完成，45个文件全部精读） | CD核心枢纽
+8种职能变体，是全项目最复杂的单一模块 |

**合并块进度**（2026-07-25）：

| 部分 | 状态 |
|---|---|
| `radarEntity` 枚举 + 接口 | ✅ 已提交 da7fc0a（枚举实参已用 javap 从原 jar `<clinit>` 取回） |
| `radarEntity` `debugPoint` + `CommonEntityRadarAccess` | ✅ 已提交 7d6007e（10项测试） |
| `Logger`（共同前置） | ✅ 已提交 104fb24 |
| `ServerRadarEntityData`（对数时间轴历史缓冲） | 🟡 已写完但**未提交**——依赖尚未写的 `ServerEntityRadarAccess`，暂存于 scratchpad。5处 downTo 循环已 javap 核实 |
| `CommonVars` / `ASMConfigCore`（共同前置，291行） | ⬜ 未开始 |
| `ServerEntityRadarAccess`（事件总线324行） | ⬜ 未开始 |
| `SingleServerRadarEntityData`(395) / `ComplexServerRadarEntityData`(928，编队聚类图论) | ⬜ 未开始 |
| `radarEntity` client(680) / recording(912) | ⬜ 未开始 |
| `radar` 顶层：`EntityRadar`(829主引擎) / `TileSPY1D` / `TileSurfaceRadarBase` / `IRadarAntenna` | ⬜ 未开始 |
| `radar` `lsd`(1330，显控台) + 6型号的 Block/Tile | ⬜ 未开始 |

**阶段2收尾检查清单**：
- [ ] 回头补上`toolStruct/launchingitem/MissileTarget.kt`里
  `MissileTargetEntityServer`/`MissileTargetEntityClient`的真实实现
  （依赖本阶段的`ServerRadarEntityData`/`ClientRadarEntityData`）
- [ ] CD的拦截解算核心算法（`calcTimeToCollision`等）需要参照
  `docs/10_machine-i-uyk43/tile-uyk43-cd-00.md ~ -03.md`逐一还原，这是全项目最
  关键的核心算法，建议单独分配充分时间+额外的数值验证测试（比如
  构造已知输入输出的拦截场景，验证解算结果是否合理）

### 阶段3：其余machineI + machineO

| 模块 | 状态 | 备注 |
|---|---|---|
| `machineI.uyk44` | ⬜ 未开始（精读已完成） | 8个完整实现+6个用户确认未完成
  的"纯枚举占位"（含`TomahawkMissile`——若要开发战斧巡航导弹系统，这是起点） |
| `machineI_other`(uyq21/anuyh3/cicClearBoard/electric) | ⬜ 未开始（精读已完成） |
  两段式坐席交互设计需要保留 |
| `machineO`(14个子包) | ⬜ 未开始（精读已完成，含完成度全景图） | 9个空壳+5个完整，
  建议先写5个完整的，9个空壳按P3优先级后续补 |

### 阶段4：武器与导弹

| 模块 | 状态 | 备注 |
|---|---|---|
| `weapon`(35个类) | ⬜ 未开始（精读已完成） | 5种武器架构分类需要保留（见
  `AI_ONBOARDING.md`1.6节）；`TileVLS`(1134行)是最大最复杂的单文件 |
| `missile`(entity+核心+item) | ⬜ 未开始（精读已完成） | `motion()`跨音速
空气动力学仿真是重写时技术难度最高的部分；`MissileQueItem`的80tick
机制需要精确复现 |

**阶段4关键待办**：
- [ ] SM-3/ESSM/SM2Block4/SRBOC/VLA的`EntityXXX`类需要**全新设计**（原mod
  没有，不是"重写"是"新建"），参照`EntitySM2`/`EntityTcTM`的`motion()`
  参数模式（m质量/Th推力/CD0阻力系数三元组）
- [ ] `TileVLS.init()`的`cellMissileStatus`覆盖问题，写到这里时应同步验证
- [ ] `TileMk158VLS`的64格之谜，若走到这里仍未解决，至少要在重写代码里
  明确决定"64格"还是"32格"是正确的目标行为（建议按用户实测的64格为准，
  除非有新证据）

### 阶段5：表现层

| 模块 | 状态 | 备注 |
|---|---|---|
| `particle`(12个类) | ⬜ 未开始（精读已完成） | 三层性能过滤(ACTS跳过/图形
  设置/视距剔除)需要保留 |
| `modelLoader`(11个类) | ⬜ 未开始（精读已完成） | Display List缓存机制
需要保留（已确认渲染层性能足够，不需要额外优化）；mqo解析层的预烘焙
优化是可选的性能改进项 |
| `block`(13个类) | ⬜ 未开始（精读已完成） | 洪水填充网络+HitBox透明代理
两大机制 |
| `gui.newGui` | ⬜ 未开始（精读已完成，19个类） | 全项目UI框架地基，
9-Slice+模板缓冲区裁剪技术需要移植 |
| `gui.toastAlert` | ⬜ 未开始（精读已完成，21个类） | 复用newGui的9-切片 |
| `gui.radarGui` | ⬜ 未开始（精读已完成，6个类） | PPI雷达显示，NATO配色 |
| `gui`本体 | ⬜ 未开始（精读已完成，89个真实顶层类） | `UYK43GUI`/`UYK44GUI`/
`UYQ21*`系列实际操作界面 |
| `hooks`/`debug`/`recipe` | ⬜ 未开始（精读已完成，体量都很小） | 可以
穿插在其他阶段空隙时间完成 |
| `radar` 渲染层（12文件444行） | ⬜ 未开始 | 阶段2 合并块剥离出来的：6个雷达型号的
`*Model.kt`/`*Renderer.kt`，依赖 `modelLoader.DirectionModelParallelLoad` +
`toolStruct.IParallelModelLoad` |

---

## 关于"依赖倒置"的处理策略（重要）

由于原mod是一个高度耦合的单体项目，严格按"一个模块写完才下一个"会遇到
大量循环依赖（比如`toolStruct`的发射管理结构依赖`radarEntity`，
`radarEntity`可能也需要引用`toolStruct`的某些工具类）。**处理原则**：

1. 数学/工具类（`vector`/`matrix`/`enums`/`toolStruct.math`等）永远排最前，
   它们不应该反向依赖任何业务模块
2. 遇到业务模块之间的循环依赖，**先写不依赖对方具体类型的部分**（用泛型/
   接口占位），把"具体类型注入"这一步作为跨模块的"欠账"记录，等两边都写
   完后再回来打通
3. **不要为了解决循环依赖而破坏"一个模块写完再下一个"的规则**——正确
   做法是重新审视模块划分本身（比如`toolStruct`发射管理三层结构，是否
   应该等`radarEntity`写完后再动手，而不是现在先搭骨架留占位）。**这一点
   与当前实际做法（先搭骨架+占位）存在张力，新接手的开发者需要自行判断
   是否要调整策略**（比如：以后所有跨模块依赖，一律先完整写完两边都不
   缺的模块，再动手写涉及循环依赖的部分，而不是用占位强行推进）

---

## 验证基础设施现状

**✅ 已配置正式测试框架**（2026-07-25，进入阶段2之前完成）：

- `src/test/kotlin` 源码集 + JUnit 5（`junit-jupiter:5.9.3`）+ `kotlin.test`，
  `tasks.test { useJUnitPlatform() }`。**一条命令跑全部**：`./gradlew test`
- 原先 5 个 `fun main()` + 手写`[PASS]/[FAIL]`的烟雾测试**已全部迁移**，
  断言逐条保留并拆成独立 `@Test`（失败时能精确定位到具体断言，
  而不是只知道"某一项挂了"）：

  | 测试类 | 用例数 |
  |---|---|
  | `CableTest` | 6 |
  | `CableWireFormatTest` | 8 |
  | `CoreModTest` | 13 |
  | `NetworkSerializationTest` | 6 |
  | `ObserverTest` | 7 |
  | `ToolStructTypesTest` | 12 |
  | **合计** | **52，全绿** |

- **迁移顺带修掉的实际问题**：这些测试原本在 `src/main` 里，
  会被编译进发布 jar 一起分发给玩家。移到 `src/test` 后自然排除
- 测试用中文反引号方法名（`` fun `退订后不再投递`() ``），报告可读性好
- **约定**：新模块写完后在 `src/test/kotlin/mil/usn/asm/<模块>/` 建对应测试类，
  不要再往 `src/main` 里塞 `fun main()` 式的验证脚本
- `CoreModTest` 的特殊之处值得保留参考：它合成 `net.minecraft.*` 桩类并把
  转换结果真正 `Class.forName` 加载，**借 JVM 字节码校验器**验证手写的
  frame/maxs——纯结构断言查不出这类错误（当初正是它抓出了原 mod 的
  `visitMaxs` 隐患）

---

## 文档索引（重写阶段专用）

```
REBUILD_PLAN.md              本文档
AI_ONBOARDING.md             新AI/新开发者入职文档
progress.md                  精读 + 重写进度的唯一权威打勾清单
TODO.md                      全部具体行动项（P0-P7 分级）
docs/00_progress.md          逆向工程全局导航（正文标题仍写作"00_总览"）
docs/99_rebuild/
  need-to-be-done.md         标题"完成度总清单"：mod内容缺什么 + 重写欠账清单
  99_all-needed.md           标题"装备参照表"：真实装备参数考据数据
```

**文件名与标题不一致**：上面 `docs/` 下三份文档的正文标题与文件名对不上
（`cc01868` 改 kebab-case 时未同步标题）。按旧标题 grep 不到时查本表，
不要断定文档缺失。此外，早期文档里提到的 `docs/99_rebuild/系统结构图.txt`
（"纯文本符号版整体架构图"）**从未真正创建过**——git 全历史无任何提交添加
过该文件，引用已删除。