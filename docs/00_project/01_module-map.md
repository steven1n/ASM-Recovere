# 01_module-map — Aegis System Mod 真实模块地图

> 数据来源：`scan_project.py` 对 `decompile/com/gitlab/minecraft_defense_force/asm` 的
> 全量扫描结果（849 个源文件，91 个包）。本文档不是猜测，是对
> `package_summary.txt` 的结构化归类。所有数字截至本次扫描。
>
> modid: `AegisSystemMod`　包名前缀: `com.gitlab.minecraft_defense_force.asm`
>
> **【已修正】** 实际 Kotlin 版本是 **1.7.10**（不是最初以为的1.1.x，勿与Minecraft的1.7.10混淆），
> 依据：gradle缓存里的 `kotlin-stdlib-1.7.10.jar`。这意味着反编译支持更成熟。
> mod 完整版本号：**1.5.7a**（依据原始jar文件名 `ASM-[1.7.10]-1.5.7a-single-obfuscated.jar`）。

---

## 0. 总体统计

| 指标 | 数值 |
|---|---|
| 总包数 | 91 |
| 总源文件数 | 849（846 `.kt` + 3 `.java`） |
| 正常类（估计） | 613 |
| 编译器合成类（估计，WhenMappings/lambda/Companion/file facade） | 236 |
| 源码总大小 | 5204.2 KB |
| 对应字节码 class 数（此前口径） | ~4000（含 lambda/内部类展开，与 849 源文件数不矛盾） |

**推论**：以后统计"类的数量"一律以849个源文件为准；4000只是字节码层面的展开数，不再作为进度衡量单位。

---

## 1. 模块分层总览

按依赖层级（工具层 → 平台层 → 横切层 → 领域层 → 内容层）重新分组，
而不是沿用扁平的包名列表。这个分层将直接决定 `docs/` 下的目录编号顺序
和第3阶段（分层深入）的阅读顺序。

```
第一层  基础工具层        vector, matrix, toolStruct(部分), exception
第二层  平台/引导层        coreMod, hooks, modelLoader, debug
第三层  横切通信层        network(全部子包), observer, cable, block.cable
第四层  领域基础层         acts, datalink, radarEntity, radar, machineI, machineO
第五层  游戏内容层         weapon(全部子包), missile(全部子包), block(其余), recipe
第六层  表现层            gui(全部子包), particle, roateModelBase
```

> 注意：这是初步拓扑推断，尚未经过依赖图验证（阶段1的ASM扫描会给出真实的
> import关系，可能会修正这个分层，尤其是 `toolStruct` 里混杂了通用工具和
> 领域相关代码，需要拆开看）。

---

## 2. 分组详情（含真实文件数与体量）

### 2.1 基础工具层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `vector` | 8 | 51.2KB | Vec2D/Vec3D/Vec3I/Vec3IRange + Cast/Range/Util 扩展函数 |
| `matrix` | **1** | 34.2KB | ⚠️ 全部矩阵运算压缩在单一文件里，不是独立模块，更像一个大工具类 |
| `toolStruct` | 61 | 385.1KB | 体量大但性质混杂，需要人工抽查区分"通用数据结构"与"领域专用工具"（如 `MissileLaunchingItem` 系列明显是领域逻辑，混在这个包里） |
| `exception` | 1 | 0.1KB | `PowerCantChangeException`，极小 |

**待办**：`toolStruct` 61个文件必须做一次分类抽查，很可能要拆分文档归属（部分应归入weapon/missile的"支撑类"而非"基础工具"）。

### 2.2 平台/引导层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `coreMod` | 8 | 52.3KB | ASM字节码注入：`ASMClassTransformer`, `ASMFMLLoadingPlugin`, 4个 `*Visitor` |
| `hooks` | 7 | 8.7KB | 与 coreMod 配套的钩子函数（`.kotlin_module` 显示含 `EntityAttackEventKt`, `HooksKt`, `PlayerLoadChunkEventKt`, `TextureMapKt`） |
| `modelLoader` | 11 | 131.5KB | 自定义模型加载器（对应45个.mqo + 3个.obj资源） |
| `debug` | 4 | 91.0KB | 调试命令与调试物品，体量不小（`ItemDebugConnections`/`ItemDebugGetInfo` 均超30KB） |

