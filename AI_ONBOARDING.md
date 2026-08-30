# AI_ONBOARDING.md

> 本文档是给**任何接手本项目的新AI/新开发者**看的入职文档。
> 项目：AegisSystemMod（Minecraft Forge 1.7.10 Kotlin mod）逆向工程 + 从零重写。
> 阅读顺序建议：本文档 → `docs/00_project/07_code-quality-audit.md`
> → `TODO.md` P0 → `docs/00_progress.md` →
> `docs/99_rebuild/need-to-be-done.md` → `REBUILD_PLAN.md` → 具体要动手的模块文档。

---

## 0. 项目一句话总结

这是一个还原真实USN(美国海军)/JMSDF(日本海上自卫队)宙斯盾战斗系统的
Minecraft mod。原mod（`AegisSystemMod` v1.5.7a，作者疑似日本开发者）已被
完整逆向工程（反混淆+精读），现在正在从零重写为一个新项目
（包名`mil.usn.asm`，仓库路径本地为`~/IdeaProjects/Aegis-System-Mod`）。

**两个工程的分工（新接手第一件要搞清楚的事）**：
- **`ASM-Recovere`**（本目录）= 逆向资料库 + 进度中枢。存放 `decompile_clean/asm/`
  反编译源码、`docs/` 精读成果、`progress.md`/`REBUILD_PLAN.md`/`TODO.md`/
  本文档等全部规划文档。**无 gradle 工程，不编译。**
- **`Aegis-System-Mod`**（`~/IdeaProjects/Aegis-System-Mod`）= 真正的重写
  gradle 工程。重写后的 Kotlin 代码（`src/main/kotlin/mil/usn/asm/`）全部在这里，
  编译用 `./gradlew compileKotlin`。
- **约定**：精读/规划/进度记录写在本目录；重写代码写进 `Aegis-System-Mod`。
  提交时两个工程各自 commit。

**当前所处阶段**（截至 2026-08-30）：逆向精读已实质性完成，重写工程的
**P0最小可运行闭环已经关闭**（commit `10a1d69`）：
- 阶段0 地基：✅ `vector`/`matrix`/`enums`
- **阶段1 横切基础设施：主要纯逻辑骨架已迁入**——`cable`/`toolStruct`（9子包）/`observer`/
  `exception`（commit 2e959ec）；`network` **A层基础设施**（`ByteBufOutputStream`/
  `NetworkSerialization`/`PacketHandlerASM`+`PacketId`表/`TileEntityMessage`
  基类，commit 623046d）；`coreMod`+`hooks`（ASM字节码注入8文件+事件消费端
  7文件，commit d8f356b）。
- **测试基础设施已正规化**：`src/test/kotlin` + JUnit 5 + `kotlin.test`，
  **`./gradlew test` 跑全部160个用例，全绿**（2026-08-30 JDK 8验证；新增
  Tick双端队列/三阶段屏障、物理CableNetwork邻接解析、96/99线格式与D1恢复
  以及radar航迹/编队/火控测试）。Mod入口、配置、
  网络、事件、GUI路由、客户端renderer与8个Block注册已接通；Forge客户端已进入
  集成世界，完成UYK43/OPS20取得、放置、正常退出与重载持久化检查。
  Cable三种metadata已在集成世界完成放置、退出重载与持久化验证，Packet 96/99
  和客户端D1全量恢复已接通；`EntityRadar`热路径、Single/Complex编队与火控
  解算已按字节码恢复。UYK43模式已能替换为9种真实Tile子类，CD坐标绑定、
  WCS→CD和表面雷达→UYK44→CD连接链、本机RadarSystemInfo、SPY-1D探测、自动
  WCS分配、Packet 18/19 LI同步、飞行中制导及失效导弹UUID清理均已恢复；
  GunLI在weapon运行时落地前显式禁用，不再静默吞命令。
- `network` B层消息类按业务模块逐步补：`radarEntity`/`radar`及当前
  `tileSync` 所需消息已落地，其余 li/gunLi/missile/link11/other 消息随对应
  模块实现并在 `PacketHandlerASM.init()` 注册。
- **P0.5网络门槛已完成**：当前16个handler均显式校验方向并切回主线程；9个
  C2S注册有统一安全策略，覆盖8格距离、区块、编辑权限、绑定GUI能力、payload/
  gzip/集合边界和Packet 99限流。客户端Cable/雷达缓存、服务端Link11全局状态在
  世界/服务器边界清理。
