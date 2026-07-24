# weapon.vls — VLS家族精读与weapon模块收官（7/7类，weapon模块35/35类100%完成）

> 精读来源：BlockVLS, CellMissileStatus, CellOpen, IVLSData, Module, TileVLS,
> VLSModelBase。

---

## 1. BlockVLS被摧毁 — 弹药物理抛撒，印证VLS是真实物品栏

```kotlin
fun 方块被破坏():
    遍历VLS所有格子的ItemStack:
        每个非空物品生成真实EntityItem，带随机速度抛出(重力偏移)
```
再次确认VLS导弹是真实存储物品，方块摧毁时正常容器式"炸开"行为。

## 2.【确认】CellMissileStatus的完整5态

```kotlin
enum class CellMissileStatus { NONE, Lunch, Lunched, STARE, Explode }  // Lunch=Launch笔误
```
对应network.missile（MissileLaunchedMessage/MissileStareMessage）的完整状态
定义——STARE确认存在，与之前猜测的"末端寻的相关状态"位置一致（具体含义仍需
进一步验证，但已确认是发射格状态机的正式一环）。

## 3. CellOpen — VLS发射舱门的4态动画

```kotlin
enum class CellOpen { Opened, Open, Close, Closed }
```
真实VLS发射舱门"关闭→打开中→已打开→关闭中"动画过程的4态建模，细节丰富。

## 4.【确认】Module类 — VLS"8联装模块"抽象，混装取多数派型号

```kotlin
class Module(vararg Contents: ItemStack, moduleNum: Int) {
    fun init():
        扫描模块所有格子物品，统计各导弹型号出现次数
        StackSize = 有效导弹总数
        msType = 出现次数最多的型号   // 混装模块取"多数派"作为代表型号
}
```
**确认Module是普通类，非value class**（此前从LaunchingMessage签名猜测的
候选，本次证伪——有真实字段和方法体）。真实Mk41 VLS确实以8联装模块为单位
组装，符合实际。"混装模块取多数派型号"是简化处理（推测用于GUI显示简化）。

## 5.【重要缺口】TileVLS.init() — Vineflower完全反编译失败

```
// $VF: Couldn't be decompiled
// java.lang.IndexOutOfBoundsException: ...
```
**TileVLS(1130行，weapon模块最大单文件)的init()遭遇与toolStruct那13个类
同样的Vineflower Kotlin插件崩溃**，但未被cfr_rescue.py自动捕获（该脚本扫描
时weapon模块可能还未纳入完整批量反编译范围）。**技术债记录**：若需精读
TileVLS.init()的完整发射舱管理逻辑，需单独对此文件跑CFR补救。

## 6.【确认】VLSModelBase — mqo/obj混用的实际案例

```
主体舱门: vls_cell_hatch.obj / vls_uptake_hatch.obj        (obj格式)
导弹储运箱: mk13_canister.mqo / mk14_canister.mqo / mk18_canister_adapter.mqo (mqo格式)
```
**印证此前"mqo性能优化"讨论的判断**——储运箱(canister)这种"每VLS模块重复8次、
可能多模块叠加"的小型重复模型恰好是mqo格式，是最值得"预烘焙"优化的对象；
主体舱门(数量少、不重复)用obj格式。此案例进一步支持"canister类重复率高的
模型优先做mqo→二进制转换"的优化建议。

## 7. weapon 模块精读 100% 完成总结

**全部35个类精读完毕**：
- 核心/基类(10类)：NormalGunNetwork↔ActsGunNetwork闭环、TileNavalGun(703行，
  开火物理最丰富)、WeaponType确认仅4种真炮
- CIWS Block1B(4类)：完全自主点防御，直接调用EntityRadar.autoWeaponRadar
- mk137/mk141(8类)：都是"迷你VLS"（继承TileLauncherNormal），mk137简化触发/
  mk141完整接入指挥链
- mk455inchGun/otoM127mm(6类)：都走TileNavalGun，五寸炮有双级弹药传输系统
  （比OTO127mm更复杂，符合真实装备差异）
- VLS(7类，本批)：8联装模块抽象、5态发射状态机、4态舱门动画、mqo/obj混用实例

**武器架构完整分类表**：
| 类型 | 基类 | 目标获取 | 指挥链接入 |
|---|---|---|---|
| CIWS | TileAutoWeapon | EntityRadar.autoWeaponRadar直接调用 | 完全自主 |
| 干扰弹(mk137) | TileLauncherNormal | 玩家右键 | 简化/临时CD实例 |
| 反舰导弹(mk141) | TileLauncherNormal | mqiLaunchSer队列 | 完整UYK44→WCS→CD |
| 舰炮(mk455/oto127) | TileNavalGun | GunLIController分配+手动瞄准 | 完整FCS→WCS/GunFCS→CD |
| VLS(区域防空导弹) | TileLauncherBase | mqiLaunchSer队列 | 完整UYK43_CD直接管理 |

**技术亮点**：Mat3x3D罗德里格旋转公式在炮口焰方向计算中的又一次实际应用
（此前已知SPY-1D定位、本次新增炮口朝向计算），是贯穿多个模块的一致数学工具。

**待办**：
1. TileVLS.init()需要CFR补救才能完整精读（技术债）
2. WeaponType枚举在重写代码里需要修正为准确的4种（此前已在核心基类文档标注）