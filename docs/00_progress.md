# 00_progress— Aegis System Mod 逆向工程阶段性总结

> **归档导航**：本文索引逆向研究成果，不再追踪当前工程进度。当前状态见
> `Aegis-System-Mod/docs/ROADMAP.md`、`docs/tasks/`和`docs/reports/BUILD_STATUS.md`。

> **文件名说明**：本文件名为 `00_progress.md`，但内容是**全局导航索引**，
> 不是进度清单。真正的进度打勾清单在根目录 `progress.md`。

> 截至目前的完整成果汇总。项目：`AegisSystemMod`（modid），版本 1.5.7a，
> 包名 `com.gitlab.minecraft_defense_force.asm`，Kotlin 1.7.10 + Forge 1.7.10。
> 本文档是导航索引，细节见各分文档。

> **迁移时快照（2026-08-30）**：P0最小可运行闭环已完成（commit `10a1d69`）；
> `f3687af`恢复MQO导入和8个现有设备的真实模型/贴图，`aeb28bc`补充雷达旋转插值。
> JDK 8下163/163测试与`assemble`通过，并已完成Forge世界视觉验收。

---

## 1. 项目全貌速览

| 项 | 值 |
|---|---|
| 源文件数 | 849个（846 kt + 3 java），对应约1356+个字节码class |
| 包数 | 91个 |
| 内容量 | 36 Block + 52 TileEntity + 21 Item + 9 Entity |
| 开发语言 | Kotlin 1.7.10（非最初以为的1.1.x），大量使用协程/inline class/密封类 |
| 混淆方式 | invokedynamic调用混淆（`CallSite_ASM`），已100%还原 |
| 核心定位 | 不是"军事题材游戏mod"，而是Minecraft里的简化防空拦截仿真系统 |

## 2. 工具链成果（可复用的逆向工程基础设施）

| 脚本 | 作用 |
|---|---|
| `scan_tree.py` | 目录结构扫描 |
| `scan_project.py` | 源文件统计（包/类/合成类分类） |
| `scan_bytecode.py` | 纯Python字节码解析器（继承/接口/依赖提取，已用真实JDK验证） |
| `scan_registrations.py` | 方法体指令解析，提取注册API调用点 |
| `deobf_callsite.py` | **核心**：CallSite_ASM混淆还原器（支持Vineflower尖括号格式+CFR圆括号格式） |
| `batch_deobf.py` | 批量反编译+还原一键脚本 |
| `cfr_rescue.py` | 对Vineflower Kotlin插件崩溃的13个类用CFR补救 |
| `extract_reading.py` | 按模块提取精读材料，标记算法密集方法 |

**成果**：`decompile_clean/` 是全项目的高质量源码基准（833 Kotlin + 13 Java），
17000+处混淆调用全部还原，可作为后续精读和重建的可靠依据。

## 3. 已完整精读的模块/系统

### 3.1 核心枢纽：TileUYK43_CD（战斗指挥）
- Master/Slave Port端口系统：CD是几乎所有子系统的连接中枢
- **完整拦截解算闭环**：
  - `predictedSpeed`（导弹速度，分段多项式弹道拟合）
  - `calcTimeToCollision`（碰撞时间，两级数值积分）
  - `canHitTargetEntityByMissileWhenLaunch`（发射决策，前置点拦截+射程包线）
  - `TargetPosCreator`（目标轨迹预测，主轴降维多项式拟合）
- `updateEntity`主循环：Link11数据链融合 + 自动目标分配的分批节流
- Kotlin value class（MissileId/GunLIId）确认使用

→ 详见 `machineI/uyk43/tile-uyk43-cd-00.md`~`-03.md`, `TargetPosCreator.md`