**优先级最高**：`coreMod` 直接patch了原版类的字节码，必须在阶段2锚点精读中第一批处理，且要对照 `META-INF/AegisSystemMod_at.cfg` 交叉验证改了哪些成员的访问权限。

### 2.3 横切通信层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `network` | 4 | 41.5KB | 核心/基类 |
| `network.tileSync` | 21 | 145.7KB | 方块状态同步，子包中最大，0个合成类（说明是规整的数据类） |
| `network.other` | 16 | 80.2KB | 未分类的杂项包 |
| `network.li` | 10 | 79.3KB | 疑似 Link Interface 或 Link11 相关（待确认） |
| `network.gunLi` | 9 | 77.2KB | 火炮相关的Link Interface |
| `network.radar` | 5 | 68.8KB | 雷达数据同步 |
| `network.missile` | 6 | 75.5KB | 导弹数据同步 |
| `network.link11` | 4 | 20.2KB | Link11协议实现本体 |
| `observer` | 4 | 6.9KB | 观察者模式基础设施 |
| `cable` | 24 | 78.1KB | 电缆连接逻辑 |
| `cable.serializer` | 5 | 56.9KB | 连接状态的客户端/服务端同步（`ConnectionHandlerClient/Server/Common`） |
| `block.cable` | 7 | 91.6KB | 电缆对应的方块/贴图/TileEntity |

**待办**：`network.li` 和 `network.gunLi` 的确切含义需要通过阶段2精读确认（`li` 大概率是 Link Interface 缩写，但需验证是否与 `datalink` 包的 `Link11` 是同一概念的两层实现）。

### 2.4 领域基础层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `acts` | 10 | 118.8KB | 世界/区块级战斗系统管理（`ActsWorld`35KB, `ActsManager`47KB） |
| `datalink` | 5 | 19.2KB | Link11数据链（`Link11`, `Link11Channel`, `ILink11Member`） |
| `radarEntity` | 8 | 16.0KB | 核心/基类 |
| `radarEntity.client` | 7 | 57.9KB | 客户端雷达实体数据 |
| `radarEntity.server` | 10 | 190.1KB | ⚠️ 服务端雷达实体数据，体量最大（`ComplexServerRadarEntityData.kt` 单文件88.5KB） |
| `radarEntity.recording` | 7 | 73.5KB | 雷达录制/回放系统 |
| `radarEntity.debugPoint` | 4 | 15.0KB | 调试用的空间点标记 |
| `radar` | 11 | 110.2KB | 核心/基类 |
| `radar.lsd` | 13 | 167.9KB | 具体雷达型号（LSD，待确认全称） |
| `radar.spy1d_V5` / `radar.spy1d_V6` | 5+5 | 21.8+21.4KB | SPY-1D 两个版本 |
| `radar.sps49` / `radar.ops28` / `radar.ops24b` / `radar.ops20` | 4×4 | 各12~14KB | 各型对空/对海搜索雷达 |
| `machineI.uyk43` | 45 | 189.7KB | AN/UYK-43 舰载计算机，machineI中最大 |
| `machineI.uyk44` | 27 | 50.9KB | AN/UYK-44 舰载计算机 |
| `machineI.uyq21` | 8 | 47.6KB | AN/UYQ-21 显控台 |
| `machineI.anuyh3` / `cicClearBoard` / `electric` | 各4 | 各9~26KB | CIC相关辅助设备 |
| `machineO.*`（14个子包） | 各1~5 | 各0.9~32KB | 每个真实存在的电子设备一个独立包（SPG-62/USC-42/NORA-1/NORQ-1/ORQ-1/STR天线/TACAN/FCS-2系列/NOLQ-2/SPQ-9/BMD天线系列） |

**关键发现**：`machineI` 和 `machineO` 明显是按"输入设备"（计算机、操作台，负责决策/显示）与"输出设备"（天线、照射器、数据链终端，负责物理动作）分类的两大类，这是你原项目里一个重要但目前只有骨架、未验证细节的架构决策，第3阶段进入这两个模块时要重点验证这个假设。

