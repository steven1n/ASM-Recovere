# weapon 模块 — 核心/基类深度精读（第一批：10个类）

> 精读来源：ISimpleBulletWeapon, NormalGunNetwork, TileAutoWeapon,
> TileMissileLauncher, TileNavalGun, WeaponType, EntityWeaponBase,
> RenderWeaponBase, TileLauncherBase, TileLauncherNormal。

---

## 1.【确认】NormalGunNetwork ↔ ActsGunNetwork — IGunNetwork的双实现闭环

```kotlin
class NormalGunNetwork(tileGun) : IGunNetwork {
    val tileFCSBase: TileGunFCSBase? get() =
        通过uykPort→TileUYK44GunFCS，按fcsType(FCS2或SPQ9)选择对应端口
}
```
这是`IGunNetwork`接口的**正常游戏模式实现**，与acts模块的`ActsGunNetwork`(训练
模式实现)构成完整一对——之前只知道接口存在，现在两个实现都对上了。

## 2.【重大发现】TileNavalGun — 火炮的完整"开火物理"实现（703行）

```kotlin
var power: Boolean
    set(power):
        if (power && !isConnectedGunFCS()):
            this.power = false
            throw PowerCantChangeException("请连接${fcsType}!")   // 没连火控雷达不给通电
        PacketHandlerASM.sendPacketAll(PowerMessage(...))

fun func_145845_h() {  // updateEntity, 193行
    冷却计时器(gunLong)递减
    if 冷却接近完成 && 正在装填:
        播放装填音效("oto_reload"); 生成弹壳实体(makeCartridge); 装填完成
    if 客户端 && 通电: 生成冷却水粒子特效
    ...(后续开火逻辑)
}
```

**确认"必须连接火控雷达才能通电开火"约束延伸到真实火炮**——与Link11必须连
USC-42、UYQ21必须正确接线是同一套"电气互锁"哲学。真实细节丰富：**装填完成时
真的生成弹壳实体抛出**（真实OTO炮塔确实抛壳），通电时**冷却水粒子特效**
（真实自动舰炮用水冷却身管）。目前见过的"具体武器实现"里细节最丰富的一个。

## 3.【确认】GunLIId的unboxing语法——再次印证value class

```kotlin
val id: Int = this.gunLIId.unbox-impl()
```
直接对应toolStruct发现的value class name mangling，`unbox-impl()`是Kotlin
编译器为inline class生成的拆箱方法，这里被实际调用。

## 4.【重要确认，需修正之前重写代码】WeaponType只有4种"真炮"

```kotlin
enum class WeaponType { Oto76mm, Oto127mm, Mk45mod2, Mk45mod4 }
```
**解开了之前重写代码里`LaunchingItemWeaponType.kt`猜测的WeaponType枚举——原mod
实际只有4种，不是猜测的6种（CIWS/mk137/mk141不在此枚举内）。** 说明CIWS和
干扰弹/诱饵发射器走另一套机制，不通过TileNavalGun+LaunchingItemWeaponType这套
"炮"的抽象——更接近"自动点防御"，可能直接开火不经过发射项状态机。
**待办：重写代码里的WeaponType枚举需要修正为准确的4种，并确认CIWS/mk137/
mk141的真实开火机制（下一批读具体型号时验证）。**

## 5.【重要发现】TileLauncherNormal — VLS用"物品栏"存储待发射导弹

```kotlin
class TileLauncherNormal : TileLauncherBase, IInventory {  // 真的实现IInventory
    itemStack: Array<ItemStack?>   // 每个发射格对应一个物品栏格子
    fun getStackSize(MT): Int = 统计itemStack里指定型号的数量
    fun setCellItem/getCellItem: 标准物品栏读写
}
```
**确认VLS发射管本质是"隐藏的物品栏"**——每个发射格存的就是一个ItemStack
（如MissileSM2Item），用标准Minecraft IInventory接口管理。解释了为什么导弹是
**物品**——不只是GUI图标，而是真的作为物品栏条目存在VLS方块内部。

## 6.【已知反编译artifact】

`TileLauncherNormal.func_145841_b`里`for (var5 in this.itemStack.length..i)`(i=0)
——Vineflower循环resugar的已知缺陷模式，无需单独验证。

## 7. TileAutoWeapon — 自动武器(CIWS/CH/HM)的目标锁定计数器

```kotlin
data class TargetLongPair<Data: WeaponEntityData>(target: Data?, Long: Int)
```
"目标+计数器"结构，推测用于追踪"锁定这个目标已经多久了"，可能用于点防御武器的
连发/目标有效性窗口判断。

## 8. EntityWeaponBase / RenderWeaponBase — 弹药实体/渲染的标准基类

标准Minecraft实体运动学（速度设置时用atan2计算朝向，与YawPitchPair同款模式），
无特殊架构信息。

## 9. 待续（weapon剩余25个类）
- ciwsBlock1B(4类) / mk137CHLauncher(4类) / mk141HMLauncher(4类) /
  mk455inchGun(2类) / otoM127mm(4类) / vls(7类)