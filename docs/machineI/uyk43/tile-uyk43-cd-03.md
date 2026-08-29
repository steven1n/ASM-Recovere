# TileUYK43 系列 — 大文件精读与模块收官（第三批：LIContainer, TileUYK43_SPY1D, GunLIController）

> uyk43模块最后3个文件（含全模块最大文件GunLIController），读完后
> machineI.uyk43模块100%完成（18/18类，含此前已精读的TileUYK43_CD和TargetPosCreator）。

---

## 1.【重要确认】LIContainer — 通用发射项容器，`32`限制的真身

```kotlin
class LIContainer<LaunchingItem, ItemId>(itemId: (Any) -> Any, liName: String) {
    _onAdd/_onRemove/_onReplace: Subject   // 又一处观察者模式(与ServerEntityRadarAccess同款)
    defaultLimit = 32                       // 发射项数量上限！
    liIndexByMissileId: MutableMap          // 名字虽是"byMissileId"实为通用索引(历史命名残留)
}
```

**`defaultLimit = 32`确认了`CDResult.WCSFull`（"武器控制系统已满"）的具体触发
阈值**——一个CD最多同时管理32个发射项（不分导弹或火炮，因为LIContainer是泛型
的，`itemId`这个lambda参数让它能同时服务两种ID类型）。这也是
`MissileLaunchingItemViewOfGunLI`适配器机制真正落地的地方——同一个
`LIContainer<MissileLaunchingItem,?>`能同时装下真导弹发射项和"伪装成导弹"的
火炮发射项。

`getStackTrace`里专门检查"调用方是不是TileUYK43_CD的某个方法"的诊断逻辑，
是精巧的调试辅助——出错时能更准确报告"这是CD哪个方法触发的"。

## 2.【重大发现】TileUYK43_SPY1D.canSeeEntityAt — 真实的"雷达地平线"物理公式

```kotlin
fun canSeeEntityAt(pos, entity, maxMaxlongSPY = 450000.0): Boolean {
    ...
    maxlongSPY = (sqrt(雷达高度-62) + sqrt(目标高度-62)) * 4120   // 关键公式！
    if (maxlongSPY > maxMaxlongSPY) maxlongSPY = maxMaxlongSPY
    entlong = 到目标实际距离
    if (entlong <= maxlongSPY): 做直线遮挡检测(raycast)确认视线通畅
}
```

**这个探测距离公式`(√(h1-62)+√(h2-62))×常数`就是真实的雷达地平线(radar horizon)
公式！** 真实雷达因地球曲率限制，探测距离与"雷达天线高度平方根"和"目标高度
平方根"之和成正比（经典公式`d≈k·(√h1+√h2)`）。`62`对应Minecraft海平面高度。
**原作者把"雷达越高看得越远、目标飞得越高越早被发现"的真实雷达物理原理，用
数学上正确的公式建模进游戏**，而非简单画固定半径圆。**第十个体现原作者工程
能力扎实的证据**，也是"物理精度"维度上目前最讲究的一个。

方位角检测：先判断目标方位落在哪个雷达面的90度扇区，该面（或对面阵）必须真的
连接且开机，再检查是否被地形遮挡——完整还原真实4面阵雷达"每面覆盖约90度，
四面组合覆盖全向"的探测原理。

**设计差异（非bug）**：`isOnRadar()`要求**全部4个**连接的雷达面都开机才算
"整体工作"(AND逻辑)，而acts模块的`ActsUYK43_SPY1D`（训练场景影子代理）是
**任意一个面开机**就算工作(OR逻辑)。真实场景更严格、训练模拟场景更宽松的
合理设计差异——训练时不需严格模拟"全部4面都要通电"的细节。

`checkWCS`机制：周期性校验与WCS的连接链路，若连接过期则自动断电并清空
`tileUYK43CD`引用，是"连接健康检查/超时保护"机制。

## 3.【核心机制】GunLIController — CD的火炮管理调度中枢（全模块最大文件）

### 3.1 add/remove/update — 增量同步的"脏标记"缓冲区