### 2.5 游戏内容层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `weapon` | 9 | 73.1KB | 核心/基类 |
| `weapon.base` | 4 | 20.5KB | 武器实体/渲染器基类 |
| `weapon.vls` + `.mk158` + `.mk159` + `.mk41` | 9+4+4+1 | 共167.6KB | MK41系列垂发系统 |
| `weapon.ciwsBlock1B` + `.bulletCIWS` | 5+4 | 71.5KB | CIWS Block 1B近防炮 |
| `weapon.mk137CHLauncher` | 4 | 27.5KB | MK137干扰弹发射器 |
| `weapon.mk141HMLauncher` | 5 | 22.4KB | MK141诱饵发射器 |
| `weapon.mk455inchGun` 及其4个子包 | 2+17(含子包) | 共96.3KB | OTO 5寸炮（含mod2/mod4两种改型） |
| `weapon.otoM127mm` + `.bullet127` + `.cartridge127` | 4+4+3 | 83.8KB | OTO 127mm炮 |
| `missile` | 6 | 20.1KB | 核心/基类 |
| `missile.entity` | 10 | **580.4KB** | ⚠️ 全项目单模块平均文件体积最大！导弹制导/弹道逻辑高度集中于此 |
| `missile.item` | 15 | 3.9KB | 全是空壳/委托类，平均每文件仅0.26KB |
| `missile.client.renderer` | 3 | 14.6KB | 导弹渲染 |
| `block` + `.hitBox` + `.seat` | 1+9+1 | 92.5KB | 通用方块基础设施（碰撞箱、可坐实体） |
| `recipe` | 1 | 2.1KB | 合成配方，极简 |
| `enums` | 33 | 57.0KB | 大量枚举，横跨多个领域使用 |

**优先级最高**：`missile.entity` 必须是阶段2/3最先精读的目标之一，10个文件580KB意味着核心制导算法几乎肯定压缩在这几个巨型文件里。

### 2.6 表现层

| 包 | 文件数 | 大小 | 备注 |
|---|---|---|---|
| `gui` | 128 | 379.7KB | 主体GUI，94个合成类（大量lambda回调，典型事件驱动UI写法） |
| `gui.newGui` + `.buttons` | 21+9 | 176.7KB | ⚠️ 重构痕迹，新旧GUI体系并存，需人工确认新旧关系 |
| `gui.toastAlert` | 21 | 23.6KB | 提示消息系统，0个合成类（规整） |
| `gui.radarGui` | 12 | 100.7KB | 雷达显示界面 |
| `particle` | 13 | 49.6KB | 粒子效果 |
| `roateModelBase` | 3 | 19.7KB | 旋转模型基类（拼写疑似笔误，应为rotateModelBase，反映原作者命名习惯） |

**待办**：确认 `gui.newGui` 是否已完全取代 `gui` 主体，还是两者并存服务不同场景——这直接影响文档要不要把旧gui标记为"废弃/待清理"。

---

## 3.【已用真实字节码依赖图验证】关键异常与结论更新

> 本节数据来源：`scan_bytecode.py` 对 `unpacked/`（1356个真实.class）的解析结果，
> 聚合出318条跨包依赖边后的分析。这是**真实数据**，取代第1节基于命名的初步猜测。

### 3.1 全局依赖广度排名（入度 = 被多少不同包依赖，越高越接近"基础设施"）

| 包 | 被依赖包数 | 自身依赖包数 | 结论 |
|---|---|---|---|
| `vector` | 44 | 0 | 真·基础层，零依赖，被几乎全项目使用 |
| `cable` | 41 | 2 | 事实上的第二基础设施，横切全项目 |
| `enums` | 28 | 4 | 广泛使用的横切枚举层 |
| `machineI.uyk43` | 27 | 18 | 全项目实际的核心枢纽（见3.2） |
| `toolStruct` | 24 | 20 | 双向依赖数极高，证实是大杂烩 |
| `radarEntity.server` | 17 | 6 | 雷达追踪核心，被广泛依赖 |
| `weapon` | 12 | 8 | |
| `weapon.vls` | 10 | 8 | |
| `radarEntity` | 9 | 2 | |
| `missile.entity` | 7 | 7 | |

**拓扑排序修正**：真实的基础层不是"vector→matrix→coreMod→...→领域层"这种线性结构，
而是 `vector`/`cable`/`enums` 三者构成事实上的地基层，`machineI.uyk43` 是几乎所有
领域模块共同依赖（且被依赖）的中心节点。这不是一个可以严格拓扑排序的DAG，
而是以 uyk43 为核心的星状结构叠加大量循环依赖（见3.3）。

