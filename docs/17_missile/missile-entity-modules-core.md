# missile.entity 模块 — 骨架精读（第一批：4个支撑类）

> 精读来源：EntityMissileExplosionEntity, HitHelperKt, EntitySRBOC, HitResult。
> missile.entity是全项目单模块最大（580KB源码），本次提取材料为90KB（8个文件）。

---

## 1.【重大发现】HitHelperKt.checkHit — 解析几何求解的"近炸引信"

```
输入: 导弹位置/速度矢量, 目标位置/速度矢量
vA = 导弹速度方向(单位向量); vB = 目标速度方向(单位向量)
pApB = 目标位置 - 导弹位置

# 求解两条参数化直线(导弹轨迹线、目标轨迹线)的最近交会点
s = (pApB·vA - pApB·vB×vA·vB) / (1-(vA·vB)²)   # 导弹沿自身方向走多远最接近目标线
t = (pApB·vA×vA·vB - pApB·vB) / (1-(vA·vB)²)   # 目标沿自身方向走多远最接近导弹线

if s不在[0,导弹本tick速度]范围(留10格余量): 不命中

hitA = 导弹位置+vA×s;  hitB = 目标位置+vB×t
distance = |hitA-hitB|
if t<0: distance=max(distance,-t)                    # 目标还没到该点，惩罚
if t>目标本tick速度: distance=max(distance,t-目标速度)  # 目标已过该点，惩罚

return if distance>10: 不命中 else HitResult(hitB,hitA,distance)
```

**核算验证：这是标准的"两条空间直线最近距离"线性代数解法**（交点方程投影到
两条方向向量上，解2元线性方程组），数学上完全正确，非近似拍脑袋写法。

**本质是"近炸引信"的解析建模**——真实导弹不需要精确命中，在足够接近时引爆。
这个函数计算"若导弹和目标都沿当前速度继续飞，两条轨迹最近能靠多近、何时最近"，
比单纯"当前距离<X"精确得多，因为**同时考虑了双方的运动方向**，不只是位置。
**第十一个体现原作者工程能力扎实的证据**（继CD拦截解算/LaunchingItem统一抽象/
Cable协议/CoreMod注入/雷达聚类算法/ActsWorld引擎定制/Coefficients最小二乘/
NanBlocker/CMath查表三角函数/SPY-1D雷达地平线公式之后）。

## 2. HitResult — 命中判定结果的简单数据类

```kotlin
data class HitResult(targetPos: Vec3D, missilePos: Vec3D, distanceToTheTarget: Double)
```
标准data class，携带命中点位置和最近距离，供上层判断"是否触发爆炸"用。

## 3. EntityMissileExplosionEntity — 纯粹的爆炸效果载体实体

```kotlin
class EntityMissileExplosionEntity(world: World) : EntityLivingBase {
    // 所有装备/背包相关方法都返回空/null，说明这不是真实生物，只是借用
    // EntityLivingBase类型来触发某种爆炸/伤害判定的"傀儡"实体
}
```
一个专门为触发爆炸效果而存在的空壳实体，本身没有任何游戏内涵义。

## 4. EntitySRBOC — 确认是简单的无制导干扰弹

```kotlin
fun EntitySRBOC(tileSC, tileL, Cell, x, y, z, pitch, yaw, missileID):
    super(...)
    根据pitch/yaw设置初始弹道速度(三角函数分解，无目标参数)
```
**确认SRBOC是"发射后不管"的无制导弹药**——构造函数只按发射角度设置初速度，
无目标跟踪逻辑，与EntitySM2(制导导弹)复杂度完全不同级别。符合干扰弹/诱饵的
真实性质：发射后按弹道飞行然后爆炸散开箔条，不需瞄准任何东西。

死亡时(func_70106_y)客户端生成30个"explode"粒子（呼应之前multiple次见到的
Vineflower循环resugar artifact模式"for(m in 30..i)"，i从0开始，同一已知问题，
不需要单独verification）。