### 3.2 Vector 模块（数学地基）
- 惰性求值+缓存（`by lazy`）：全项目"平方比较避免开方"性能哲学的源头
- 网络序列化扩展内置（DataInput/Output, ByteBuf）
- **疑似Bug#1**：`Vec3IRange.contains` 逻辑疑似反转
- 协程使用证据（`sequence{yield}`遍历范围）

→ 详见 `vector/vector-modules.md`

### 3.3 Matrix 模块
- `rotateMatrix` = 标准罗德里格旋转公式（专业级3D数学）
- **疑似Bug#2**：`pow()` 循环边界方向错误，功能实际失效

→ 详见 `matrix/matrix-modules.md`

### 3.4 Enums 模块（业务规则与状态定义）
- 状态机"前向引用"限制的反射workaround（3处，惯用编程模式）
- **导弹与火炮统一的LaunchingItem状态机抽象**（memberID百位分类编码）
- **导弹型号完成度清单**（字节码验证）：
  | 型号 | 状态 |
  |---|---|
  | SM-2 | ✅ 完整（唯一，含航空航天级分段多项式弹道模型） |
  | TcTM | ⚠️ 训练靶弹（简化但可用，专为测试拦截系统设计） |
  | SM-3/ESSM/SM2Block4/SRBOC | ❌ 占位（仅名字/ID，无速度模型） |
  | VLA | ⚠️ 部分实现 |
- **新发现待探索系统**：`PowerCategory`电力管理（Radar/Network/WeaponMissile/
  WeaponGun/Gui五类）

→ 详见 `enums/enums.md`（含第二批合并）, `LaunchableMissileType.md`,
`missile-type-parameter-table.md`

### 3.5 Cable 模块（全项目第二基础设施）
- Master/Slave端口连接协议：真实图搜索+物理断线检测
- InfinitySlavePorts：懒加载式"无限插座排"设计
- PortsContainer.Walker：BFS图遍历（协程实现，第三处协程证据）
- **解谜**：`doSomethingPhase` = ICableUpdateTile生命周期第三阶段（非占位符）
- 网络同步协议：GZIP压缩+200字节分片+按需更新，专业级设计

→ 详见 `cable/cable.md`

### 3.6 CoreMod 模块（ASM字节码注入）
- `EntityAttackEventVisitor`：全实体受击事件钩子（可取消判定）
- `TextureMapHookVisitor`：纹理注册事件钩子
- **重大发现**：`PlayerInstanceHookVisitor`+`PlayerManagerHookVisitor`联手给原版
  注入"查询区块观察玩家列表"的公开API——解释了CD的`sendToLoadingPlayers`底层实现，
  是网络性能优化的底层黑科技
- 完成度评价：全项目少数"无占位迹象"的扎实模块之一

→ 详见 `coreMod/core-mod-modules.md`

## 4. 项目级发现汇总（跨模块的重要结论）

### 4.1 技术亮点（体现原作者工程能力的证据）—— 累计已确认十三处以上

**四大"超出游戏mod常规水准"的重大技术发现**（贯穿多个完全不同领域）：
1. CD拦截解算（数值积分+最小二乘拟合+前置点计算+近炸引信解析几何）
2. ActsWorld引擎级定制（自定义160格空间分区+US Standard Atmosphere式数学
   平面地板，虽是游戏地形非大气，但同属"真实物理近似建模"精神）
3. **EntitySM2.motion()跨音速空气动力学仿真**——真实推力曲线(BUST/SUSTAIN/
   INERTIA)+**US Standard Atmosphere美国标准大气模型**+Cd(马赫数)阻力发散
   曲线精确复现真实风洞数据形状
4. **gui.newGui自研UI框架**——9-Slice纹理拉伸+OpenGL模板缓冲区滚动裁剪+
   DSL声明式语法，媲美轻量级现代UI工具包