- **真实运行验收**：Forge客户端连续两次进入同一集成世界，4个Mod、CoreMod、
  双端握手、Packet 96/99、保存与重载均正常；物理雷达可右键开关，UYK43/UYK44
  有最小模式GUI。
- **当前主线由用户调整为表现层**：commit `f3687af`完成通用MQO解析/Forge注册、
  Display List缓存和资源重载清理，并恢复UYK43、UYK44及六种雷达的模型、方向、
  旋转部件与贴图；commit `aeb28bc`又补齐OPS-28/SPS-49的partial-tick旋转插值，
  物品视图维持原始贴图图标。45个MQO及18张模型贴图有自动资产校验和游戏内视觉
  验收。下一步先补控制台通电/屏幕发光状态与视觉回归场景，随后随设备模块扩展OBJ/
  武器/导弹renderer，再回到P1功能缺陷。

详细审计见`docs/00_project/07_code-quality-audit.md`，可执行清单见`TODO.md`。

---

## 1. 已确认（Confirmed）的结论

### 1.1 技术栈与环境
- Minecraft 1.7.10 + Forge，Kotlin **1.7.10**（语言版本，非最初误判的1.1.x）
- 构建工具：Gradle 7.6.6 + Kotlin DSL(`build.gradle.kts`)
- **Forge插件**：官方1.7.10版ForgeGradle已失效，必须用
  `com.anatawa12.forge:ForgeGradle:1.2-1.0.+`这个fork
- **关键坑（已解决）**：这个老式ForgeGradle插件必须用`buildscript{}`+
  `apply(plugin="forge")`的**传统方式**应用，不能用现代`plugins{ id("forge") }`
  DSL语法；而且它添加的`minecraft{}`扩展、`reobf`/`sourceMainJava`等任务，
  在Kotlin DSL脚本编译期没有类型安全访问器，必须用
  `project.extensions.getByName("minecraft") as groovy.lang.GroovyObject`
  动态访问，`tasks.named("reobf")`按名字查找，不能用`project.minecraft.xxx`
  这种静态语法（会导致`Unresolved reference`编译错误）。当前
  `build.gradle.kts`已经改对，验证过`BUILD SUCCESSFUL`。
- JDK：**构建必须使用 JDK 8**。仓库不再把本机绝对路径写进
  `gradle.properties`；终端需设置 `JAVA_HOME`，IDE的Project SDK/Gradle JVM
  也需指向 Zulu 8。JDK 25 会让 Kotlin 1.7.0 编译器在强制重编译时因无法解析
  `25.0.x` 版本号而失败。

### 1.2 反混淆与逆向工程方法论
- 全项目17000+处`invokedynamic`调用点混淆已100%还原（`deobf_callsite.py`）
- Vineflower反编译器对`for`循环边界的"解糖"(resugar)存在**系统性缺陷**，
  会把正常递增循环错误渲染成看似"反向死区间"的语法（如`times..0`）。
  **已用javap字节码验证过4次这种"循环控制流异常"，3次是假警报（反编译
  artifact），1次是真实bug**（见下方bug清单）——**结论：凡是涉及循环
  resugar的"诡异控制流"，必须用javap验证才能下结论；但简单的if-else/
  instanceof条件跳转链，反编译是可靠的**（见下方`stopActs`案例）
- 13个类曾因Vineflower Kotlin插件崩溃导致反编译完全失败，已用
  `cfr_rescue.py`批量补救；后来发现`TileVLS.kt`（weapon模块）也有同样
  问题但当时漏扫，已单独用CFR补救（262处CallSite全部还原，0残留）

### 1.3 关于原作者与项目定位
- **确认原作者大概率是日本开发者**（或至少面向日语用户开发）：
  `/ASMDebug`指令的帮助文本直接是日文（"フラグのenable/disableを表示"），
  加上`UnicodeFontRenderer`（支持非拉丁字符渲染）、mod整体对JMSDF装备
  （OPS雷达系列等）的详尽建模，三条证据线汇聚到同一结论
- **mod本身完成度评价**：核心架构（拦截算法、雷达追踪、设备互联协议、
  引擎级定制）技术水准很高，但内容广度（具体型号数量）明显没跟上架构
  深度——是"骨架扎实、肉没长满"的项目

### 1.4 十三处以上体现原作者工程能力扎实的技术亮点（精选，完整列表见
`docs/00_progress.md`第4.1节）
1. **CD拦截解算**：数值积分+最小二乘拟合+前置点计算+近炸引信解析几何
2. **ActsWorld引擎级定制**：自定义160格空间分区索引（16×10）+
   `FloorHeight`数学平面替代真实地形（不是标准Minecraft维度）