```kotlin
class GunLIController(tileuyk43Cd) {
    add/remove/update: MutableSet<GunLIId>   // 本tick变更缓冲
    container: LIContainer<GunLaunchingItem, GunLIId>

    fun update(shareRequestedEPMP):
        if add非空: 打包GunLaunchingItemUpdateToCliMessage(mode=Add)发给订阅玩家
        if update非空: 同上(mode=Update)
        if remove非空: 同上(mode=Del)
        清空三个缓冲区
}
```
**这正是network.gunLi增量同步在源头的具体实现**——tick过程中先记到add/remove/
update集合，再统一打包成网络消息发给"请求共享数据的玩家"。构造函数为
LIContainer注册的onAdd/onRemove/onReplace监听器，即是往这三个集合塞条目之处。

### 3.2【核心机制】fireOfCan — 真正的"发射项→实体炮塔"绑定逻辑

```kotlin
fun fireOfCan(filter = { true }): Boolean {
    for (li in 所有发射项.filter(filter)):
        when (li.phase):
            阶段1(推测StandBy附近):
                寻找匹配武器类型、已通电、ManualTarget模式、当前空闲的TileNavalGun
                找到就绑定(gunx.setGunLIId)，调用li.fired(gunx)推进状态
            阶段2(已绑定): 直接用li.gun(tileuyk43Cd)取回已绑定炮塔，调用li.fired(gunx)
            其余阶段: 不处理
}
```
**这是发射项状态机真正"落地"到具体炮塔硬件的地方**——`fireOfCan`遍历所有待
处理发射项，为每个找一门"空闲、通电、手动瞄准模式"的炮，绑定两者，触发实际
开火。之前只知道GunLaunchItemPhase有状态转换，现在清楚了"谁负责把抽象发射项
和具体炮联系起来"。

### 3.3【架构确认】munualFire — network.gunLi的GunManualFireLaunchMessage服务端真身

```kotlin
fun munualFire(gunLIId, player): GunLIId? {
    if 发射项.phase == Ready: 绑定炮塔，manualReady(player, gun)  // 记录该玩家占用该炮
    else if phase在Fire之前: 找空闲炮，绑定+manualReady(player, gun)
    else: 返回null(不允许)
}
```
这是"人工瞄准手动开火"多人协作机制的**服务端真正实现**——负责真正校验"这门炮
现在空不空、能不能被这个玩家占用"，而不只是网络层的权限传递。

### 3.4【线索闭环】serverTick — 每tick驱动所有发射项状态机(含协程)

```kotlin
fun serverTick(tileuyk43Cd) { for (li in 所有发射项): li.serverTick(tileuyk43Cd) }
```
**驱动toolStruct发现的checkRecommendFireTickRunner（协程"周期性检查是否推荐
开火"）的入口**。完整链路：CD每tick调用GunLIController.serverTick → 逐个调用
GunLaunchingItem.serverTick → 内部驱动协程任务判断是否该推荐开火。

## 4. machineI.uyk43 模块精读 100% 完成总结

**全部18个类精读完毕**：BlockUYK43, CDResult, GunLIController, LIContainer,
OperatingMode, PosSpeed, TargetPosCreator(此前), TileUYK43, TileUYK43_ACTS,
TileUYK43_ADS, TileUYK43_BMD, TileUYK43_CD(此前), TileUYK43_GunFCS,
TileUYK43_LINK, TileUYK43_SPY1D, TileUYK43_WCS, UYK43Model, UYK43Renderer,
UYK43Type。

**核心架构总结**：
1. UYK-43是"一个物理方块+9种逻辑Tile子类"（8职能变体+None基础态），切换类型
   需要真正替换TileEntity对象（非简单改字段）
2. 完整端口接线图：CD(核心)↔SPY1D(雷达)/BMD/ACTS/LINK(数据链)/ADS(防空显示)，
   WCS(第二繁忙节点，武器枢纽)↔CIWS/反舰导弹/防空导弹/VLS/显控台/GunFCS(互锁)
3. Link11非单机模式需USC-42卫星终端支撑（真实装备约束建模）
4. SPY-1D探测公式使用真实雷达地平线物理公式（√h1+√h2）
5. `LIContainer`的32上限确认了WCSFull的触发阈值，是导弹/火炮统一存储的
   泛型容器（配合MissileLaunchingItemViewOfGunLI适配器）
6. `GunLIController`完整还原"分配→绑定炮塔→开火→驱动状态机→同步客户端"全流程

**待重建时留意**：createNewTileEntityWithMode的对象替换机制是重写时的关键
设计决策点——若想简化为单类+状态字段，需要重新设计"运行时切换职能"的实现方式。