**其余技术亮点**：LaunchingItem统一状态机(3处适配器模式)、Cable端口协议+
洪水填充连通分量网络、CoreMod字节码注入(WeakHashMap去重)、雷达聚类算法
(checkIsSpited图论BFS)、Coefficients手写最小二乘、NanBlocker诊断闭环、
CMath查表三角函数库、SPY-1D雷达地平线公式、EntityMissileBase的强制区块
加载+身份重建机制、"大方块"HitBox透明代理、罗德里格旋转公式(3处应用：
SPY-1D定位/炮口焰方向/HitBox坐标转换)。

### 4.1b 疑似bug/技术债追加

| # | 位置 | 状态 |
|---|---|---|
| 5 | `weapon.vls/TileVLS.init()`的cellMissileStatus被覆盖两次 | ✅ javap确认真实bug：先写入NONE/STARE，随后无条件用全NONE数组覆盖；weapon重写时只初始化一次 |
| 6 | `weapon.vls/TileVLS.mqiLaunchSer` | **确认**：SM-3/ESSM/SM2Block4/SRBOC/VLA连EntityXXX类都不存在，非bug而是明确的开发缺口 |

### 4.2 疑似"控制流异常"清单 —— 已全部用javap字节码验证完毕

| # | 位置 | 验证结果 |
|---|---|---|
| 1 | `vector/Vec3IRange.contains` | ✅ **真实bug**——越界返回true，范围内返回false，语义完全颠倒（简单if-else条件链，字节码可靠） |
| 2 | `matrix/Mat3x3D.pow()` | ❌ 假警报——字节码是正常的`for(i=0;i<times;i++)`，功能完好 |
| 3 | `radarEntity/server/ServerRadarEntityData.getXSpeedAverage/getZSpeedAverage` | ❌ 假警报——字节码是正常的`for(i=1;i<pointCount;i++)`，目标运动预测机制从未损坏 |
| 4 | `acts/ActsManager.stopActs`判断条件 | ❌ 非bug——字节码证实是故意设计的合理前置校验（instanceof+ifne，非循环resugar问题） |

**方法论结论**：Vineflower反编译器对`for`循环边界的"解糖"(resugar)存在系统性缺陷，
会把正常递增循环错误渲染成看似"反向死区间"的Kotlin语法（如`times..0`、
`pointCount..1`）。但简单的if-else/instanceof条件跳转链反编译可靠。**四次验证
一真三假，说明必须逐个字节码核实，不能仅凭反编译源码的"控制流古怪"就下bug结论。**

**唯一确认的真实bug**（`Vec3IRange.contains`）影响范围有限（一个边缘的范围判断
工具方法），**拦截系统的核心链路（碰撞解算、目标预测、矩阵运算）均已验证健全**。

### 4.3 已确认的技术栈事实
- Kotlin **1.7.10**（非最初假设的1.1.x）
- 使用Kotlin协程（`sequence{yield}`），至少4处确认：Vec3IRange.iterator、
  PortsContainer.Walker.walk、TickRunnerImpl/MissileLaunchingItem.serverTick、
  MissileLaunchingItem.checkRecommendFireTickRunner
- 使用Kotlin inline/value class（MissileId, GunLIId, Module疑似候选, 可能还有Coefficients）
- 使用sealed class（LaunchableMissileType, LaunchingItemWeaponType）
- 反混淆：invokedynamic全项目17000+处已还原
- 已知运行时崩溃缺口（2处）：`AddRequestTargetResultMessage`里两个CDResult分支
  未实现(NotImplementedError)；`ActsManager.setNetwork`里某火炮类型克隆未实现
  (NotImplementedError)

### 4.4 待开发/待完善清单（如果继续开发这个mod）
1. **导弹型号补全**：SM-3（反导）、ESSM（点防御）、SM2Block4、SRBOC需要参照
   SM-2的模式实现速度模型和性能参数
2. **VLS型号**：`VLSType`枚举里没有Mk41（经典宙斯盾垂发系统），可能是缺失项
3. **两个疑似bug**需要验证并修复
4. **PowerCategory电力系统**尚未深入研究，值得探索