### 3.2 假设6【推翻】：machineI vs machineO 不是"输入/输出"对称分类

原假设："machineI=计算机/操作台(决策)"、"machineO=天线/照射器(执行)"，二者是同级对称的两大类。

真实依赖数据不支持这个假设：
- `machineI.uyk43` 依赖强度极高，直接依赖 `cable`(46)、`toolStruct`(35)、`weapon`(13)、
  `radarEntity.server`(11)，且与 `missile.entity`、`weapon`、`weapon.vls`、
  `radarEntity.server`、`acts`、`datalink` 均构成双向依赖
- `machineO.*` 系列包（14个）几乎不出现在任何强依赖边里，说明它们是末梢节点，
  只被动接受调用，不主动依赖别的领域模块

**修正后的结论**：`machineI.uyk43`（AN/UYK-43计算机）不是与 `machineO` 平级的"输入设备"，
而是全系统的中央计算/调度枢纽——武器开火决策、雷达数据处理、导弹制导都要经过它。
`machineO` 系列更准确的定位是"末梢传感器/执行器外壳"，通过 `cable`/`network` 与 uyk43通信，
自身不包含复杂逻辑。这个发现直接影响文档分层：`machineI.uyk43` 应该单独提级，
放进"领域核心层"而不是与其他 machineI/machineO 设备并列在"领域基础层"。

### 3.3 循环依赖清单（30组双向依赖，需要逐一定性）

真实数据显示存在大量双向依赖，这不是脚本问题，而是这类"平台/mod"型项目的常见模式——
业务类与其管理器/容器互相持有引用非常普遍。仍需人工判断每一组是"合理的双向协作"
还是"设计上的耦合过重"：

高置信度"正常"的双向依赖（容器与元素、管理器与被管理者的典型模式）：
- `block.cable <-> cable`（方块与其内部逻辑互相持有，正常）
- `radarEntity <-> radarEntity.server`、`radarEntity.client <-> radarEntity.recording`（同一领域内数据/管理关系，正常）
- `enums <-> toolStruct`、`enums <-> machineI.uyk43`、`enums <-> weapon`（枚举被多方引用同时引用回工具类型，常见于Kotlin的sealed/enum关联函数）

需要在阶段2/3精读时重点判断是否为"设计耦合过重"：
- `machineI.uyk43` 几乎与所有领域模块（`missile.entity`/`missile`/`weapon`/`weapon.vls`/
  `radarEntity.server`/`acts`/`datalink`/`machineO.spg62`）互相依赖——如果是通过接口
  解耦、运行时才注入，是合理设计；如果是直接具体类互相import，说明这是一个高度耦合的
  "上帝类"集群，重建时要考虑引入接口层解耦
- `toolStruct` 与 `weapon`/`weapon.vls`/`weapon.mk141HMLauncher`/`weapon.ciwsBlock1B`/
  `missile.entity`/`radar`/`radarEntity.server`/`gui` 都构成双向依赖——进一步坐实
  `toolStruct` 深度混入了业务逻辑，是全项目耦合度最高的包之一

### 3.4 假设3【方向修正】：gui → gui.newGui 是最强依赖边（强度59，全项目最高）

原假设："newGui 是否已取代旧 gui，技术债"。

真实依赖方向：`gui` 包主动依赖 `gui.newGui`（强度59）和 `gui.newGui.buttons`（强度31），
方向是旧包→新包，不是新包委托旧包。说明更可能的情况是：`gui` 包里的某些"入口/外壳"类
在调用 `newGui` 包提供的新组件——即 `newGui` 是被 `gui` 使用的新一代UI组件库，
而非与 `gui` 平行的替代品。需要在阶段2精读 `gui` 顶层类时确认具体语义（完全委托，
还是只用了其中几个新组件）。

### 3.5 假设4【印证】：toolStruct 是全项目耦合度最高、性质最混杂的包

依赖数据显示 `toolStruct` 被24个包依赖、自身依赖20个包，双向依赖多达8组，
横跨 vector（基础工具用法）到 weapon/missile/radar（具体领域逻辑）。结论明确：
这个包在文档里必须拆分处理，不能作为单一"基础工具"章节，建议拆成
"toolStruct-通用部分"（写入基础工具层文档）和"toolStruct-领域支撑部分"
（按内容分别归入weapon/missile/radar对应章节，并注明"物理上仍在toolStruct包里"）。