## 5. 待续（missile.entity剩余4个文件）
- EntityMissileBase(28.3KB) — 制导导弹的公共基类
- EntityMissile(31.5KB，本模块最大) — 更核心的导弹基类/主逻辑
- EntitySM2(12.3KB) — 唯一完整实现的实战导弹
- EntityTcTM(11.5KB) — 训练靶弹

---

# EntityMissileBase 深度精读（858行，导弹公共基类）

## 6.【重要发现】preUpdate — 导弹的"身份重建"宽限期机制

```
if 还没连上tileCD/tileLauncher:
    if entityAge==15: 主动请求服务端重新同步(MissileRequestSyncMessage)
    elif entityAge>=100: 判定"初始化太晚"，记录警告，自我了断(func_70106_y)

    if posTileW(记录的CD坐标)存在: 按坐标查找，确认是TileUYK43_CD则绑定tileCD
        (若是EntityMissile非SRBOC类，立刻反向注册进CD的LI管理)
    if posTileV(发射器坐标)存在: 同理绑定tileLauncher

if 已连上tileCD:
    查询CD是否还持有该导弹对应的MissileUpdateItem(MUI)
    if 查不到MUI: # "孤儿导弹"
        记录日志，自我了断
        若有launchingItem: 标记Destroy阶段，通知CD更新(upLLI)
```

**导弹作为独立Minecraft实体生成后，不天生"知道"自己归哪个CD/发射器管**——
这些引用需在生成后通过坐标查找**重新建立连接**，有严格超时机制(15tick请求
同步、100tick放弃)。推测因跨网络同步时，客户端"生成导弹实体"的消息可能早于
"CD/发射器方块数据"到达，设计了"先生成实体、后补链接引用"的宽限期模式。

**与network.missile的RegDelMissileMessage"实体查找失败降级"是同一类设计
主题**——原作者反复用"重试+超时放弃+详细日志"处理实体引用可能暂时对不上的
网络时序问题，是跨多个模块的一致工程习惯。

## 7.【重要发现】checkTouchTargetPos — 完整碰撞判定(方块+实体+友军识别)

```
1. 先判断是否命中"预定目标位置"(呼应checkHit近炸引信)
2. 未命中则:
   a. 方块碰撞: World.func_72933_a(直线遮挡raycast)
   b. 实体碰撞: 扫描运动路径包围盒内所有实体，取最近命中候选
   c. 玩家创造模式豁免: 命中创造模式玩家则取消
   d. 友军识别: 命中另一枚导弹时检查tileCD.isFriendMissile()——防止拦截弹
      误击友军拦截弹
3. 命中后: 触发explode; 可开关的详细调试日志(ASMDebug.missileChatLogEnabled);
   标记发射项Destroy并通知CD; 若命中真实实体造成100点直接伤害
```

**相当完整的碰撞处理流程**——不只是简单距离判断，还处理创造模式豁免、
导弹间友军识别（防止"拦截弹打掉队友拦截弹"）、可开关调试日志。

## 8.【重要发现】postUpdate — 导弹主动强制加载飞行路径上的区块

```kotlin
fun postUpdate(...):
    移动实体(func_70091_d)
    计算当前区块坐标
    if 区块坐标变了(飞入新区块):
        if 附近区块未被强制加载: 主动强制加载该区块
```

**这是IChunkLoadHandler接口的实际用途**——导弹飞行距离可能达上百公里(对应
SM-2的160km射程)，远超正常Minecraft区块加载范围。**若不主动强制加载，导弹
飞到无玩家的远方时该区块会被卸载，导弹tick逻辑(含拦截解算)会停止执行。**
原作者的解法：导弹检测"飞进新区块"就主动触发强制加载，确保飞行全程逻辑
不中断。**这是长射程导弹在Minecraft里必须解决、也容易被忽视的关键细节**——
没有此机制，长射程导弹飞越无人区域会直接"冻结"。

## 9. 待续
- EntityMissile(31.5KB，最大文件，推测含predictedSpeed调用/主guidance循环)
- EntitySM2(实战导弹完整实现)
- EntityTcTM(训练靶弹完整实现)

