# weapon.ciwsBlock1B — 全自动点防御武器架构确认（4/4类）

> 精读来源：BlockCIWSBlock1B, CIWSBlock1BModel, CIWSBlock1BRenderer, TileCIWSBlock1B。
> 关键发现：CIWS走完全独立于TileNavalGun的架构，解释了WeaponType为何只有4种。

---

## 1.【核心架构确认】CIWS是完全自主的点防御系统，不经过发射项状态机

```kotlin
class TileCIWSBlock1B : TileAutoWeapon, IPowerControlledByUser, ISimpleBulletWeapon {
    // 注意：继承TileAutoWeapon，不是TileNavalGun！

    fun func_145845_h() {  // updateEntity
        if 通电 && 弹药>=3:
            targetLongPair = EntityRadar.INSTANCE.autoWeaponRadar(   // 直接调用雷达主引擎！
                this, 俯仰范围(-25°~85°), 55.0, 27, 偏航范围, updateCnt>=5, 世界所有已加载实体
            )
        else: 清空目标，炮管回正

        if 有目标 && 弹药>=3:
            播放开火音效(开始/循环/停止三种状态)
            连发3颗子弹(EntityBulletCIWS)，firstUpdate(3)/(2)/(1)错开初始tick模拟连发散布
            弹药-3; sendToLoadingPlayers(GunMessage)
    }
}
```

**证实WeaponType只有4种"真炮"的原因**——CIWS架构完全不同：**直接调用
`EntityRadar.autoWeaponRadar`**（雷达主引擎里专门给自动武器用的目标获取函数），
自主扫描世界所有已加载实体找目标，**不经过GunLIController/LaunchingItemWeaponType
那套"发射项分配-手动瞄准-开火"流程**。这是纯自主点防御系统——通电+有弹药+
雷达可见目标即自动开火，无需玩家/CD做"分配"决策。

**"3发点射"完全符合真实密集阵近防炮(CIWS)的射击特性**——真实CIWS是高射速
连发点射非持续扫射，`firstUpdate(3)/(2)/(1)`错开三颗子弹初始状态模拟"连发
散布"效果，细节讲究。

**新确认的EntityRadar方法**：`autoWeaponRadar`——专门服务自动武器（CIWS等）的
目标获取函数，是EntityRadar(830行)里此前因篇幅限制未覆盖的部分，通过CIWS的
调用点确认其存在和用途。这是全项目"通用雷达引擎"服务多种消费者（CD/LSD/
自动武器）的又一例证。

## 2. 装填机制：右键物品加弹

```kotlin
// BlockCIWSBlock1B.onBlockActivated:
if 玩家手持物品: ret = tile.addBullet(手持物品)
显示聊天提示: "CIWS remaining bullet: X"
```
简单的右键装填交互，配合聊天提示显示剩余弹药数。

## 3. 待续（weapon剩余21个类）
- mk137CHLauncher(4类) / mk141HMLauncher(4类) / mk455inchGun(2类) /
  otoM127mm(4类) / vls(7类)

**优先验证方向**：mk137(干扰弹)/mk141(诱饵)大概率与CIWS同架构（继承
TileAutoWeapon或类似的自主武器基类），验证后可确认"自主点防御类"武器的
完整清单。