# 00_总览 — Aegis System Mod 逆向工程阶段性总结

> 截至目前的完整成果汇总。项目：`AegisSystemMod`（modid），版本 1.5.7a，
> 包名 `com.gitlab.minecraft_defense_force.asm`，Kotlin 1.7.10 + Forge 1.7.10。
> 本文档是导航索引，细节见各分文档。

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

→ 详见 `10_machineI_uyk43/TileUYK43_CD.md`, `TargetPosCreator.md`

### 3.2 Vector 模块（数学地基）
- 惰性求值+缓存（`by lazy`）：全项目"平方比较避免开方"性能哲学的源头
- 网络序列化扩展内置（DataInput/Output, ByteBuf）
- **疑似Bug#1**：`Vec3IRange.contains` 逻辑疑似反转
- 协程使用证据（`sequence{yield}`遍历范围）

→ 详见 `01_vector/Vector模块.md`

### 3.3 Matrix 模块
- `rotateMatrix` = 标准罗德里格旋转公式（专业级3D数学）
- **疑似Bug#2**：`pow()` 循环边界方向错误，功能实际失效

→ 详见 `02_matrix/Matrix模块.md`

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

→ 详见 `04_enums/Enums模块_第一批.md`（含第二批合并）, `LaunchableMissileType.md`,
`MissileType_ParameterTable.md`

### 3.5 Cable 模块（全项目第二基础设施）
- Master/Slave端口连接协议：真实图搜索+物理断线检测
- InfinitySlavePorts：懒加载式"无限插座排"设计
- PortsContainer.Walker：BFS图遍历（协程实现，第三处协程证据）
- **解谜**：`doSomethingPhase` = ICableUpdateTile生命周期第三阶段（非占位符）
- 网络同步协议：GZIP压缩+200字节分片+按需更新，专业级设计

→ 详见 `05_cable/Cable模块.md`

### 3.6 CoreMod 模块（ASM字节码注入）
- `EntityAttackEventVisitor`：全实体受击事件钩子（可取消判定）
- `TextureMapHookVisitor`：纹理注册事件钩子
- **重大发现**：`PlayerInstanceHookVisitor`+`PlayerManagerHookVisitor`联手给原版
  注入"查询区块观察玩家列表"的公开API——解释了CD的`sendToLoadingPlayers`底层实现，
  是网络性能优化的底层黑科技
- 完成度评价：全项目少数"无占位迹象"的扎实模块之一

→ 详见 `03_coreMod/CoreMod模块.md`

## 4. 项目级发现汇总（跨模块的重要结论）

### 4.1 技术亮点（体现原作者工程能力的证据）
1. 拦截解算闭环：数值积分+多项式回归+前置点拦截+NaN防御
2. LaunchingItem统一状态机：导弹与火炮共用一套抽象，避免重复设计
3. Cable端口协议：图搜索式连接+物理拓扑感知失效检测+专业网络同步协议
4. CoreMod的ASM补丁：为原版打洞式增加性能优化所需的API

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

→ 详见 `06_radarEntity/RadarEntity模块_第一批.md`, `ServerRadarEntityData.md`,
`ComplexServerRadarEntityData.md`

### 3.8 toolStruct 模块（全项目耦合度最高的包，拦截系统的底层机制）
- `Coefficients`：手写高斯消元法的最小二乘多项式拟合，含自动降阶容错
- `NanBlocker`："先记录、后决定"的NaN诊断闭环，Closeable+扩展函数设计
- `LateInitArray`：带初始化校验的防御性数组包装（历史缓冲区的底层结构）
- `TickRunnerImpl`/`TickRunnerKt`：Kotlin协程手写的跨tick异步等待框架（确认）
- `MissileLaunchingItem`/`MissileUpdateItem`/`MissileQueItem`：发射管理三层数据
  结构（交战意图/飞行物理状态/调度凭证），此前的悬案已解开
- `GunLaunchingItem`：与MissileLaunchingItem镜像对称的火炮版实现

→ 详见 `07_toolStruct/toolStruct_核心机制.md`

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

→ 详见 `08_network/Network模块_核心.md`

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

→ 详见 `09_acts/Acts模块_骨架.md`



## 5. 尚未系统精读的部分（后续候选）

| 模块 | 备注 |
|---|---|
| `radar`（8个子包） | 具体雷达型号实现 |
| `machineO`（14个子包） | 外围传感器/执行器 |
| `machineI.uyk44` | UYK-44火控计算机（9个职能变体） |
| `weapon`（多个子包） | 具体武器系统实现 |
| `missile.entity` | 导弹实体（580KB，全项目单模块最大） |
| `gui` / `gui.newGui` | GUI系统（已知newGui是被gui使用的新组件库；已确认gui主动调用newGui，方向明确） |
| `datalink` | Link11协议实现本体（下一站） |
| `radarEntity/recording`, `radarEntity/debugPoint` | 雷达录制回放、调试点（radarEntity其余部分） |
| `toolStruct`剩余部分 | `NormalNetworkData`, `KotlinUtil`, `MissileLaunchingItemViewOfGunLI`等 |
| `PowerCategory`具体调度实现 | 枚举+网络协议(PowerMessage)已确认，`doSomethingPhase`层面的实际分配逻辑待查 |

## 6. 关于"能编译运行"的说明

之前讨论过让项目重新编译的路径（用现成的Forge Kotlin工程做骨架，按依赖顺序
逐模块填充）。目前决定继续精读优先，编译工作留待后续。**当决定推进编译时**，
建议起点仍是 `vector`（零依赖，最简单），且已知的两个疑似bug（Vec3IRange.contains,
Mat3x3D.pow）应在填充编译阶段一并验证修复。

## 7. 文档索引

```
docs/00_Project/
  01_ModuleMap.md          真实依赖图验证过的模块地图（91个包完整分层）
  02_AnchorReadingList.md  阶段2精读优先级清单
  03_ModEntry.md           Mod入口分析 + 内容清单
  04_Deobfuscation.md      反混淆全记录 + 方块注册ID核对表
  00_总览.md               本文档

docs/01_vector/Vector模块.md
docs/02_matrix/Matrix模块.md
docs/03_coreMod/CoreMod模块.md
docs/04_enums/
  Enums模块_第一批.md（含第二批合并内容）
  LaunchableMissileType.md
  MissileType_ParameterTable.md
docs/05_cable/Cable模块.md
docs/06_radarEntity/
  RadarEntity模块_第一批.md
  ServerRadarEntityData.md
  ComplexServerRadarEntityData.md
docs/07_toolStruct/toolStruct_核心机制.md
docs/08_network/Network模块_核心.md
docs/09_acts/Acts模块_骨架.md
docs/10_machineI_uyk43/
  TileUYK43_CD.md          核心枢纽类完整精读
  TargetPosCreator.md      目标轨迹预测
```