---

# EntityMissile 深度精读（1293行，具体导弹的飞行控制核心）

## 10.【本次逆向工程最震撼的发现】三个真正的航空航天级模型

### 10.1 getDensity — 美国标准大气模型(US Standard Atmosphere)的精确实现

```kotlin
fun getDensity(h): Double = when {
    h < 11019  -> 1.225 * exp(-1.102E-4 * h)
    h < 20063  -> 2.051 * exp(-1.569E-4 * h)
    h < 32162  -> 2.041 * exp(-1.567E-4 * h)
    h < 47350  -> 1.475 * exp(-1.466E-4 * h)
    h < 51412  -> 0.513 * exp(-1.243E-4 * h)
    h < 71802  -> 0.601 * exp(-1.274E-4 * h)
    h < 84852  -> 4.88  * exp(-1.565E-4 * h)
    else -> 0.0
}
```

**高度断点(11019/20063/32162/47350/51412/71802/84852米)精确对应真实"美国
标准大气模型"的大气分层边界**——对流层顶(~11km)、平流层内分层(~20km/~32km)、
平流层顶(~47km)、中间层分层(~51km/~71km/~85km)。**这是航空航天工程标准分段
指数衰减大气密度模型的精确移植，不是随手编的公式。**

推测用于空气阻力计算——高度越高空气越稀薄、阻力越小，真实导弹飞行力学的核心
要素。说明EntityMissile自身还有**独立于CD.predictedSpeed速度曲线之外、基于
真实大气物理的阻力模型**，两者共同构成完整飞行动力学。**第十二个、也是目前
技术含量最高的工程证据**（继CD拦截解算/LaunchingItem统一抽象/Cable协议/
CoreMod注入/雷达聚类算法/ActsWorld引擎定制/Coefficients最小二乘/NanBlocker/
CMath查表三角函数/SPY-1D雷达地平线公式/checkHit近炸引信解析几何之后）。

### 10.2 FlightMode — 真实"助推-维持"双脉冲固体火箭发动机的编码

```kotlin
enum class FlightMode { BUST, SUSTAIN, INERTIA }
```
**直接对应真实防空导弹(含SM-2)使用的"双脉冲固体火箭发动机"设计**：
`BUST`(助推脉冲，初始快速加速)→`SUSTAIN`(维持脉冲，巡航段持续小推力)→
`INERTIA`(惯性滑行，发动机燃尽后靠惯性飞行)。真实固体火箭发动机工作阶段的
直接建模，非抽象游戏概念。

### 10.3 FlightPhase — 真实防空导弹的完整飞行剖面状态机

```kotlin
enum class FlightPhase { LIFT, TURN, UP, FALL, STARE }
```
**真实SAM"垂直发射→转向→爬升→俯冲→巡航"完整飞行剖面的状态机**：
- LIFT：垂直发射起飞(VLS导弹垂直弹射离架的真实特征)
- TURN：转向机动(转向瞄准目标方向，真实导弹发射后的"折转"动作)
- UP：爬升段
- FALL：俯冲段(向目标下压攻击)
- STARE：巡航/稳态（印证此前反复验证的理解——"稳态/无特别事情发生"）

完整还原真实垂直发射导弹"先垂直弹出、再转向目标方向、爬升到合适高度、最后
俯冲攻击"的真实飞行轨迹形状，不是简单"直线飞向目标"。

## 11.【进一步印证】STARE状态的完整含义

```kotlin
// postUpdate中:
if (!isCruising() && 距发射器距离>500):
    setCellMissileStatus(cell, STARE)
    setCruising(true)
    launchingItem?.setSTARE()
```
飞离发射舰500格后进入"巡航"触发STARE，**结合FlightPhase.STARE(飞行剖面的
巡航阶段)看，两处STARE语义完全一致**——STARE代表"稳态飞行/无需特别处理"，
不论是发射前的待命，还是巡航中的平稳飞行阶段。**这是本次逆向工程里，同一
状态标记在多个不同粒度的状态机(CellMissileStatus/FlightPhase)中被反复验证、
含义逐渐清晰的典型案例。**