### 3.7 RadarEntity 模块（雷达追踪核心，拦截闭环的"探测"环节）
- Single/Complex双结构：单目标 vs 编队目标
- **观察者模式事件总线**：新增/修改/移除三个Subject，解耦的事件驱动架构
- 自适应"对数时间轴"历史缓冲区（近密远疏采样），配合最小二乘拟合
- **编队自动聚类**（距离<5格自动合并）与**基于连通分量的编队分裂检测**（图论BFS算法）
- 编队位置=全体成员质心（复用vector.average()）
- Ally敌我识别、TargetKind按Y轴高度自动分类（善用游戏引擎特性简化实现）

→ 详见 `radarEntity/radar-entity-modules.md`, `ServerRadarEntityData.md`,
`complex-ServerRadarEntityData.md`

### 3.8 toolStruct 模块（全项目耦合度最高的包，拦截系统的底层机制）
- `Coefficients`：手写高斯消元法的最小二乘多项式拟合，含自动降阶容错
- `NanBlocker`："先记录、后决定"的NaN诊断闭环，Closeable+扩展函数设计
- `LateInitArray`：带初始化校验的防御性数组包装（历史缓冲区的底层结构）
- `TickRunnerImpl`/`TickRunnerKt`：Kotlin协程手写的跨tick异步等待框架（确认）
- `MissileLaunchingItem`/`MissileUpdateItem`/`MissileQueItem`：发射管理三层数据
  结构（交战意图/飞行物理状态/调度凭证），此前的悬案已解开
- `GunLaunchingItem`：与MissileLaunchingItem镜像对称的火炮版实现

→ 详见 `toolStruct/tool-struct-modules-01.md`

### 3.9 Network 模块（横切通信层，8个子包全部精读完毕）
- `PacketHandlerASM`：66种Packet的完整注册清单，是整个mod功能面最细粒度的索引
- **重大发现**：`TileEntityMessage`揭示"世界套世界"(ACTS)寻址机制
- **线索闭环**：`sendPacketPlayersLoadingTheBlock`直接调用CoreMod注入的
  `HooksKt.getLoadingPlayersAt`，从字节码注入到实际使用完整串联
- `network.li`/`gunLi`：LaunchingItem网络同步；自动接战决策链；多玩家炮塔
  控制权协议（此前完全未知的多人协作特性）；`single()`脆弱模式反复出现
- `network.tileSync`：`PowerMessage`的"try+验证+失败反馈+兜底广播"容错范式；
  按需广播vs全服广播的性能区分；LSD Operation的命令模式（值得推广的设计）
- `network.radar`：全量/增量雷达同步；哨兵值编码技巧；敌我变更触发即时自动交战
- `network.missile`：导弹生命周期消息链；自诊断降级容错（O(n)兜底+诊断日志）
- `network.link11`：信道设置往返流程；服务端权威架构
- `network.other`：ACTS训练沙盒证实；调试工具链；**发现2处NotImplementedError
  运行时崩溃缺口之一**（CDResult映射未完成）

→ 详见 `network/network-modules-core.md`

### 3.10 Acts 模块（世界级战斗训练系统，9个文件全部精读完毕）
- **技术含量最高的引擎级定制**：自定义160格空间分区索引（10×10标准区块打包）、
  `FloorHeight`数学平面替代真实地形（解释了DemoEntity诡异坐标之谜）
- **设备克隆机制**：通过NBT深拷贝，为训练世界1:1复刻主世界设备状态
- **"多对一代理"模式**：`ActsUYK43_SPY1D`聚合多个真实雷达面，简化训练场景控制
- **策略模式**：`IASMNetworkData`可插拔（`NormalNetworkData`↔`ActsNetworkData`），
  CD核心逻辑对"是否训练模式"完全无感知
