# toolStruct 模块 — 核心机制深度精读（第一批）

> 全项目耦合度最高的包（被24个包依赖，自身依赖20个包）。本批精读拦截系统
> 依赖的四大底层机制：最小二乘拟合、NaN诊断、缓冲区数据结构、协程跨tick框架。

---

## 1. Coefficients — 最小二乘多项式拟合（手写数值算法）

```
calculateByLeastSquaresMethod(maxDegree, x, y):
    从maxDegree开始尝试构造+求解正规方程，失败就自动降阶重试，直到成功或降到0阶
    calculateCoefficientsByLeastSquaresMethod(M, x, y):
        calcST:   S[k]=Σx^k（幂和）, T[k]=Σx^k·y（加权幂和）— 构造正规方程组
        insST:    组装增广矩阵
        sweepOut: 高斯-约旦消元法求解线性方程组（选主元/归一化/消元）
```

**标准最小二乘多项式拟合的正规方程解法，原作者手写实现，非调用现成库**。
`sweepOut`是经典高斯-约旦消元。

**容错设计**：矩阵奇异（主元为0）时自动降阶重试，直到成功或到0阶——保证数据点
不足以拟合高阶多项式时也能拿到可用的低阶近似，而非直接失败。**这解释了
`TargetPosCreator`调用固定degree参数却总能拿到结果的原因**：背后有此自动降阶
容错机制托底。

`calculate(x)`：多项式求值（霍纳法则的朴素版本，逐项`x^i * coef[i]`累加，
跳过系数为0的项做优化）。

## 2. NanBlocker — NaN诊断的完整闭环（"先记录、后决定"策略）

```kotlin
class NanBlocker(prefix) : Closeable {
    nans: MutableList<Pair<描述,调用栈>>
    fun nan(name, at): 只登记，不抛异常
    fun collect():
        if 有记录: 打印所有来源(Logger.fatal)
                  if ASMDebug.nanCrashEnabled: 拼接完整报告抛RuntimeException
    fun close() = collect()  // Closeable接口，配合use{}自动触发收集

    companion: Double/Float/Vec3D.nanBlocking(name, blocker) 扩展函数
        检测到NaN就登记，但仍返回原值——不阻断当前计算
}
```

**"先记录、后决定"的诊断策略**：计算过程中不中断（`nanBlocking`扩展函数照常
返回值，哪怕是NaN），作用域结束时（`close()`触发`collect()`）才汇总检查。
生产环境（`nanCrashEnabled=false`）只打日志不崩溃，调试模式才真正抛异常方便
定位。相当成熟的可观测性设计。

## 3. LateInitArray — 带初始化校验的定长数组包装

```kotlin
class LateInitArray<T>(size) {
    array: Array<Any?>
    get(index): 位置为null则抛"未初始化"异常，否则强转返回
    isInited(index): 检查是否已赋值
    iterator(): 遍历前检查"全部初始化"，否则直接抛异常
}
```

这是`ServerRadarEntityData`历史缓冲区(`posBuff`)的底层结构——**"分阶段填充"的
数组包装器**，未填满时提前访问立刻报错，而非返回垃圾值。对"刚开始追踪目标，
缓冲区还没攒够数据"场景友好：宁可显式抛异常，也不用未初始化脏数据做多项式
拟合（那样算出的轨迹会错但不报错，更难排查）。

## 4.【确认】TickRunnerImpl + TickRunnerKt — Kotlin协程手写的跨tick异步框架

```kotlin
class TickRunnerImpl(block) : ITickRunner, Continuation<Unit> {
    state: State(Ready/Yield/Running/End)
    fun doTick(): Boolean         // 每游戏tick调用一次，推进协程状态机一步
    suspend fun yield()           // 让出控制权，等下次doTick继续
    suspend fun waitTicks(count)  // 循环yield count次
}
suspend fun ITickRunner.yieldTicks(count)  // waitTicks的扩展函数版本
```

**彻底证实此前多次提及的猜测**——`TickRunnerImpl`用Kotlin协程原生机制
（`Continuation`+`suspend`）手写了"跨tick异步等待"框架。`doTick()`每tick调用
推进协程一步；`waitTicks(n)`让业务代码能用近似同步的写法表达"暂停n个tick再
继续"，无需手写复杂状态机。**这是`MissileLaunchingItem.serverTick`能优雅表达
"发射→延迟若干tick→进下一阶段"的底层基础设施**。反编译器对协程状态机内部字节码
基本放弃（`<unrepresentable>`），但外部API语义完全清楚。

## 5. 拦截系统底层机制拼图 —— 现已完整

```
探测: ServerRadarEntityData的自适应缓冲区(LateInitArray存储) 记录历史轨迹
  ↓
拟合: Coefficients.calculateByLeastSquaresMethod (手写高斯消元，自动降阶容错)
  ↓
预测: TargetPosCreator 用拟合系数外推未来位置(主轴降维技巧)
  ↓
解算: calcTimeToCollision / canHitTargetEntityByMissileWhenLaunch (数值积分)
  ↓
异步流程: TickRunnerImpl (协程) 支撑跨tick的发射/等待/阶段转换
  ↓
数值防御: NanBlocker 贯穿全程记录/阻断异常值
```