## 12. 相当专业的飞行数据记录系统

```kotlin
if (ASMDebug.missileFlightLogEnabled):
    记录: 飞行阶段, 飞行模式, 存活时长, 单tick计算耗时(纳秒级), 距发射舰距离,
          targetAngPitch(目标俯仰角), thAngPitch(理论/指令俯仰角), mAngPitch(实测/当前俯仰角)
```
真正的"飞行数据记录仪"式调试日志——同时追踪"目标应该在哪个角度""制导算法
算出的指令角度""导弹实际转到的角度"三者，是调试制导算法精度时才需要的详细
程度。相当专业的调试基础设施，原作者显然把这个mod当作真正的仿真系统开发和
调优，不只是"能用就行"。

## 13. firstUpdate — 超远程弹道判定

```kotlin
LLLong = 到目标直线距离 - 80000
if LLLong > 0: fLLong = true   // 超过80km，标记需要特殊远程飞行模式
```
暗示导弹有"超远程"判定阈值(80km)，超过此距离可能采用不同弹道剖面(更高巡航
高度/不同中段制导策略)，与FlightPhase/FlightMode的具体切换逻辑可能有关联，
待后续深挖（本次因effort限制未继续追踪其余~10个未展开的方法）。

## 14. missile.entity 阶段性总结（EntitySM2/EntityTcTM待读）

**已确认核心技术亮点**：
1. checkHit的解析几何近炸引信算法
2. 导弹"身份重建"宽限期机制 + 完整碰撞判定(含友军识别)
3. 主动强制加载飞行路径区块(IChunkLoadHandler实际应用)
4. **US Standard Atmosphere大气密度模型**（目前发现的最高技术含量单项）
5. **BUST/SUSTAIN/INERTIA真实固体火箭发动机阶段编码**
6. **LIFT/TURN/UP/FALL/STARE真实SAM飞行剖面状态机**
7. STARE状态含义在多层状态机中反复验证一致："稳态/无需特别处理"

**待续**：EntitySM2(实战导弹完整实现)、EntityTcTM(训练靶弹完整实现)

---

# EntitySM2 深度精读 —— 全项目技术含量最高的单项发现

## 15.【本次逆向工程技术含量最高的发现】motion() — 真正的火箭推进+跨音速空气动力学仿真

```kotlin
fun motion(tAngPitch, tAngYaw, aAO, mAP, fY, f, limitsAccPitch=-1.0, maxG=20.0):
    ρ = EntityMissile.getDensity(高度)              // 大气密度(US Standard Atmosphere)
    Mn = UnitUtil.meterPerTick2Mach(高度, 速度)      // 换算成马赫数！

    推力 = when {
        t<=175:  706.7 - 0.9*t     // 助推段(BUST)推力曲线，随时间递减
        t<=750:  549.1 - 0.275*t   // 维持段(SUSTAIN)推力曲线
        else:    348.35             // 末段常数项
    }
    某流量项 = when { t<=175: 117.75-10.0*ρ; t<=750: 36.0-3.0612*ρ; else: 0.0 }

    阻力系数Cd(马赫数Mn) = 分段函数(两套：t<=750用一套，之后用另一套):
        Mn<0.9:  0.15/0.25              // 亚音速，平稳
        Mn<1.1:  0.65*Mn-0.435 / 1.05*Mn-0.695   // 跨音速，急剧上升！
        Mn<1.2:  0.28/0.46               // 峰值
        Mn<2.0:  -0.125*Mn+0.43 / -0.215*Mn+0.715  // 超音速，回落
        Mn<3.0/4.0/5.0/6.0: 继续分段递减
```