3. **`EntitySM2.motion()`跨音速空气动力学仿真**（技术含量最高）：真实
   BUST/SUSTAIN/INERTIA推力曲线 + **US Standard Atmosphere美国标准大气
   模型** + `Cd(马赫数)`阻力系数曲线精确复现真实跨音速阻力发散现象
4. **`gui.newGui`自研UI框架**：9-Slice纹理拉伸 + OpenGL模板缓冲区滚动
   裁剪 + DSL声明式语法（`unaryPlus`运算符），媲美轻量级现代UI工具包
5. `TileUYK43_SPY1D.canSeeEntityAt`用了真实**雷达地平线物理公式**
   `(√h雷达+√h目标)×常数`
6. `CMath`自建查表法三角函数库（3600项正弦表，性能优化）
7. Cable端口协议（图搜索连接）+ 电缆自身的洪水填充连通分量网络（两套
   独立的图算法配合工作）
8. `Coefficients`手写高斯消元最小二乘拟合，含自动降阶容错
9. `NanBlocker`的"先记录后决定"诊断闭环
10. CoreMod的ASM字节码注入 + `fireLivingAttackEvent`的WeakHashMap去重
11. 雷达聚类算法（`checkIsSpited`，编队分裂检测，图论BFS）
12. "大方块"HitBox透明代理机制（突破Minecraft 1×1×1限制）
13. 罗德里格旋转公式的3处实际应用（SPY-1D定位/炮口焰方向/HitBox坐标转换）

### 1.5 三个"统一双重表示"的适配器模式（贯穿全项目的核心架构手法）
1. `LaunchingItemWeaponType`：统一导弹武器标签 vs 火炮武器标签
2. `MissileLaunchingItemViewOfGunLI`：统一导弹发射项 vs 火炮发射项（真正
   的Adapter Pattern，让GunLaunchingItem能"伪装"成MissileLaunchingItem）
3. `WeaponEntityData`：统一真实游戏实体 vs 雷达追踪航迹

**这个设计意图一路贯穿到了UI层**：`UYQ21LaunchSetGuiBase<LaunchingItem,
LIId, WeaponType>`是泛型GUI基类，导弹界面和火炮界面只写了一份代码。

### 1.6 武器架构的5种类型（完整分类，重写时需要保留这个区分）
| 类型 | 基类 | 目标获取方式 | 指挥链接入 |
|---|---|---|---|
| CIWS | TileAutoWeapon | `EntityRadar.autoWeaponRadar`直接调用 | 完全自主，不经CD |
| 干扰弹(mk137) | TileLauncherNormal | 玩家右键 | 简化/临时CD实例 |
| 反舰导弹(mk141) | TileLauncherNormal | `mqiLaunchSer`队列 | 完整UYK44→WCS→CD |
| 舰炮(mk455/oto127) | TileNavalGun | GunLIController分配+手动瞄准 | 完整FCS→WCS/GunFCS→CD |
| VLS(区域防空导弹) | TileLauncherBase | `mqiLaunchSer`队列 | 完整UYK43_CD直接管理 |

### 1.7 `MissileQueItem`的80tick闭环（本次逆向工程跨度最长的悬案闭环）
`TileUYK43_CD`拦截解算里`missileAgeOffset=80tick`（"发射响应延迟补偿"）
→ `MissileQueItem.wait=80` → CD决定发射后先排队等80tick才真正调用
`launchSer`点火。从最早读CD核心算法到最后读missile模块，首尾闭环。

### 1.8 STARE状态的确切含义（经多处交叉验证）
`STARE`不是"末端寻的阶段"，是**广义的"稳态/无特别事情发生"标记**——
装弹待命（`TileVLS.init()`预装弹药初始状态）和巡航飞行中（`FlightPhase.STARE`,
`EntityMissile.postUpdate`飞离发射舰500格后触发）两种场景通用这个状态。

### 1.9 machineO设备完成度（14个子模块，用户提醒后精读证实）
9个纯空壳（BMD/BMDL/BMDR/FCS2_31/NOLQ2/NORQ1/ORQ1/STR/TACAN，无cable端口
无业务逻辑），5个功能完整（FCS2/SPQ9/SPG62/NORA/USC42）。

