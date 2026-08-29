# Enums 模块 — 深度精读（第一批，19/33类）

> 精读来源：ActsMode, CanisterType(+6子类型), GunLaunchItemPhase, LaunchableMissileType,
> LauncherType, LaunchingItemWeapon(Type/Missile), MissileLaunchItemPhase,
> MissileLaunchSyncAuto/Manual, MissileType, MissileTypeESSM, MissileTypeKt。
> 剩余约14类待第二批。

---

## 1.【核心发现】状态机"前向引用"限制的反射workaround

`GunLaunchItemPhase` 和 `MissileLaunchItemPhase` 都用同一个精巧模式：

```kotlin
enum class MissileLaunchItemPhase(memberID, guiString, color, nexts: () -> Set<Phase>) {
    Add, Standby, Launching, Launched, Flying, destroyed, hit, Hidden, Lost,
    GunStandBy, GunFire, GunHit, GunLost, GunHidden, GunManualFire, GunManualReady;

    val nextPhases: Set<Phase>
    init { nextPhases = emptySet() }        // 构造时占位（空集合）

    static {                                 // 类加载完所有常量后执行
        反射拿到 "nextPhases" 私有字段, setAccessible(true)
        for (e in values()): e.nextPhases = e.nexts()   // 反射强行赋值真实后继状态集合
    }
}
```

**这是Kotlin枚举"不能在构造时引用兄弟常量"限制的经典workaround**：`Standby`的
"下一阶段"包含`Launching`，但构造阶段Kotlin不允许直接引用其他还未完全初始化的枚举常量。
解法：每个常量先存一个返回集合的**lambda**(`nexts`)而非集合本身，等全部常量构造完毕后，
在`companion object`的初始化块里**用反射**把每个常量的`nextPhases`字段强行赋值为
`nexts()`的真实结果。Vineflower对此模式专门标注了警告
`"$VF: Failed to inline enum fields"`，说明这是编译器/反编译器都认为"非常规"的写法，
但技术上是合理且常见的Kotlin workaround，非bug。

## 2.【核心发现】导弹与火炮共用统一的"发射项"状态机抽象

`MissileLaunchItemPhase`（尽管名字叫Missile，实际同时包含两类阶段）：
```
导弹阶段: Add, Standby, Launching, Launched, Flying, destroyed, hit, Hidden, Lost
火炮阶段: GunStandBy, GunFire, GunHit, GunLost, GunHidden, GunManualFire, GunManualReady
```

配合 `LaunchingItemWeaponType`（sealed class，两个实现）：
```kotlin
sealed class LaunchingItemWeaponType : IColoredText {
    abstract fun canUseFor(launchingItem: MissileLaunchingItem): Boolean
    abstract val memberID: Int
    abstract val guiString: String

    companion object {
        fun getType(memberID: Int): LaunchingItemWeaponType? {
            when (memberID / 100) {         // 百位数区分武器大类
                0 -> return null
                1 -> LaunchingItemWeaponMissile(...)   // memberID = 100 + 导弹型号ID
                2 -> LaunchingItemWeapon(...)          // memberID = 200 + 火炮型号ID
            }
        }
    }
}
data class LaunchingItemWeapon(weaponType: WeaponType) : LaunchingItemWeaponType         // 火炮
data class LaunchingItemWeaponMissile(missileType: LaunchableMissileType) : LaunchingItemWeaponType  // 导弹
```

**架构结论**：整个"发射项管理系统"（CD中的`liContainer`/`addLLI`/`upLLI`/`delLLI`等）
是**导弹和火炮通用的抽象层**。无论VLS发射导弹还是127mm炮开火，都建模成同一套
LaunchingItem生命周期（Add→Standby→开火→命中/丢失），只是阶段名称和武器类型标签不同。
原作者没有为两类武器分别写发射管理逻辑，而是抽出了统一模型——**这是本项目里除拦截
解算外，第二个体现良好软件设计的地方**。

`memberID`的**100/200偏移编码**是一种简单的"标签联合类型(tagged union)"序列化方案，
方便网络同步时用一个整数区分具体是哪种武器/导弹类型。这是理解 `network` 模块
序列化协议的重要线索。

**LaunchingItemWeaponMissile.color** 用了一长串`if-else`按型号返回颜色常量
（`colorForESSM/SM2/TcTM/VLA/SRBOC/SM3/SM2Block4`），是GUI显示用的配色方案，
每种导弹在雷达/发射管理界面上有专属颜色标识。

## 3. MissileType.getCanister — 导弹→发射罐映射表

```
SM2       → CANI13     TcTM  → CANI14     VLA  → CANI15
ESSM      → CANI25     SRBOC → CANI214    SM3  → CANI21
SM2Block4 → CANI13 (与SM2共用同一种罐，符合真实装备逻辑——改进型沿用原储运箱)
NONE      → NONE
```
`CanisterType13/14/15/21/25/214` 对应真实的MK13/14/15/21/25/214系列储运发射箱。
`isNotCanister(type)` 用于区分"可发射物"与"发射罐本身"。

## 4.【完成度确认】ESSM 印证占位判断

`MissileTypeESSM`仅37行：只有`toStringGUI()`返回"ESSM"和空构造函数，**无
predictedSpeed override**。与此前用javap字节码验证的SM-3/SM2Block4结论一致——
**ESSM同批未实现**，只注册了名字/ID/GUI颜色，核心弹道逻辑缺失。

## 5. 简单标记枚举（网络同步用）

- `ActsMode`(Normal/ACTS) — 战场系统模式
- `MissileLaunchSyncAuto`(Add/Update/Del) — 自动模式下发射项同步动作类型
- `MissileLaunchSyncManual`(Assign/Cancel/Destroy/Clean/Fire/FireRecommendingOnly/Salvo)
  — 手动模式下的发射项操作类型，比Auto丰富得多，说明手动开火有更细粒度的控制