- **防御性编程**：`Thread.dumpStack()`用于自建空间索引的坐标校验
- **已用字节码确认**：`stopActs`判断条件是合理设计非bug；**发现2处
  NotImplementedError崩溃缺口之二**（某火炮类型的ACTS克隆未实现）

→ 详见 `acts/acts-module-core.md`



## 5. 本轮新增完成的模块（datalink → gui.toastAlert，一次性列出）

> 这一轮精读一口气完成了几乎全部剩余模块。以下按完成顺序简要记录核心发现，
> 详细内容见各自的文档文件。

### 5.1 Datalink 模块（5/5文件）
Link11数据链完整实现：`RadarSystemInfo`(压缩摘要传输)、`Link11Channel`(距离
过滤，MAX_DISTANCE)、**`BmdExtraRadarInfo`(弹道导弹防御专用扩展——预测落点+
命中时间的跨舰共享，对应真实CEC协同交战能力)**、`ILink11Member`接口契约、
`Link11`全局信道管理器。→ `datalink/datalink-modules.md`

### 5.2 machineI.uyk43 模块（18/18类）
UYK-43核心枢纽的全部8个职能变体+支撑类。关键发现：**"切换UYK43Type需要真正
替换TileEntity对象"**（非改字段）；`TileUYK43_WCS`是继CD后第二繁忙节点（完整
接线图：CIWS/反舰导弹/防空导弹/VLS/显控台/GunFCS互锁）；`TileUYK43_LINK`确认
Link11非单机模式需USC-42卫星终端；**`TileUYK43_SPY1D.canSeeEntityAt`用了真实
雷达地平线物理公式**`(√h雷达+√h目标)×常数`；`LIContainer.defaultLimit=32`
确认WCSFull阈值；`GunLIController`完整还原"分配→绑定炮塔→开火→驱动状态机→
同步"全流程。→ `machineI/uyk43/tile-uyk43-cd-01.md`~`-03.md`

### 5.3 machineI.uyk44 模块（16/16类）
三层指挥链确认：CD/WCS→UYK44薄壳中转→真实硬件。`TileUYK44GunFCS`的火控雷达
互斥选择(FCS2/SPQ9)；`JavaHocks.java`——Kotlin泛型表达力不足时切回Java写桥接
代码的务实设计。→ `machineI/uyk44/tile-uyk44-modules.md`

### 5.4 machineI_other 模块（uyq21/anuyh3/cicClearBoard/electric，16/16类）
**"先坐下再点一次才开界面"两段式交互设计**；UYQ21的ADS/WCS物理接线自动决定
双模式(导弹台/炮控台)；**明确区分"真正互动设备"(UYQ21/Electric)与"纯装饰
道具"(ANUYH3/ClearBoard)**。→ `machineI/other/machine-i-other-modules.md`

### 5.5 machineO 模块（52/52类，14个子包）—— 含完成度全景图
**用户提醒"很大一部分没完成"，精读证实并精确定位**：14个子模块中7个是纯空壳
（BMD/BMDL/BMDR/FCS2_31/NOLQ2/NORQ1/ORQ1/STR/TACAN），5个功能完整
（FCS2/SPQ9/SPG62/NORA/USC42）。→ `machineO/machine-o-modules.md`

### 5.6 Radar 模块（35/35类）—— 与machineO对比鲜明，无空壳设备
**`EntityRadar.updateRadar`(830行)是全项目雷达探测真正的主引擎**，解开
checkIsSpited触发时机（周期性全量重扫）和BMD独立检测路径两大悬案；大规模
舰队距离排序性能优化；SPY-1D用完整雷达地平线公式，普通表面雷达用简化版
（分层建模精细度）；**LSD显示的是CD的画面（共享ServerEntityRadarAccess），
非独立追踪**；录像持久化为独立JSON文件。→ `radar/`（3份文档）