### 1.10 machineI.uyk44的"纯枚举占位"（用户实测确认，比占位型号更早期）
`LAMPS`/`VLA`(uyk44语境)/`DataLINK4A`/`TomahawkMissile`/`STR`/`HarpoonMissile`
——用户明确表示这6项在实际游戏里未完成。已反编译确认前4项
`UYK44Type.createTE()`均未override，实际生成`TileSimpleUYK44`空壳。
`HarpoonMissile`存在矛盾：代码层面看是"完整实现"（override了createTE），
但用户实测不可用——推测问题出在更深一层（鱼叉导弹本身可能缺EntityXXX类，
未验证）。

### 1.11 Mk41/Mk158/Mk159的真实关系（曾经误判，已用反编译代码纠正）
`TileMk41VLSBase`是抽象基类（不是"缺失的型号"），`TileMk158VLS`/
`TileMk159VLS`是它的两个具体子类，真正对应`VLSType`/`LauncherType`枚举的
`Mk158`/`Mk159`值。`Mk41`这个名字命名的是"标准/家族"概念，不该出现在
`VLSType`/`LauncherType`枚举里——**曾经写过的"VLSType缺Mk41"TODO是错误的，
已删除纠正**。

---

## 2. 尚未验证（Hypothesis）的结论

1. **Mk158为何在游戏里是64格 —— 完全未解，四条排查路径均已证伪**：
   构造函数覆盖（无）、方块放置动态大方块逻辑（无）、物品堆叠数量（无覆盖）、
   独立次构造函数（javap确认只有1个）。用户100%确认是同一版本、单个方块、
   右键确实看到64格。**这是一个诚实记录的未解矛盾**，详见
   `docs/99_rebuild/need-to-be-done.md`附录。下一步建议：直接用`javap -c`
   看完整指令级字节码（不经过Vineflower反编译），或检查资源文件里有无
   动态配置格子数的可能性（本轮分析范围仅限.kt/.java源码）。
2. **HarpoonMissile为何用户实测不可用**：代码层面`TileUYK44HarpoonMissile`
   有正确override，但可能鱼叉导弹本身缺少`EntityHarpoonMissile`类（未验证，
   参照验证SM-3的方法：检查`mqiLaunchSer`的`when`分支）。
3. ~~`TileVLS.init()`里`cellMissileStatus`被覆盖两次~~：已用`javap -p -c`
   确认是原mod真实bug；重写weapon阶段只保留一次权威初始化。详见
   `docs/99_rebuild/need-to-be-done.md`第4.1节。

---

## 3. 已知Bug和技术债

### 3.1 原mod本身的真实bug/未完成内容
| # | 位置 | 状态 |
|---|---|---|
| 1 | `vector/Vec3IRange.contains`逻辑反转 | **✅确认真实bug**（javap验证），重写代码已修复 |
| 2 | `weapon.vls/TileVLS.init()`的`cellMissileStatus`被覆盖两次 | 疑似bug，未经javap验证 |
| 3 | `TileMk158VLS`未覆盖构造函数，显示名称错误地继承自`Mk159` | **✅确认真实bug**（源码+javap双重验证，`TileMk158VLS`只有1个无参构造函数） |
| 4 | `network.other/AddRequestTargetResultMessage`两个CDResult分支`NotImplementedError` | 运行时崩溃缺口，玩家可能实际触发 |
| 5 | `acts/ActsManager.setNetwork`某火炮类型克隆`NotImplementedError` | 运行时崩溃缺口 |
| 6 | `gui`本体`UYQ21MissileLaunchSetGui.selectableWeaponTypes`包含ESSM | **✅确认**，ESSM无EntityXXX类，玩家选择后发射会静默失败 |
| 7 | SM-3/ESSM/SM2Block4/SRBOC/VLA无`EntityXXX`导弹实体类 | 已用`mqiLaunchSer`代码确认，比"占位型号"更严重的发射管线缺失 |
| 8 | machineO 9个空壳设备 | 见1.9节 |
| 9 | machineI.uyk44 6项未完成（用户实测确认） | 见1.10节 |
| 10 | `hooks/EntityAttackEventKt.fireLivingAttackEvent`去重集合从不清空，第二次同参攻击去重失效 | **✅javap确认反编译准确**，重写照实复现+KDoc标注，未擅自改行为 |
| 11 | `coreMod`三个注入型`MethodVisitor`未覆写`visitMaxs`，注入正确性依赖宿主方法栈深 | **重写已修正**（烟雾测试复现了原始`VerifyError`），详见`need-to-be-done.md`第4.2节 |