**至此，整个拦截系统从"数据结构"到"数值算法"到"异步流程控制"到"异常防御"
的全部底层机制都已确认，且均为原作者手写实现（非调用现成库），工程质量扎实。**

## 6. 待读（toolStruct剩余，按优先级）
- `MissileLaunchingItem`(11.4KB) / `MissileUpdateItem`(3.8KB) — CD发射管理数据结构
- `GunLaunchingItem`(7.2KB) / `MissileLaunchingItemViewOfGunLI`(8.6KB) — 统一状态机载体
- `NormalNetworkData`(11.7KB) / `KotlinUtil`(5.3KB) — 网络同步与通用工具

---

# 第二批：CD发射管理系统的三层数据结构（悬案解开）

## 7. MissileLaunchingItem / MissileUpdateItem / MissileQueItem —— 三者职责区分

```kotlin
class MissileLaunchingItem : Serializable, Cloneable, ILaunchingItemGuiInfo<MissileId> {
    missileId: MissileId
    phase: MissileLaunchItemPhase   // Add→Standby→Launching→Launched→Flying→hit/destroyed/Lost/Hidden
    target: MissileTarget           // 打哪(实体或坐标)
    missile: EntityMissile?         // 关联的实际导弹实体(飞行中才有)
}
```
**"发射意图"层面的抽象**——代表"玩家/系统决定用某枚导弹打某目标"这件事的完整
生命周期，不管这枚导弹是否真的在飞。GUI显示、玩家操作、状态机流转围绕它。

```kotlin
class MissileUpdateItem(missile: EntityMissile, targetPos: Vec3D) : Comparable<MissileUpdateItem> {
    targetPos: Vec3D
    interval: Int = 50           // 更新间隔(呼应calcTimeToCollision的近距离提频)
    timeToCollision: Int         // calcTimeToCollision算出的结果直接存这里！
    speedAtCollision: Double
    yLessThanMinus400At: Long    // 呼应"钻地检测"猜测
    compareTo: 按timeToCollision排序
}
```
**这才是`calcTimeToCollision`真正操作的对象**——只在导弹**已发射、正在飞行**时
才存在，专门维护"飞行中导弹距目标还有多久"的物理计算状态，实现`Comparable`
（按碰撞时间排序，推测用于决定"优先处理最紧急的拦截计算"）。

`MissileQueItem`（本批未直接读到，据CD字段推断）：应是更轻量的"待处理队列
条目"（可能只含missileId+操作类型），用于CD每tick分批调度发射/移除请求，
不需要`MissileLaunchingItem`/`MissileUpdateItem`那么重的状态。

**三者关系**：
```
MissileLaunchingItem  (交战意图，跨全生命周期，玩家/GUI层面)
        │ 发射后关联
        ▼
MissileUpdateItem     (飞行物理状态，仅Flying阶段存在，供calcTimeToCollision使用)

MissileQueItem        (待处理队列条目，CD每tick分批调度的轻量凭证)
```

## 8. GunLaunchingItem — 火炮版"发射项"，与Missile版镜像对称

对比两者：方法集合几乎完全一致（`setWorldSwap`/`isTracking`/`serverTick`/
`readData`/`writeData`/`clone`/`hashCode`/`equals`），仅字段和阶段枚举不同
（`GunLaunchItemPhase` vs `MissileLaunchItemPhase`）。**印证enums模块发现的
"导弹/火炮统一状态机抽象"**——两者是并行设计的镜像结构，原作者先设计好一套
模式再复制实现给两种武器，而非真正共享同一基类（`LaunchingItemWeaponType`
统一的只是"武器类型标签"，`LaunchingItem`本身是两条平行的类层次）。

## 9. setWorldSwap 的一致性校验模式（严谨的工程态度）

两者的`setWorldSwap`都有几乎一样的"校验新旧目标是否一致"逻辑——**客户端/服务端
数据同步时的防御性校验**：从服务端数据重新构造LaunchingItem时（推测是"世界切换"
或"数据刷新"场景），检查新旧target是否一致，不一致直接抛异常崩溃。**宁可崩溃
也不允许悄悄的状态不一致**，是相当严谨的工程态度。

## 10.【第四处协程证据】serverTick 的"推荐开火"周期检查

```kotlin
serverTick(cd):
    if (待机 && 目标是敌方且雷达可见):
        checkRecommendFireTickRunner.getOrInit(TickRunner{...}).doTick()
        // 协程实现"周期性检查是否推荐开火"
    else:
        checkRecommendFireTickRunner.reset(); isRecommendingFire = false
```
`checkRecommendFireTickRunner`是懒加载协程任务，仅满足条件时初始化并驱动，
不满足则重置。`getOrInit`+`reset`模式是"条件性周期任务"的优雅实现。这是第四处
协程使用证据（此前：Vec3IRange遍历、PortsContainer.Walker、TickRunnerImpl本身）。

## 11. 待读（toolStruct剩余）
- `MissileLaunchingItemViewOfGunLI`(8.6KB) — 名字暗示"从火炮视角看导弹发射项"的
  适配器，具体用途待确认
- `NormalNetworkData`(11.7KB) / `KotlinUtil`(5.3KB)