### 3.6 假设1【印证】：matrix 确实只是 vector 之上的薄封装

`matrix -> vector`（强度9）是 matrix 包唯一的对外依赖边，没有任何包反向依赖 matrix
本身。证实 matrix 不构成独立模块，应合并入"基础工具层"文档的同一章节，不单独立目录编号。

### 3.7 意外发现：coreMod 确认使用真实 ASM 字节码操作库

继承关系数据显示部分 coreMod 类继承自 `org.objectweb.asm.ClassVisitor` /
`org.objectweb.asm.MethodVisitor`——证实 coreMod 是用标准 ASM 库编写的真正的字节码
转换器，不是简单的反射/mixin技巧。这也解释了"ASM-Recovere"这个工程名的双关：
既指Aegis System Mod，也指所用的ASM字节码操作库。coreMod 模块的优先级维持最高，
精读时需要对照 `AegisSystemMod_at.cfg` 逐条核对改了哪些原版类成员的访问权限。

### 3.8【已定位】意外发现：项目用 Kotlin 协程实现"跨tick等待"逻辑

继承关系里出现 `kotlin.coroutines.jvm.internal.RestrictedSuspendLambda` 和
`ContinuationImpl`，已定位到具体12个类：

```
toolStruct.TickRunnerImpl$waitTicks$1        <- "等待N个tick"，协程用途的直接证据
toolStruct.TickRunnerKt$yieldTicks$1         <- "让出N个tick"
toolStruct.MissileLaunchingItem$serverTick$runner$1   <- 导弹发射流程的服务端tick状态机
toolStruct.KotlinUtil$getNearCable$1
toolStruct.KotlinUtil$getConnectableSignal$1
cable.PortsContainer$Walker$walk$1           <- 电缆网络遍历（BFS/DFS）
block.cable.TileCable$CableNetwork$getElement$1
vector.Vec3IRange$iterator$1
network.other.DebugGetInfoMessage$Handler$allDeclaredFields$1
network.other.DebugShowConnectionsMessage$Handler$allDeclaredFields$1
debug.ItemDebugGetInfo$allDeclaredFields$1
debug.ItemDebugConnections$allDeclaredFields$1
```

**结论**：`TickRunnerImpl`/`TickRunnerKt`（名字直接对应"等待/让出tick"）和
`MissileLaunchingItem$serverTick` 证实原作者用 **Kotlin协程实现"跨多个游戏tick的
异步等待逻辑"**——例如导弹从"点火"到"离架"之间需要经过若干tick的延迟，用协程挂起
（`waitTicks(n)`）来表达，比手写显式状态机更简洁。这是1.7.10时代Forge mod里
比较超前的写法（协程在Kotlin 1.1.x是实验性feature，需要显式开启）。

**对阅读反编译代码的影响**：`TickRunnerImpl`、`MissileLaunchingItem.serverTick`、
`PortsContainer.Walker.walk`、`TileCable.CableNetwork.getElement` 这几个类的反编译
源码，协程状态机会被编译器展开成复杂的 `when` 分支和 `Continuation` 参数传递，
反编译器的还原大概率会失真，**精读这几个类时应该先看字节码里的方法签名/控制流，
再对照反编译源码，不要完全相信反编译器对这几个方法的还原**。
`allDeclaredFields$1` 系列（debug相关）看起来是反射遍历用的辅助函数，协程语义
不重要，优先级较低。

---

## 4. 下一步

- [x] 阶段1：ASM字节码扫描器跑出真实的包依赖矩阵，验证第1节的"分层假设" —— 已完成，见第3节
- [ ] 基于验证后的分层，重新编号 `docs/01_xxx ~ 16_xxx` 目录：建议以
  `vector/cable/enums` 为第一层，`machineI.uyk43` 单独提级为"核心枢纽"专题，
  `toolStruct` 拆分处理，其余按第2节的分组保留
- [ ] 阶段2锚点精读时，重点验证3.3节列出的"需要判断耦合合理性"的双向依赖
- [ ] 定位协程（3.8）具体使用位置
- [ ] 精读 `gui` 顶层类，确认3.4节 gui→newGui 调用语义
- [ ] 对照 `AegisSystemMod_at.cfg` 精读 `coreMod` 的4个 Visitor 类