### 3.2 重写代码的"欠账清单"（依赖顺序导致的暂时占位，必须按顺序补上）
1. ~~`toolStruct/launchingitem/MissileTarget.kt`占位~~ —— **✅ 已随
   `radarEntity`回补真实服务端/客户端航迹类型**
2. ~~`tileentity/CustomTileEntity.kt`的`sendToLoadingPlayers`空函数体~~
   **✅已回补**（2026-07-25，commit d8f356b）：`coreMod`落地后新增
   `PacketHandlerASM.sendPacketPlayersLoadingTheBlock`，经注入的
   `PlayerManager.getLoadingPlayersAt` 取到区块观察者后逐个发包；
   世界不是`WorldServer`时直接返回（客户端调用无操作）
3. `cable/serializer/CableWireFormat.kt`——`ChunkedPacketSink`只有接口。
   **发送基础设施现已齐备**（`sendPacketPlayersLoadingTheBlock`已随`coreMod`
   一并落地），现在缺的只是`cable`的`CableConnectionDataPacketMessage`
   （B层消息类，PacketId=96），随相关业务模块补
4. `network/TileEntityMessage.kt`——`ActsWorldResolver`是接口seam，默认实现
   把所有世界都当作非ACTS世界（正常路径可用）。等`acts`模块落地后安装
   真实resolver（`ActsWorldResolver.installed = ...`），打通
   "世界套世界"训练沙盒寻址
5. `GunLIController`及`GunLaunchingItem`/`MissileLaunchingItemViewOfGunLI`
   仍受阶段4 weapon/missile与阶段5 gui阻塞，当前只是明确标注的接缝

### 3.3 需要你（AI）主动核实的风险点
- `mil.usn.asm.tileentity.CustomTileEntity`真实继承了Forge的`TileEntity`
  并覆盖了`updateEntity()`——**这个方法名已经过编译验证是对的**（这套
  MCP映射下`func_145845_h`确实对应`updateEntity`这个名字）
- `mil.usn.asm.cable.WorldAccess.kt`里`getTileEntityAt`/`isRemovedFromWorld`
  这两个方法名**尚未被单独验证过**（只是编译通过，不代表运行时行为正确，
  因为目前没有真正调用过这条路径），后续接入`network`模块真正跑起来时
  要留意

---

## 4. 当前项目的架构理解

### 4.1 指挥链层级（感知侧 + 打击侧）
```
TileUYK43_CD（核心指挥：拦截解算+雷达融合+目标分配）
├─ SPY1D阵列(TileUYK43_SPY1D聚合器) ─ TileSPY1D×4面（罗德里格定位）
├─ ADS(TileUYK43_ADS) ─ LSD雷达显控台 + UYQ21显控台×N
├─ BMD(TileUYK43_BMD)（薄壳端口，逻辑在CD里）
├─ LINK(TileUYK43_LINK) ─ USC42卫星终端 ─ Link11数据链
│      (非单机模式需USC-42硬件支撑；BMD扩展共享弹道预测数据，对应真实CEC)
├─ ACTS(TileUYK43_ACTS) ─ ActsWorld训练沙盒（需CD+WCS都连接才启用）
│      (自定义160格空间分区+FloorHeight数学地板+NBT深拷贝设备克隆)
├─ 表面雷达(独立)：SPS49/OPS28/OPS24B/OPS20（简化探测公式，非SPY-1D的完整地平线公式）
└─ WCS(TileUYK43_WCS，第二繁忙节点)
       ├─ CIWS(全自主) / 反舰导弹 / 防空导弹FCS×4 / VLS×2
       ├─ GunFCS(互斥：直连UYK44GunFCS 或 经TileUYK43_GunFCS中转)
       │      └─ 舰炮(TileNavalGun) [FCS2或SPQ9二选一火控雷达]
       ├─ 干扰弹(简化触发) / UYQ21显控台×N(炮控模式)
       └─ ACTS(Master角色)
```

### 4.2 三层指挥链（machineI.uyk43 → uyk44 → 真实硬件）
CD/WCS(第二层) → UYK44薄壳中转(第三层) → 真实武器/传感器硬件。
**CD管感知（雷达/卫星/数据链直连CD），WCS管打击（武器类设备走WCS）**，
职责分工清晰。

### 4.3 横切基础设施
- **Cable电缆网络**：Master/Slave端口图搜索 + 电缆自身的洪水填充连通
  分量网络（两套独立算法配合，前者管设备互联，后者管物理电缆分组）
