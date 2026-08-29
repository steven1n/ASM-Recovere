# toolStruct 模块 — 接口契约全景图（第一批：19个接口/标记类）

> 精读来源：IASMNetworkData, IChunkLoadHandler, IDataReceiveWithADS,
> IEntityRadarAccess, IFriendIdentification, IGun, IParallelModelLoad,
> IPitchRange, IPower, IPowerControlledByUser, IPowerGrayOut, ISeat,
> ITickRunner, IYawRange, RadarViewer, NextOp, State, UNINITIALIZED,
> ResettableLateinitVariable。这批体量小(多为纯接口声明)，一次性覆盖。

---

## 1. "能力"标记接口清单——面向接口的组合式设计

```kotlin
interface IChunkLoadHandler { fun chunkLoaderInit(ticket: Ticket?) }        // 区块强制加载能力
interface IFriendIdentification { fun isFriend(entity: Entity): Boolean }   // 敌我识别(CD实现)
interface IGun { fun fire() }                                                // 能开火的武器
interface IParallelModelLoad { fun loadModel() }                            // 并行模型加载(35个实现类)
interface IPower                                                             // 电源本体标记
interface IPowerControlledByUser {                                          // 用户可控电源
    open fun canChangePower(): Boolean = true
    var powerName: String
    var powerCategory: PowerCategory
}
interface IPowerGrayOut                            // 推测：电源关闭时对应UI置灰
interface ISeat { fun setSeat(id: Int, seat: EntitySeat) }                  // 座位分配(多人协作)
interface ITickRunner {                            // TickRunnerImpl实现的接口
    fun doTick(): Boolean
    suspend fun yield()
}
interface IDataReceiveWithADS                      // 能接收ADS(防空系统)数据
interface IEntityRadarAccess                       // 雷达访问入口(ServerEntityRadarAccess实现)
interface IASMNetworkData                          // NormalNetworkData/ActsNetworkData共同实现
interface IPitchRange / IYawRange                  // 俯仰角/偏航角范围限制(炮塔/雷达转动限位)
```

**这份清单相当于给整个mod的"能力矩阵"做了索引**——任何设备实现对应接口即自动
获得某种标准能力（能开火、能被强制加载区块、能被用户控制电源等）。是典型的
**面向接口的组合式设计**，而非深继承层级，良好的软件工程实践。

## 2.【悬案解开】ResettableLateinitVariable — checkRecommendFireTickRunner的真身

```kotlin
class ResettableLateinitVariable<T> {
    private var _value: Any? = UNINITIALIZED.INSTANCE   // 哨兵对象表示"尚未初始化"

    fun get(): Any? = if (_value === UNINITIALIZED.INSTANCE) null else _value
    fun getOrInit(value: T): T {
        if (_value === UNINITIALIZED.INSTANCE) _value = value
        return _value as T
    }
    fun reset() { _value = UNINITIALIZED.INSTANCE }
}
```

**这就是`MissileLaunchingItem.serverTick`里
`checkRecommendFireTickRunner.getOrInit(TickRunner{...}).doTick()`背后的真身！**
`UNINITIALIZED`是专门的哨兵单例(`object UNINITIALIZED`)，用于区分"字段真的没
赋值过"和"字段被赋值成null"两种情况（比普通可空类型`var x: T? = null`更严格，
因为null本身也可能是合法值）。**通用的"懒加载+可重置"工具容器**，用途正是
CD里"条件满足时才初始化协程任务，不满足就重置"的模式。推测toolStruct里其他
地方也复用了这个容器，不止TickRunner一处。

## 3. NextOp — 双向遍历抽象，呼应ComplexServerRadarEntityData.checkIsSpited

```kotlin
sealed class NextOp {
    fun has(i: ListIterator<*>): Boolean   // 按Next/Previous决定调用hasNext()还是hasPrevious()
    fun <T> get(i: ListIterator<T>): T      // 同理调用next()还是previous()
}
```
**这正是`checkIsSpited`（编队分裂检测BFS/DFS算法）里"双向遍历列表结构"的实现
基础！** 把"向前走"和"向后走"两种遍历方向抽象成同一套接口调用，让上层算法
不用写两套几乎相同的循环逻辑（一套hasNext/next，一套hasPrevious/previous），
统一调用`nextOp.has(iterator)`/`nextOp.get(iterator)`，由nextOp参数决定实际
方向。策略模式的精巧微型应用。

## 4. State / UNINITIALIZED — 标记/哨兵类型

`State`推测是`TickRunnerImpl`的状态枚举(Ready/Yield/Running/End)；
`UNINITIALIZED`即上文的哨兵单例。

## 5. 待续（toolStruct剩余约27个类）
- 基础工具：ASMRandom, AngleRange(Kt), ArraysKt, BuffersKt, CMath, InlineTypesKt,
  MutableIterableKt
- IO相关：InputFile, OutputFile
- 数据类：CustomTileEntity, EntityBasicInfo, Link11Mode, VlsModuleCell,
  WeaponEntity(Data), WeaponRadarEntityData, YawPitchPair
- GUI辅助：GLTool, SmallGuiButton, UnicodeFontRenderer, UnicodeGuiButton, Tool
- 发射项相关：MissileLaunchingItemTcTM, MissileLaunchingItemViewOfGunLI
- 网络数据：NormalNetworkData, KotlinUtil