### 5.7 Weapon 模块（35/35类）—— 武器架构完整分类
**5种武器架构对照表**：CIWS(完全自主，EntityRadar.autoWeaponRadar直接调用)
/干扰弹(简化触发)/反舰导弹(完整UYK44→WCS→CD)/舰炮(GunLIController分配+
手动瞄准)/VLS(mqiLaunchSer队列)。`TileNavalGun`(703行)含真实弹壳抛出+冷却
水粒子。**TileVLS.init()做了CFR技术债修复(262处CallSite全部还原)**，深度
精读发现`cellMissileStatus`疑似bug（被覆盖两次，预装弹药STARE状态从未生效，
待javap验证）；**`mqiLaunchSer`确认SM-3/ESSM/SM2Block4/SRBOC/VLA连
EntityXXX导弹实体类都不存在**（比"占位型号"更严重的发射管线缺失）。
→ `weapon/`（5份文档）

### 5.8 Missile 模块（entity 8/8 + 核心6类 + item 15类）
**全项目技术含量最高的发现**：`EntitySM2.motion()`是真正的火箭推进+跨音速
空气动力学仿真——含随时间变化的推力曲线(BUST/SUSTAIN/INERTIA真实固体火箭
发动机阶段)、**`getDensity()`精确复现US Standard Atmosphere美国标准大气
模型**、`Cd(马赫数)`阻力系数曲线精确复现真实跨音速阻力发散现象。
`FlightPhase(LIFT/TURN/UP/FALL/STARE)`还原真实SAM垂直发射飞行剖面。
`checkHit`是解析几何求解的近炸引信（两条运动轨迹线最近交会点）。
**`MissileQueItem.wait=80`确认了CD核心算法`missileAgeOffset=80tick`的具体
实现**——横跨整个精读历程的悬案闭环。TcTM确认为长航时(108分钟)定速巡航训练
靶弹。CSV飞行数据记录仪(专业调试基础设施)。→ `missile/`（3份文档）

### 5.9 小模块速览（hooks/debug/recipe/particle/modelLoader/block）
- **hooks(7/7)**：CoreMod注入点消费端。`fireLivingAttackEvent`用WeakHashMap
  做"同帧去重"，精巧设计。→ `hooks/hooks-modules.md`
- **debug(4/4)**：反射驱动的端口可视化+类型化打印器注册框架。**首次获得
  确凿的日文文本证据**，强化原作者日本开发者背景判断。→ `debug/debug-modules.md`
- **recipe(1/1)**：全项目唯一合成配方——电缆。→ `recipe/recipe-modules.md`
- **particle(12/12)**：`CustomParticle.spawnParticle`三层性能过滤(ACTS跳过/
  图形设置响应/150格视距剔除)。→ `particle/particle-modules.md`
- **modelLoader(11/11)**：**重要修正**——`GroupObject`已用Display List缓存
  (按光照等级最多缓存5变体)，此前"每帧重提交顶点"的性能担忧不成立；
  `MetasequoiaObject`确认是真正的mqo文本解析器（自我纠正了"可能是OBJ解析器"
  的错误初判）。→ `modelLoader/model-loader-modules.md`
- **block(13/13)**：**电缆自身的洪水填充连通分量网络**(CableConnectionMaker，
  cable模块重要补充机制)；**"大方块"HitBox幽灵占位实现原理解密**；罗德里格
  公式第三处应用(HitBox交互坐标转换)。→ `block/block-modules.md`

### 5.10 gui.newGui + gui.toastAlert（40/40类）
**本次逆向工程第四个"超出游戏mod常规水准"的技术亮点**：`EdgeReactRenderer`
9-切片(9-Slice)纹理拉伸、`ScrollGuiElement`用OpenGL模板缓冲区实现真正的滚动
裁剪、DSL声明式构建语法(`unaryPlus`运算符)、`RadioButtonController<T>`泛型
单选组、内置可视化调试覆盖层(`drawDebug`)。`toastAlert`21个类验证了"简单GUI
类过滤风险可控"的判断——具体Toast子类均为无逻辑数据配置类。
→ `gui/new-gui-modules-core.md`, `gui_toastAlert.md`