- **Network协议**：66种Packet，服务端权威架构，按需/全服广播区分，
  GZIP压缩是集合类数据的默认编码规范。**重写现状**：A层基础设施已完成
  （见开头阶段说明），B层64个消息类的discriminator分配表完整保留在
  `PacketId`对象里（重写工程`network/PacketHandlerASM.kt`），可作为
  "每种玩家交互→Packet ID"的功能地图直接查阅
- **PowerCategory电力系统**：`try+验证+失败反馈+兜底广播`容错范式
  （`PowerMessage`），正式玩家界面按分类分组展示（`UYQ21PowerGui`）
- **导弹物理引擎**：`predictedSpeed`（CD用的简化多项式近似，用于快速
  拦截估算）vs `motion()`（导弹本体飞行用的完整物理仿真，含真实推力曲线+
  大气密度+阻力系数）——**两套不同精度模型服务两个不同目的**，是重写时
  必须理解和保留的关键分层设计
- **CoreMod字节码注入**：给原版`PlayerManager`/`PlayerInstance`注入
  "查询区块观察玩家列表"能力（`getLoadingPlayersAt`），驱动`sendToLoadingPlayers`
  这套按需网络同步机制；给原版`EntityLivingBase`注入受击事件钩子（配合
  `WeakHashMap`去重，防止同一次攻击被重复处理）
- **Observer模式**：`Subject<T>`巧妙复用Kotlin属性委托协议（`by Subject()`
  语法），实现"内部广播+外部只读订阅"的权限分离
- **GUI框架**：`gui.newGui`（9-Slice+模板缓冲区裁剪+DSL语法的自研框架）
  是所有具体界面的地基；`toastAlert`（提示系统）+`radarGui`（PPI雷达
  显示，含真实NATO敌我配色）复用`newGui`的渲染基础设施

### 4.4 数据结构分层（发射管理）
```
MissileLaunchingItem  — 交战意图（全生命周期，玩家/GUI层）
MissileUpdateItem     — 飞行物理状态（仅Flying阶段，Comparable按碰撞时间排序）
MissileQueItem        — 轻量调度凭证（80tick延迟发射，CD每tick分批处理）
```
三层职责完全独立，火炮有镜像对称的`GunLaunchingItem`。

---

## 5. 后续开发建议（优先级，详见`REBUILD_PLAN.md`）

1. **P0**：修复已确认的bug（`Vec3IRange.contains`已修，`TileMk158VLS`
   显示名称、`cellMissileStatus`覆盖问题）
2. **P1**：处理玩家可实际触发的功能缺陷（ESSM可选但不可用等）
3. **P2**：补全核心导弹型号（SM-3/ESSM/SM2Block4，需要全新EntityXXX类+
   `motion()`推进参数）
4. **P3**：machineO/uyk44空壳设备的功能补全（内容广度，非阻塞项）
5. **P4-P5**：架构优化 + 新功能设计（IR导引头、摩擦热模型、能量账本，
   这些是用户提出的新想法，尚未开始设计细节）
6. **持续**：按"一个模块彻底写完+验证，才能进入下一个模块"的规则推进
   重写代码

---

## 6. AI继续参与本项目时必须知道的原则

### 6.1 精读/验证纪律
1. **凡是涉及循环控制流的"诡异反编译代码"，必须用javap验证再下bug结论**，
   不能仅凭反编译源码的"控制流古怪"就判定是bug（已有3次假警报的教训）。
   简单的if-else/instanceof条件跳转链，反编译可靠，不需要额外验证。

   ⚠️ **`// $VF: Unable to resugar` 这条注释底下盖着至少两种不同的缺陷**
   （2026-07-25 `resugar-sweeper` 发现第二种）：

   | 缺陷 | 表现 | 实例 |
   |---|---|---|
   | **边界颠倒** | 循环的方向/初值被搞反，渲染成立刻 break 的死循环 | `ServerRadarEntityData.update` 的 5 处 `downTo` |
   | **布尔极性反转** | 内联 `while(cond){}` 丢了取反号，渲染成 `if (cond) break`——**语义完全相反** | `RadarDataRecorder.removeDuplicates` 的 `if (var23.has(var25)) break`，真实是 `while (has())` |

   **看到这条注释不能只按"downTo 颠倒"一种模式脑补**，必须每次拉字节码看
   `if_icmpge`/`ifeq`/`ifne` 到底是哪个分支跳到退出。
   已核实的循环查 `docs/00_project/05_resugar-table.md`，不要重复验。
