# machineI.uyk44 模块 — 完整精读（16/16类，一次性覆盖）

> 精读来源：BlockUYK44, IGunController, JavaHocks, TileSimpleUYK44, TileUYK44,
> TileUYK44CIWS, TileUYK44DataLINK11, TileUYK44GunFCS, TileUYK44HarpoonMissile,
> TileUYK44MissileFCS, TileUYK44MissileVLS, TileUYK44SatelliteTR,
> TileUYK44SurfaceRadar, UYK44Model, UYK44Renderer, UYK44Type。

---

## 1.【架构确认】三层等级结构：WCS → UYK44变体 → 真实武器硬件

```
TileUYK43_WCS(第二层，武器枢纽)
    │ Master
    ▼ Slave
TileUYK44CIWS/HarpoonMissile/MissileFCS/MissileVLS(第三层，"薄壳中转站")
    │ Master
    ▼ Slave
TileCIWSBlock1B/TileHMLauncher/TileSPG62/TileVLS(真实武器硬件)
```

**确认三层指挥链**——不是CD直接连武器，而是CD→WCS→UYK44中转→具体武器逐层传递。
每个UYK44变体几乎是同一模板复制：一个SlavePort连真实设备，一个MasterPort连
上级，initEntity/func_145843_s注册解注册tick更新，doSomethingPhase大多**直接
委托接口默认实现(几乎空)**。

## 2.【重要区分】"传感器类"和"武器类"变体走不同上级

```
走向WCS(武器相关): CIWS, HarpoonMissile, MissileFCS, MissileVLS
走向CD/LINK(传感器/数据相关): SatelliteTR(→CD)、SurfaceRadar(→CD)、DataLINK11(→TileUYK43_LINK)
```
**印证CD管"感知"、WCS管"打击"的职责分工**——雷达/卫星/数据链等"信息类"设备
直接向CD汇报，武器类设备通过WCS统一调度。清晰的架构分层。

## 3.【最复杂的例外】TileUYK44GunFCS — 三头对接的火控中枢，含互斥逻辑

```kotlin
class TileUYK44GunFCS : ICableUpdateTile {
    gunPort: SlavePort<TileNavalGun, ...>       // 连真实火炮
    fcsPort: MasterPort<..., TileFCS2>          // 连FCS-2火控雷达
    spqPort: MasterPort<..., TileSPQ9>          // 连SPQ-9火控雷达
    controllerPort: ControllerPort<*>           // 泛型端口，连WCS或TileUYK43_GunFCS

    doSomethingPhase():
        根据连接的炮的FCSType，只允许fcsPort或spqPort二选一接受连接(互斥)
}
```
**本批唯一有实际业务逻辑的类**——判断连接火炮需要哪种火控雷达(FCS-2或SPQ-9)，
互斥开放对应端口。与TileUYK43_WCS的"GunFCS中转 vs 直连"互斥逻辑同属"电气互锁"
设计哲学的延续。

## 4.【有趣的跨语言细节】JavaHocks.java — 用Java绕过Kotlin泛型限制

```java
public class JavaHocks {
    public static TileUYK44GunFCS.ControllerPort<?> controllerPort(TileUYK44GunFCS me, List<Class<?>> slaveTypes)
}
```
全项目少数几个纯Java辅助类之一，专门构造Kotlin写起来别扭的复杂泛型类型
（`ControllerPort<Slave extends TileEntity & ICableUpdateTile & IGunController<Slave>>`
——多重类型边界约束）。**原作者遇到Kotlin泛型语法表达力不够时，切回Java写
桥接代码**——务实的工程决策，重写时若遇到类似泛型边界表达问题可考虑同样策略。

## 5. TileSimpleUYK44 / TileUYK44基类 — 与uyk43同款的"None占位态"模式

```kotlin
class TileSimpleUYK44(type: UYK44Type) : TileUYK44(type)
abstract class TileUYK44 : CustomTileEntity, ICableConnectableTile {
    @Deprecated(level = ERROR) private var _mode: UYK44Type   // 禁止直接访问
}
```
`TileSimpleUYK44`对应`UYK44Type.None`的占位实现，与BlockUYK43首次放置永远是
None型的模式一致。`_mode`字段显式标记`@Deprecated(level=ERROR)`——**编译期
强制手段，确保外部代码只能通过封装的getter/setter访问mode，不能绕过检查直接
改字段**，值得学习的防御性编程细节。

## 6. UYK44Renderer/Model — 与UYK43同款的"一个物理方块多种逻辑Tile"渲染模式

只有一个UYK44Renderer服务全部UYK44变体，与uyk43模块的UYK43Renderer设计完全
一致，再次确认这套"单一渲染器+按类型切换细节"是全项目UYK系列的统一设计模式。

## 7. UYK44Type — 8个确认的职能变体（+推测的None基础态）

密封类型：CIWS, DataLINK11, GunFCS, HarpoonMissile, MissileFCS, MissileVLS,
SatelliteTR, SurfaceRadar（8个，配合TileSimpleUYK44推测还有None基础态，
与UYK43Type的9种模式一致）。

## 8. machineI.uyk44 模块精读 100% 完成总结

**全部16个类精读完毕。** 与uyk43对比：uyk44整体是"更薄的中转层"，大多数变体
不含实际业务逻辑（doSomethingPhase委托默认实现），核心逻辑集中在两处：
1. TileUYK44GunFCS的火控雷达类型互斥判断
2. 各变体的端口拓扑本身（体现三层指挥链架构）

**技术亮点**：JavaHocks.java展示了"Kotlin泛型表达力不足时切回Java写桥接代码"
的务实工程决策，是一个值得记住的跨语言互操作技巧。