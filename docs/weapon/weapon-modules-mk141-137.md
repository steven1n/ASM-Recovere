# weapon.mk137CHLauncher + mk141HMLauncher — "迷你VLS"家族（8/8类）

> 精读来源：BlockCHLauncher, CHLauncherModel, CHLauncherRenderer, TileCHLauncher,
> BlockHMLauncher, HMLauncherModel, HMLauncherRenderer, TileHMLauncher。
> 重要发现：推翻了"CIWS/mk137/mk141同架构"的初始猜测。

---

## 1.【架构修正】mk137/mk141都是"迷你VLS"，不是CIWS式自主武器

```kotlin
class TileCHLauncher : TileLauncherNormal(6), IInventory  // 继承VLS同款基类！
class TileHMLauncher : TileLauncherNormal(6), ICableUpdateTile, IInventory  // 同上
```
**两者都继承`TileLauncherNormal`（VLS家族基类），使用同一套`mqiLaunchSer`
发射项队列机制，不是CIWS那种`TileAutoWeapon`+`autoWeaponRadar`的全自动模式。**

## 2. mk137（干扰弹发射器）— 简化的自卫反制机制

```kotlin
// BlockCHLauncher.onBlockActivated:
fun 玩家右键(...):
    tile.mqiLaunchSer(TileUYK43_CD(world), MissileId(1), 随机数量(rand.nextInt(5)+1))
```
**玩家右键直接触发发射，且当场构造一个临时的`TileUYK43_CD(world)`实例**（不是
查询真实连接的CD）——看起来是简化处理：干扰弹作为自卫式反制手段，不需要真正
走"CD分配目标"流程，右键即"立刻撒一把干扰弹"，数量随机(1-5发)模拟真实布撒
数量的不确定性。**待验证**：这个临时CD实例的具体作用（可能只是满足方法签名
要求的占位参数）。

## 3. mk141（鱼叉反舰导弹发射器）— 正式接入UYK44→WCS→CD指挥链

```kotlin
class TileHMLauncher {
    uykPort: MasterPort<TileHMLauncher, TileUYK44HarpoonMissile>  // 正式连上uyk44
    launcherTimer: Int   // 冷却计时器
    fun canLaunchTime() = launcherTimer <= 0
    fun mqiLaunchSer(...)  // 同样是VLS式发射机制
}
```
**真正走完整指挥链的反舰导弹发射器**——通过uykPort正式连接
`TileUYK44HarpoonMissile`（印证uyk44模块精读时"HarpoonMissile连到WCS"的链路），
有正规冷却计时器，发射机制与VLS完全一致。

## 4. 三种武器架构定性汇总（截至目前）

| 武器 | 基类 | 目标获取方式 | 指挥链接入程度 |
|---|---|---|---|
| CIWS(Block1B) | TileAutoWeapon | 直接调用EntityRadar.autoWeaponRadar | 完全自主，不经CD |
| mk137(干扰弹) | TileLauncherNormal | 玩家右键直接触发 | 简化/绕过，临时CD实例 |
| mk141(鱼叉导弹) | TileLauncherNormal | mqiLaunchSer队列机制 | 完整接入UYK44→WCS→CD |
| TileNavalGun(炮) | TileAutoWeapon | GunLIController分配+手动瞄准 | 完整接入FCS→WCS/GunFCS→CD |

**待验证**：mk455inchGun/otoM127mm是否都走TileNavalGun路径（预期是，因为它们
都在WeaponType的4种"真炮"里）；vls家族的具体发射流程细节。

## 5. 待续（weapon剩余13个类）
- mk455inchGun(2类) / otoM127mm(4类) / vls(7类)