2. **精读一个模块，必须核对反编译源码目录的真实文件数量**（排除Kotlin
   编译器生成的`$WhenMappings`/内联lambda等合成类），不能仅凭"提取材料
   数量少于统计数字"就断定有缺口，也不能不核对就宣称"100%完成"
   （`vector`/`enums`曾被误判有缺口，`machineI.uyk44`则是真实有缺口，
   两种情况都要靠实际核对区分，不能靠印象）
3. **实际游戏截图/用户实测反馈，是比纯读反编译代码更高优先级的证据来源**——
   遇到矛盾时，先假设自己的静态分析可能有遗漏，深挖到字节码级别
   （`javap -p`看真实存在的方法/构造函数），而不是轻易怀疑用户的观察
4. **如果多轮排查后依然无法解释一个矛盾，诚实记录为"未解决"，不要为了
   给出答案而编造缺乏证据的解释**（Mk158的64格之谜是这个原则的实践案例）

### 6.2 重写代码纪律
1. **一个模块必须彻底写完（含所有子部分）并且编译验证通过，才能开始
   下一个模块**——包括写完之后要主动核对"这个模块原本的完整范围是否
   真的都覆盖了"，不能因为"写了几个有意思的类"就当作模块完成（`enums`
   模块曾因此漏掉`CanisterType`家族等一整批标签类）。

   **⚠️ 这条纪律已经被违反过第二次**：`toolStruct` 曾被三份文档标为
   "✅ 全部子部分编写完成"，2026-07-25 写 `radarEntity` 时才发现原 56 个真实
   顶层文件里有 **10 个类从未重写**（约1388行），包括三大适配器模式中的两个。
   **教训：光靠"编译通过"完全测不出漏写**——没人引用的类，缺了也一样编译成功。
   **模块收尾时必须机械地做一次文件级 diff**：
   ```bash
   # 原始类名清单
   ls decompile_clean/asm/<模块>/*.kt | grep -v '\$' | sed 's|.*/||; s|\.kt$||' | sort
   # 与重写工程实际声明的类型名逐个比对，逐条确认差异是"改名/合并/跨包移动"
   # 还是"真的漏了"——不要靠印象
   ```
2. **每一批新代码写完，必须先编译验证（`./gradlew compileKotlin`），再写
   "逻辑正确性"测试（`./gradlew test`）**。测试放
   `src/test/kotlin/mil/usn/asm/<模块>/<模块>Test.kt`，用 JUnit 5 +
   `kotlin.test`，方法名用中文反引号写清验证意图。
   已有 `CableTest`/`CableWireFormatTest`/`CoreModTest`/
   `NetworkSerializationTest`/`ObserverTest`/`DebugPointTest`/
   `ToolStructTypesTest`/`UYK44Test` 八套可参照（共70用例）。
   **不要再往 `src/main` 里写 `fun main()` 式的验证脚本**——2026-07-25 之前
   是那个模式，但那样写的测试会被编译进发布 jar 分发出去，已全部迁走。
   `CoreModTest` 值得特别参照：字节码这类"编译期查不出、运行期才炸"的东西，
   要想办法让 JVM 自己去验（它合成桩类后 `Class.forName` 触发字节码校验器）
3. **测试断言本身也要经得起推敲**——曾经写过两处有问题的测试
   （一处逻辑时序错误的断言、一处用高度重复字符串导致GZIP过度压缩使
   测试失去意义），发现后应立即重写而不是留着凑数
4. **遇到依赖尚未编写的模块时，用清晰标注的占位/TODO处理**，不要为了
   "看起来完整"而写一段自欺欺人的空转代码（`setSTARE()`的教训——发现
   STARE根本不属于当前枚举后，直接删除该方法并注释说明，而不是写一个
   什么都不做的假实现）
5. **依赖顺序导致的占位，必须同步记入`docs/99_rebuild/need-to-be-done.md`
   的"欠账清单"**，防止遗忘

### 6.3 与用户的沟通/工具使用纪律
1. **长文本粘贴进对话框在此环境里经常丢失内容**（已反复发生）——凡是
   命令行输出、文件内容超过几十行，一律要求用户**先生成文件再用文件
   上传方式发送**（`cat xxx > ~/Desktop/xxx.txt`然后拖拽上传），不要
   依赖复制粘贴
2. **批量精读材料，用`cat 目录/*.md > 合并文件`的方式一次性打包上传**，
   比一个个贴文本高效得多，本项目全程验证有效
3. **多个候选文件用`ls`确认真实存在再要求上传**，避免命令路径写错
   （比如`settings.gradle.kts`是相对当前目录的文件，不是沙箱路径）