## 6. 精读完成状态：整个mod已100%系统性精读完成

**所有模块均已完成精读**，包括最后补齐的几个小缺口：
- `gui.radarGui`(6) / `gui`本体(32) / `observer`(4) / `exception`(1) —— 已全部完成
- `vector`/`enums`此前记录的"漏读文件"经核对反编译源码目录后**确认为误判**——
  漏掉的是Kotlin编译器生成的合成辅助类(`$WhenMappings`/内联lambda产物)，
  无业务逻辑价值，两个模块实际均已100%覆盖
- `machineI.uyk44`的4个新类型(LAMPS/VLA/DataLINK4A/TomahawkMissile)——已直接
  反编译`UYK44Type.kt`确认：均未override`createTE()`，全部是复用`None`空壳
  实现的"纯枚举占位"，比SM-3等占位型号完成度更低（详见
  `machineI/uyk44/tile-uyk44-modules.md`和`99_rebuild/need-to-be-done.md`）

**方法论经验**：核对"是否真的漏读"时，必须对照反编译源码目录的真实文件列表
（区分真实业务类 vs 编译器生成的`$`合成类），不能仅凭"提取材料数量少于统计
数字"就断定有缺口——这次核对发现此前两次"缺口警报"（vector/enums）都是
误判，但`uyk44`的缺口是真实的，且通过反编译验证给出了确定性结论（非推测）。

## 7. 关于"能编译运行"的说明

重写工程`~/IdeaProjects/Aegis-System-Mod`已不再停留在规划阶段。阶段0地基、P0
范围的启动/注册、Cable、Radar、UYK43/CD/WCS、网络安全和最小玩家入口均已接通。
构建必须使用JDK 8；2026-08-30的最终P0验收为155/155测试、reobf/shadow/
`assemble`全绿，发布Jar约4.9 MiB。Forge客户端连续两次进入并保存同一集成世界，
FML加载4个Mod，CoreMod和双端网络握手正常。

这不等于整个原mod已经重写完成：P1后的武器选择缺陷、LSD回放、ACTS、
`machineI_other`/`machineO`、VLS/舰炮和缺失导弹实体仍按`TODO.md`推进。

## 7. 文档索引

> 以下为 commit `cc01868` 全面改为 kebab-case 之后的**真实文件名**，
> 已按实际目录列表核对（2026-07-25）。