- 均用`getMode(ordinal)`统一模式，是`network`模块反序列化的标准接口

## 6. 待读清单（enums剩余约14类）
主要还需读：`WeaponType`、各`MissileTypeSM2Block4/SM3`（已用字节码读过参数，
待读速度模型override情况）、`NoneOrMissileType`、`CDResult`、`OperatingMode`、
`Link11Mode`、`TargetType`等（这些在CD精读时已见过引用，需要正式归档）。

---

# 第二批精读补充（VLSType, MissileTypeSM2/SM2Block4/SM3/SRBOC/TcTM/VLA,
# NavalGunForSelectLaunchingItemWeaponType, PowerCategory, RadarType, TargetType）

## 7. SM-2 完整速度模型全貌（补全，此前只看到age≤750段）

```
age ≤ 175:         二次多项式（助推段）
175 < age ≤ 750:   三次多项式，高度分3段(<6000/<11000/<18000/≥18000)
750 < age ≤ 1000:  另一套三次多项式，高度分5段(<6000/<14000/<16000/<22000/≥22000)
age > 1000:        第三套系数，高度分段同上，**无上限，理论上无限外推**
```

**新发现**：不同age阶段的高度分段边界不完全一致（750以内3档，之后4档细化），
说明中段与末段的空气动力学拟合是**分开做的两套独立回归**，而非同一套系数复用——
支持"原作者用真实弹道数据分阶段拟合"的判断。

**潜在技术债**：`age>1000`分支无上限，若导弹age无限增长会导致高次多项式外推发散
（数值上不合理）。但实际游戏中`calcTimeToCollision`最多推演到1000tick就判定
"打不中"返回，正常流程不会触发此风险。

## 8.【重要发现】TcTM 是训练靶弹，非作战武器

```kotlin
object MissileTypeTcTM : LaunchableMissileType(
    "TcTM", 3, maxHeight=256, minFlightLong=2740, maxFlightLong=1600000,  // 射程为SM2的10倍
    interceptionStartRadius=700000, destroySPD=4.0,        // 摧毁阈值很低
    launchCoolTimeModule=200, launchCoolTimeVLS=100        // 冷却远高于SM2(0/0)
) {
    override fun canUseFor(li) = super.canUseFor(li) && li.target is MissileTargetPosition
    // 只能瞄准预设坐标点，不能瞄准雷达探测到的实体目标！
}
```
极长射程+极低摧毁阈值+长冷却+只能打预设坐标点，**几乎可确定TcTM是训练/靶弹系统**
（Target Control/Test Missile），用于模拟来袭威胁供CD自动交战系统练习拦截，
不是真实作战武器。这是原作者为测试/演示拦截系统设计的辅助工具，工程思路周全。

## 9.【判断修正】SRBOC 也是占位型号，占位清单需扩展

```kotlin
object MissileTypeSRBOC : LaunchableMissileType("SRBOC", 5, 0.0,0.0,0.0,0.0,null,0.0,0.0,0.0,0,0, 4092)
```
Vineflower直接输出（非CFR补救），清楚可见全0参数+同样的4092默认参数掩码。
**确认SRBOC也是占位型号**。**完整的完成度清单需修正为**：

| 型号 | 状态 |
|---|---|
| SM-2 | ✅ 完整实现（唯一） |
| TcTM | ⚠️ 简化但可用（训练靶弹，逻辑简单但工作） |
| SM-3 / ESSM / SM2Block4 / SRBOC | ❌ 占位（仅名字/ID/GUI颜色，无速度模型） |
| VLA | ⚠️ 部分（仅interceptionStartRadius=20000，无速度模型） |

## 10.【全新系统发现】PowerCategory —— 舰船电力管理系统

```kotlin
enum class PowerCategory { Radar, Network, WeaponMissile, WeaponGun, Gui }
```
此前文档完全没记录的子系统：设备按耗电类别分组（雷达/网络/导弹武器/火炮武器/GUI）。
解释了CD的 `getListPower: List<IPowerControlledByUser>` 字段和 `exception` 包里孤立的
`PowerCantChangeException`——**存在一套电力管理机制**，可能实现"断电时特定类别设备失效"
的机制（类似真实军舰的战损管理/负载调度）。**待办**：值得单独开一个专题深挖
`IPowerControlledByUser`接口和相关的电力调度逻辑，这是此前完全未被发现的系统。

## 11. 其他补充
- **NavalGunForSelectLaunchingItemWeaponType**：GUI菜单专用哨兵对象，`memberID`故意
  抛"serialize not implemented"异常，代表"选择火炮"菜单分类的占位符，非真实武器实例。
- **TargetType(XYZ/Entity)**：呼应CD.calcTimeToCollision中"目标为Entity类型才提高
  更新频率"的判断依据——固定点不需要高频更新，实体目标(会动)需要。
- **VLSType, RadarType**：文件极小（7/9行），推测是空/近空的sealed接口或标记类型，
  内容需后续确认（可能被截断或本身就是纯标记接口）。

## 12. Enums模块最终完成度总评

**技术亮点**：
1. 枚举"前向引用"限制的反射workaround（状态机后继集合）
2. 导弹/火炮统一的LaunchingItem状态机抽象（memberID百位分类编码）
3. SM-2完整的4阶段×多高度层弹道拟合（航空航天级精细度）
4. TcTM训练靶弹设计（体现测试友好的工程思维）

**待实现清单**（明确的开发任务）：SM-3、ESSM、SM2Block4、SRBOC、VLA的完整弹道模型。

**新发现的待探索系统**：PowerCategory电力管理（下一批模块精读的候选方向）。