4. **给用户的每份新文档，都要明确告知放进项目的哪个具体目录**，因为
   用户手动管理本地文件，不明确路径容易导致文件放错位置（`ToolStructInterfaces.kt`
   内容被误存成`CustomTileEntity`内容的教训）

---

## 7. 如果开启全新对话，需要哪些文档/信息才能无缝继续

### 7.1 必须提供给新AI的文档（按阅读优先级）
1. **本文档**（`AI_ONBOARDING.md`）
2. `docs/00_project/07_code-quality-audit.md`——当前运行风险、验收闭环和DoD
3. `TODO.md`——P0完成证据与P1之后的可执行任务清单
4. `docs/00_progress.md`——全局导航索引，含全部技术亮点+bug清单+文档索引
5. `docs/99_rebuild/need-to-be-done.md`——mod内容缺什么的权威清单+欠账清单
6. `REBUILD_PLAN.md`——重写阶段/模块/优先级规划
7. `progress.md`（根目录）——精读+重写进度打勾清单
8. 具体要继续动手的模块对应的精读文档（比如要写`radarEntity`就看
   `docs/radarEntity/`下的全部文件）



### 7.1b Agent 分工体系（2026-07-25 起）

本项目配了若干 subagent 分担机械性工作。**接手前先读
`.claude/agents/README.md`**（名册 + 所有 agent 共同的硬规矩）。

- **它们的产出是权威查表，不要重新验**：
  `docs/enums/enum-wire-values.md`（枚举线格式值）、
  `docs/00_project/05_resugar-table.md`（循环真实边界）
- **它们跑过什么、发现了什么**：`docs/00_project/06_agent-ledger.md`（登记簿）
- agent **不能实时互相通信**，只能通过上述文件异步交接；也**不能互相派活**，
  越界发现写进登记簿的"移交"栏，由主控决定派谁
- **agent 产出必须抽验后才采纳**。首次跑 `enum-arg-extractor` 时它把自检做成了
  "声明方法相同"而非真的重跑，是主控事后补验才确认可信的。定义已收紧，
  但**抽验这一步不能省**——挑正面断言、负面断言、最微妙的那条各验一条

### 7.2 必须提供的项目现状信息
1. **当前`git log`/`git status`**——确认代码实际进度，不要轻信对话记忆
2. **当前`docs/`目录的真实文件列表**（`find docs -name "*.md"`）——
   本项目发生过好几次"文档没有真正保存到本地"的情况，必须用真实文件
   列表核对，不能只听对话历史
3. **当前`build.gradle.kts`/`settings.gradle.kts`的真实内容**——上面
   记录的Forge插件应用方式等坑，需要确认没有被意外改回错误状态
4. **最近一次`./gradlew build`的结果**——确认项目当前处于"能编译"的
   基线状态，再决定从哪里继续

### 7.3 建议的第一步操作（新对话开场白模板）
```
继续 AegisSystemMod 逆向工程+重写项目。
已读 AI_ONBOARDING.md / docs/00_progress.md /
     docs/99_rebuild/need-to-be-done.md / REBUILD_PLAN.md / progress.md。

两个工程：
- 资料库 ASM-Recovere（反编译源码+文档+进度）
- 重写工程 ~/IdeaProjects/Aegis-System-Mod（gradle，代码写这里）

当前资料库 git：[粘贴 git log --oneline -5]
当前重写工程 git：[粘贴 cd Aegis-System-Mod && git log --oneline -5]
当前 docs/ 目录：[粘贴 find docs -name "*.md"]
接下来想做：[具体任务，比如"继续写 coreMod 模块" 或
            "调查 TileMk158VLS 64格之谜" 或 "补全 SM-3 导弹实体类"]
```

### 7.4 权威进度文档的分工（避免文档打架）
- `progress.md`（资料库根目录）= 精读+重写进度的**唯一权威打勾清单**，
  含两工程关系说明。任何进度变化以它为准。
- `REBUILD_PLAN.md`（资料库根目录）= 重写阶段/模块/优先级规划（阶段0-5）。
- `TODO.md`（资料库根目录）= 全部具体行动项（P0-P7 分级）。
- `docs/00_progress.md` = 逆向精读期的总结导航，第8节起指向上述三份文档，
  **不再记录重写进度**（避免与 progress.md 重复冲突）。
- 每完成一个模块并提交，请同步更新 progress.md + REBUILD_PLAN.md，并在
  commit message 里写清对应的另一工程 commit 号，方便交叉追溯。