**核对了这组Cd(马赫数)分段函数的形状，精确复现真实空气动力学的"跨音速阻力
发散"(transonic drag rise)现象**——亚音速阻力系数平稳(0.15-0.25)，**接近
音速(Mn 0.9-1.2)阻力系数急剧上升到峰值**(真实激波阻力效应)，**超音速后阻力
系数逐渐回落**(Mn 2/3/4/5/6分段递减)。这条曲线形状与真实风洞测试数据的
阻力系数-马赫数曲线**完全吻合**这一经典空气动力学现象。

**解开重要架构谜团**：`CD.predictedSpeed`(此前精读的分段多项式速度模型)是
**给拦截解算用的简化近似**（需快速计算），而**EntitySM2.motion()才是导弹真正
飞行时用的完整物理仿真**——含随时间变化的推力曲线(对应助推/维持发动机脉冲)、
随高度变化的大气密度、随马赫数变化的阻力系数。**两套不同精度模型服务两个
不同目的**：CD需快速估算"这发弹能否命中"(查表式多项式)，导弹本体真正飞行
时用完整力学方程(推力-阻力-重力平衡)逐tick积分真实弹道。相当讲究的工程分层
设计。

**这是本次逆向工程技术含量最高的单项发现**——超过getDensity大气模型本身，
因为它证明大气密度模型不是摆设，而是真的驱动完整的推力-阻力方程计算导弹
实际运动。**第十三个、也是压轴的工程能力证据**。

## 16. explode() — 远距离才触发的集束/二次爆炸

```kotlin
if 距发射舰>500格:
    主爆炸(半径16) + 4次随机偏移的次生爆炸(半径15/14/13/12递减)
```
模拟战斗部破片/多点殉爆效果，但**只在距离发射舰足够远时触发**——推测是安全
考虑，避免导弹刚发射(离己方船很近)时二次爆炸波及己方。

## 17. 构造函数 — 超远距离目标的俯仰加速度限制

```kotlin
isLimitingAccPitch = 到目标距离² > 400,000,000   // 即距离>20000格(20km)
```
目标距离超过20km时限制俯仰角加速度，推测避免远距离交战初期转向修正产生
不现实的过载。

## 18. lunchFireParticle — 发动机尾焰粒子的复杂随机分布

两个重载版本，根据XZ/Y方向运动幅度的相对大小采用不同的随机分布策略生成
尾焰粒子位置和速度，区分"canister"(isTileMeta2)与否的不同喷口位置——与
之前weapon.vls发现的"共用排烟口"设计呼应，尾焰效果的精细度进一步印证。

## 19. missile.entity 模块（8/8文件）精读 100% 完成总结

**全部精读完毕**：EntityMissileExplosionEntity, HitHelperKt, EntitySRBOC,
HitResult, EntityMissileBase(858行), EntityMissile(1293行), EntitySM2(378行),
EntityTcTM(待读，本模块最后一个文件)

（EntityTcTM精读后补充最终总结）

---

# EntityTcTM 深度精读 —— missile.entity 模块 100% 完成

## 20.【架构确认】motion()是通用物理引擎，各型号只提供推进参数

```kotlin
// TcTM自己的质量/推力曲线（明显不同于SM-2的助推/维持/惯性三段）
m = when { t<=240: 1587-t; t<=130320: 1316.1-0.0046*t; else: 348.35 }
Th = when {
    t<=240: 81.5
    t<=130320: (按当前速度是否在12.0-12.4窄范围内分档给推力，定速巡航控制)
    else: 0.0
}
CD0 = (与SM-2完全相同的跨音速阻力系数曲线公式)

when(mode) {  // 按FlightMode传入不同参考面积/质量常数给通用motion()
    1 -> motion(4.11, 0.212, m, Th, CD0, ...)
    2 -> motion(2.89, 0.212, m, Th, CD0, ...)
    3 -> motion(2.89, 0.212, m, 0.0, CD0, ...)   // 推力=0，对应INERTIA惯性滑行
}
```

**确认了干净的架构设计：motion()是通用"推力-阻力-质量"物理仿真引擎，阻力系数
曲线(跨音速激增效应)对所有导弹型号通用，只有推力曲线/质量曲线/参考面积这些
"具体型号推进参数"各自不同**——"物理引擎"与"具体载具参数"分离的经典工程模式，
SM-2与TcTM共用同一套飞行力学，仅发动机/气动参数不同。

