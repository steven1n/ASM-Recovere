# TileUYK43 系列 — 其余职能变体深度精读（第二批：6个中等体量类）

> 精读来源：PosSpeed, TileUYK43_GunFCS, TileUYK43(抽象基类), BlockUYK43,
> TileUYK43_LINK, TileUYK43_WCS。

---

## 1. PosSpeed — 印证updateGunTargetPoint的返回结构

```kotlin
data class PosSpeed(targetPosX, targetPosY, targetPosZ, speed)
```
CD笔记提到的`updateGunTargetPoint`返回"位置+速度"结构，现在确认具体字段，是
火炮提前量计算的输出载体。

## 2.【重大发现】TileUYK43基类 — "切换职能类型"需要替换整个TileEntity对象

```kotlin
open class TileUYK43 : CustomTileEntity, ICableConnectableTile {
    var mode: UYK43Type = UYK43Type.None

    fun createNewTileEntityWithMode(mode: UYK43Type, world: World): TileEntity =
        mode.createTE()   // 用UYK43Type工厂方法创建对应子类的全新实例

    fun readFromNBT(nbt):
        if 记录的mode和当前mode不一致:
            setMode(newMode); sendToLoadingPlayers(UYKModeSetMessage(this, newMode))
}
```

**解开了"玩家GUI选择UYK-43职能类型"底层发生了什么——不是简单改枚举字段，
而是`createNewTileEntityWithMode`创建全新的、对应子类型的TileEntity实例，
替换掉世界里该位置的TileEntity对象。** 因为每种UYK43Type对应的是真正不同的
Kotlin类（不同端口/字段/行为），不是同一类里的模式标志位——换类型必须换对象。
**重要架构决策点**：若重写时想用"一个类+内部状态机"代替8个子类简化设计，需
认真权衡对"运行时重新配置"功能的影响。

`getRenderBoundingBox`按方块4个旋转方向返回不同形状碰撞箱——不是简单立方体，
是"控制台/操作台"形态的不规则形状，随朝向旋转。

## 3. BlockUYK43 — 方块本体是单例object，首次放置永远是"None"型

```kotlin
object BlockUYK43 : BlockContainer(...), ICableConnectableBlock {
    fun onBlockActivated(...): 打开GuiId.UYK43界面
    fun createTileEntity(...): TileUYK43()   // 永远创建基础None型
    fun getBoundingBoxWithMeta(meta): 5种朝向对应碰撞箱(4方向+1兜底默认)
}
```
**印证首次放置的UYK-43永远是None(未配置)类型，玩家必须通过GUI手动选择配置
成哪种职能变体**——解释了TileUYK43基类需要`createNewTileEntityWithMode`
"变身"机制的必然性："先放置空壳，再配置成具体角色"的交互流程。

## 4.【重大发现】TileUYK43_LINK — Link11非单机模式需要USC-42卫星终端

```kotlin
fun setLink11Setting(mode, num):
    if mode != Single && !usc42Enabled:
        提示"USC-42未连接"，拒绝设置
    else: 委托给CD的信道占用校验逻辑
```
**符合真实装备逻辑的限制**——`Link11Mode.Single`(单机/独立)不需额外硬件，
但`Open`/`Join`(真正联网)需要**USC-42(卫星通信终端)**硬件支撑。真实历史的
准确建模：Link11历史上确实依赖高频/特高频无线电或卫星中继实现超视距通信，
"必须先连USC-42才能开非单机模式"的校验把这个真实装备约束还原进了游戏机制。

## 5.【重大发现】TileUYK43_WCS — 全项目"武器枢纽"的完整接线图

`TileUYK43_WCS`是目前见过端口最密集的类：

```
cdPort(Master→CD)                          # WCS是CD的上级(印证之前判断)
gunFcsPort(Slave,单个) / uyk44GunPort(Slave,单个)  # 互斥！只能二选一连接方式
ciwsPorts(InfinitySlavePorts)               # 无限个CIWS近防炮
harpoonMissilePorts(固定2个)                 # 鱼叉反舰导弹发射器
missileFCSPorts(固定4个)                     # 导弹火控系统
missileVLSPorts(固定2个)                     # VLS垂发系统
uyq21Ports(InfinitySlavePorts)              # 无限个显控台
wcsPort(Master→ACTS)                        # WCS是ACTS训练系统的上级
```

**doSomethingPhase里的互锁逻辑**：
```kotlin
uyk44GunPort.setAccept(!gunFcsPort.hasConnection)  // 没连GunFCS中转才允许直连UYK44GunFCS
```
**火炮火控可走两种接线方式——WCS直连UYK44炮控单元，或通过专门的
TileUYK43_GunFCS中转站间接连接，代码主动防止两条路径同时生效**——"电气互锁"
式设计，避免同一门炮被两条控制路径同时管理造成状态冲突。

**确认TileUYK43_WCS是继CD之后全项目第二繁忙的中枢节点**——统管CIWS/反舰导弹/
防空导弹/垂发系统/显控台等几乎所有"能开火的东西"。

## 6. TileUYK43_GunFCS — 独立中转站，wcsPort是Master角色

```kotlin
class TileUYK43_GunFCS : ICableUpdateTile, IGunController<TileUYK43_GunFCS> {
    wcsPort: MasterPort<GunFCS, WCS>          // GunFCS主动去连WCS(与WCS的gunFcsPort配对)
    uyk44GunPort1/2: SlavePort<TileUYK44GunFCS, GunFCS>  // 固定2个下级炮控槽位
    uyk44GunPorts: Sequence(port1, port2)
}
```
确认GunFCS作为WCS和UYK44炮控单元之间的可选中转站，固定支持2路下级连接
（非InfinitySlavePorts，与ADS/WCS的uyq21无限连接形成对比——不同设备的
容量上限设计各有取舍）。

## 7. 待续（uyk43剩余3个大文件）
- LIContainer(6.5KB), TileUYK43_SPY1D(9.8KB), GunLIController(16.6KB，最大)