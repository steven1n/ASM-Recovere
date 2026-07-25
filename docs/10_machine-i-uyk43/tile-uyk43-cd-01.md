# TileUYK43 系列 — 其余职能变体深度精读（第一批：8个小体量类）

> 精读来源：CDResult, UYK43Renderer, TileUYK43_BMD, UYK43Model, OperatingMode,
> TileUYK43_ADS, UYK43Type, TileUYK43_ACTS。TileUYK43_CD和TargetPosCreator
> 已在此前精读，本次补齐其余8个职能变体+相关支撑类。

---

## 1.【架构确认】UYK43Renderer/UYK43Model — "一个物理方块，多种逻辑Tile"的渲染证实

**只有一个UYK43Renderer，不是每个TileUYK43_*变体各自一个渲染器**——直接证实
"UYK-43是同一个物理方块外壳，通过不同Tile子类表达不同逻辑职能"的架构判断。
`UYK43Model.render()`按`tile.mode`(即UYK43Type)切换渲染细节：

```kotlin
when (tile.mode):
    None -> 不高亮(obj2部分暗色)
    SPY1 -> 只有TileUYK43_SPY1D.power为true才高亮
    else -> 默认高亮
```
推测是**方块表面的"电源指示灯"效果**——SPY1D型需真正通电才亮灯，其余型号默认
常亮的可视化设计细节。

## 2.【确认】OperatingMode — 精确的5种操作模式，isAuto的确切定义

```kotlin
enum class OperatingMode(memberID, modeName) {
    Manual, ManualTarget, HalfAuto, FullAuto, BMD
    fun isAuto() = this === FullAuto || this === HalfAuto
}
```
**`isAuto()`正是updateEntity主循环"自动模式才做自动目标分配"判断的确切依据**——
只有FullAuto/HalfAuto算"自动"，Manual/ManualTarget/BMD都不算。BMD作为独立的
第五种模式（非FullAuto子集）印证"BMD反导有独立交战逻辑"的此前判断。

## 3. TileUYK43_BMD / TileUYK43_ADS — 端口终端，逻辑薄

```kotlin
TileUYK43_BMD: 仅cdPort(连回CD)，doSomethingPhase委托给接口默认实现(几乎空)
TileUYK43_ADS: cdPort + uyq21Ports(InfinitySlavePorts连多个UYQ21显控台) + radarPort(连TileLSD)
```
**BMD变体本身几乎不含业务逻辑，只是端口终端**——真正BMD交战逻辑都在CD里
（CD通过bmdPort查询该变体是否连接来判断是否进BMD模式）。**ADS(防空系统)变体
是"雷达显示终端汇聚点"**——直接桥接LSD雷达和多个UYQ21显控台，让多个操作台
共享同一部雷达画面。

## 4.【重要发现】TileUYK43_ACTS — 解开"自建轻量世界谁来驱动"的疑问

```kotlin
val enabled: Boolean get() = tileCD != null && tileWCS != null  // 需CD和WCS都连接

override fun updateEntity() {
    super.updateEntity()
    activeActsWorld?.let {
        it.func_72835_b()   // 手动调用ActsWorld自己的tick方法之一
        it.func_72939_s()   // 手动调用另一个
    }
}
```

**解开了此前没意识到的问题——ActsWorld不是Forge标准维度，不会被游戏自动tick，
必须有人手动"推"它前进。TileUYK43_ACTS就是那个"推手"**——每次这个方块自己被
tick时，顺便手动调用它管理的ActsWorld的世界tick逻辑。印证acts模块"轻量级自建
世界"设计需要额外驱动机制，不像标准维度由Forge自动管理生命周期。

`enabled`要求CD**和**WCS都连接才算启用——说明ACTS训练模式需要"战斗指挥"和
"武器控制系统"两者协同才能真正跑起来，单独连一个不够。

## 5. UYK43Type — 完整的9种类型清单（含None基础类型）

密封类型，每个变体的`createTE()`工厂方法创建对应的TileUYK43_XXX实例：
```
ACTS, ADS, BMD, CD, GunFCS, LINK, None(基础类型，createTE返回裸TileUYK43), SPY1, WCS
```
确认完整清单为9种（8个职能变体 + None基础类型，None大概率是"尚未配置"的占位状态）。

## 6. 待续（uyk43剩余8个类）
- PosSpeed, TileUYK43_GunFCS, TileUYK43(抽象基类), BlockUYK43,
  TileUYK43_LINK, TileUYK43_WCS, LIContainer, TileUYK43_SPY1D, GunLIController