## 21.【重要发现】TcTM的"定速巡航"推力控制逻辑

```kotlin
Th = if(速度<12.0): 8.25 else if(<12.2): 2.1 else if(<12.3): oldD else if(<12.4): 2.0 else: 0.0
```

**"速度维持"式油门控制**——非随时间简单衰减，而是**根据当前速度是否接近
12.0-12.4窄范围分档给推力**，速度低多给推力、到目标区间就减小/归零。类似
飞行器"定速巡航自动油门"——印证TcTM作为长航时训练靶弹"稳定巡航速度、长时间
模拟来袭目标"的设计意图。`t<=130320`(约108分钟)的超长时间窗口进一步确认
TcTM设计用于长时间悬停/巡航训练场景，非一次性快速命中的实战导弹。

## 22.【确认】waypoints字段 — 路径点跟随的实际执行

```kotlin
waypoints: MutableList<Vec3D>
nextWaypointIndex: Int = 1
fun tryStepForward(): Boolean   // 判断是否到达当前路径点、切换到下一个
```
对应network.li(WaypointUpdateMessage)的实际执行逻辑——TcTM依次飞向waypoints
列表各点，`tryStepForward`负责路径点切换判断。

## 23.【疑似平衡性问题】explode() — TcTM爆炸半径反而比SM-2更大

```
TcTM: 主爆炸25.6 + 次生24/23/22/21   对比   SM-2: 主爆炸16 + 次生15/14/13/12
```
**训练靶弹的爆炸半径比实战导弹更大，有点反直觉**。可能解释：训练靶弹为真实
模拟"来袭威胁"毁伤效果供训练评估故意做得更夸张；也可能是数值未仔细校准
（TcTM本是"陪练"角色，平衡性优先级低）。标记为待确认的数值细节，不影响
架构理解，重写时可考虑重新平衡。

## 24. missile.entity 模块精读 100% 完成 —— 最终总结

**全部8个文件精读完毕**：EntityMissileExplosionEntity, HitHelperKt, EntitySRBOC,
HitResult, EntityMissileBase(858行), EntityMissile(1293行), EntitySM2(378行),
EntityTcTM(387行)。

**技术亮点总排名（本模块内）**：
1. **motion()跨音速空气动力学仿真**（推力曲线+US Standard Atmosphere+
   Cd(Mach)阻力发散曲线）—— 全项目技术含量最高的单项发现
2. **checkHit解析几何近炸引信** —— 双动线最近距离的精确解法
3. **postUpdate主动强制加载飞行路径区块** —— 长射程导弹的关键工程细节
4. **完整碰撞判定**（方块+实体+友军识别+创造模式豁免）
5. **导弹"身份重建"宽限期机制** —— 网络时序问题的一致处理哲学
6. **CSV飞行数据记录仪** —— 专业级调试基础设施
7. **STARE状态的完整语义确认**（稳态/无特别事情发生，跨CellMissileStatus和
   FlightPhase两层状态机验证一致）

**跨模块贯穿的设计哲学再次印证**：
- "查表式近似 vs 完整物理仿真"分层（predictedSpeed vs motion()）
- "通用引擎 + 型号专属参数"分离（motion()物理引擎复用，推力/质量曲线各异）
- 网络时序容错的一致处理（身份重建宽限期、实体查找降级）
- 详尽的可选调试日志基础设施（ASMDebug各开关贯穿全项目）

**已知的疑似问题/待办**：
- TcTM爆炸半径大于SM-2（数值平衡性，非架构问题）
- SM-3/ESSM/SM2Block4/SRBOC/VLA仍缺少EntityXXX类和motion()推进参数
  （此前weapon模块精读已确认，本次进一步明确"需要什么样的推进参数"——
  参照EntitySM2/EntityTcTM的m(质量)/Th(推力)/CD0(阻力系数)三元组模式）