```
docs/00_progress.md         本文档（全局导航索引；标题已同步为00_progress）
docs/00_project/
  01_module-map.md          真实依赖图验证过的模块地图（91个包完整分层）
  02_anchor-reading-list.md 阶段2精读优先级清单
  03_mod-entry.md           Mod入口分析 + 内容清单
  04_deobfuscation.md       反混淆全记录 + 方块注册ID核对表

docs/vector/vector-modules.md
docs/matrix/matrix-modules.md
docs/coreMod/core-mod-modules.md
docs/enums/
  enums.md                  （含第二批合并内容）
  LaunchableMissileType.md
  missile-type-parameter-table.md
docs/cable/cable.md
docs/radarEntity/
  radar-entity-modules.md
  ServerRadarEntityData.md
  complex-ServerRadarEntityData.md
  radar-entity-recording.md
  radar-entity-debug-point.md
docs/toolStruct/
  tool-struct-modules-01.md
  tool-struct-modules-02.md
  tool-struct-modules-03.md
docs/network/network-modules-core.md
docs/acts/acts-module-core.md
docs/machineI/uyk43/
  tile-uyk43-cd-00.md       核心枢纽类完整精读（00-03 四部分）
  tile-uyk43-cd-01.md
  tile-uyk43-cd-02.md
  tile-uyk43-cd-03.md
  TargetPosCreator.md     目标轨迹预测
docs/datalink/datalink-modules.md
docs/machineI/uyk44/tile-uyk44-modules.md
docs/machineI/machine-i-other-modules.md
docs/machineO/machine-o-modules.md      含完成度全景图(9/14空壳待开发)
docs/radar/
  radar-modules-core.md     核心引擎
  radar-modules-lsd.md
  radar-modules-type.md     具体型号与收官
docs/weapon/
  weapon-modules-core.md    核心基类
  weapon-modules-ciws1b.md
  weapon-modules-mk141-137.md
  weapon-modules-vls.md
  tile-vls-init.md
docs/missile/
  missile-entity-modules-core.md  含全项目技术含量最高的EntitySM2.motion()发现
  missile-entity-modules-cb.md    含MissileQueItem的80tick悬案闭环
docs/gui/
  new-gui-modules-core.md   含9-Slice/模板缓冲区裁剪/DSL语法三大发现
  gui-toast-alert-modules.md
  gui-radar-gui.md          PPI雷达显示，NATO配色
  gui-core-module.md        UYK43GUI/UYK44GUI/UYQ21*系列
docs/block/block-modules.md   含cable洪水填充网络+大方块HitBox机制两大补充发现
docs/recipe/recipe-modules.md
docs/particle/particle-modules.md
docs/modelLoader/model-loader-modules.md  含Display List渲染修正
docs/debug/debug-modules.md   含日文文本确凿证据
docs/hooks/hooks-modules.md   与CoreMod彻底闭环
docs/observer/observer-modules.md
docs/exception/exception-modules.md
docs/99_rebuild/
  need-to-be-done.md        标题为"完成度总清单"：mod内容缺什么 + 重写欠账清单
  99_all-needed.md          标题为"装备参照表"：真实装备参数考据数据
progress.md（根目录）        精读+重写进度打勾清单，每完成一个模块请更新
```



## 8. 当前阶段：逆向精读已100%完成，工作重心已转入重写

**逆向工程精读阶段已实质性完成**（上文第6节所述四个小缺口 observer/exception/
gui.radarGui/gui本体均已补齐）。工作重心已经从"精读"转入"重写"。

**重写进度、阶段划分、下一步待办不再记录在本文档**。当前权威状态已迁至
`Aegis-System-Mod`的架构、路线图、工作包和构建报告；下表仅是历史文档职责：

| 文档 | 职责 |
|---|---|
| `progress.md`（根目录） | 精读与早期重写进度归档账本 |
| `REBUILD_PLAN.md`（根目录） | 历史模块依赖与阶段规划 |
| `TODO.md`（根目录） | 历史P0-P7欠账；提升为活跃工作包后才可实施 |

**重写代码写在另一个工程** `~/IdeaProjects/Aegis-System-Mod`（gradle 工程），
本目录只存反编译资料 + 精读文档 + 上述进度规划。

**截至 2026-08-29 的历史重写快照**（不代表当前状态）：
- 阶段0地基纯逻辑：✅；阶段1基础设施源码已迁入，运行接线🟡
- 阶段2 radarEntity/radar/UYK43主要源码已迁入，但质量审计后重新打开
- 当时主线：启动/注册、cable tick与D1、EntityRadar、UYK43、网络安全组成的
  “最小可运行闭环”；`machineI_other`在此之后恢复
- 阶段4-5：weapon/missile与完整表现层待推进
- JDK 8下83个JUnit用例全绿；Forge客户端已完成集成世界取得/放置、正常
  退出重载、旧ID迁移和Tick调度回归；Cable真实世界适配器与同步仍待完成

代码质量审计与完成定义见`docs/00_project/07_code-quality-audit.md`。

遗留的两个"已读但矛盾未解"问题（非未读）：`TileMk158VLS`为何 64 格、
`HarpoonMissile`为何实测不可用——详见第 4 节及 `99_rebuild/need-to-be-done.md`。
