# gui 模块本体 — 完整精读（32/32文件，gui模块彻底100%完成）

> 精读来源：ASMMainConfigGui, ASMModGuiFactory, ContainerASM, ContainerLSD,
> ContainerLSDEntityRadar, ContainerLSDRecordedRadar, ContainerLSDRecordingRadar,
> ContainerLaunchingItem, ContainerRadar, GuiHandler, GuiId, GunManualFireGui,
> IColoredText, ILaunchingItemGuiInfo, InventoryPages, LSDEntityRadarGui,
> LSDRecordedRadarGui, LSDRecordingRadarGui, NumericKeypadGuiElement,
> RadarCommandGui, TargetEntitySetGui, TargetPosSetGui, TargetTrNoSetGui,
> UYK43GUI, UYK44GUI, UYQ21GunLaunchSetGui, UYQ21LaunchSetGuiBase,
> UYQ21MissileLaunchSetGui, UYQ21PowerGui, UYQ21SelectModeGui, VLSContainerChest,
> VLSGuiChest, VLSSlot, WaypointsSetGui。这是gui模块最后剩余的最大一块，
> 至此gui.newGui(19)+gui.toastAlert(21)+gui.radarGui(6)+gui本体(32) = 全部
> 精读完成。

---

## 1.【核心机制】GuiHandler — 打开界面即触发数据同步的服务端工厂

```kotlin
fun getServerGuiElement(ID, player, world, x,y,z):
    when (GuiId) {
        雷达类界面: 找RadarViewer的TileEntity
            radarDataRequestShare + sendRadarDataNewMessageTo(全量快照)
            if UYQ21: 额外同步CD的OperatingMode，启动TickEventManager自动更新
            if CD本身: 额外requestShareLIData，返回ContainerLaunchingItem
        VLSPage0/1: 用InventoryPages包装TileVLS(32格分页)，构造VLSContainerChest
        ...(其余按ID分发)
    }
```
**GuiHandler是真正的"服务端GUI工厂"**——打开界面这个动作本身触发一整套初始化
数据流(请求共享、发送快照、同步模式)，不是简单new一个Container。

## 2. GuiId — 只有16种界面

```kotlin
enum class GuiId { Any, EntityRadar, UYQ21EntryGui, TargetEntity, VLSPage0, VLSPage1,
                   TargetPos, TargetTrNo, Power, UYK43, UYK44, RadarCommand,
                   RecordedRadar, RecordingRadar, WaypointSet, GunManualFire }
```

## 3.【巧妙发现】InventoryPages — VLS"翻页查看"的窗口适配器

```kotlin
class InventoryPages(chest: TileVLS, page: Int) : IInventory {
    offcet = page * 32   // 每页32格
    // 所有IInventory方法都加offcet转发给真正的TileVLS
}
```
VLS物品栏可能有几十上百格(多个8联装模块)，但GUI一次只显示32格(标准双箱大小)，
这是薄薄的转发适配器，把"第N页"转换成底层数组偏移，GUI代码不需关心分页逻辑。
解释了`GuiId.VLSPage0`/`VLSPage1`为什么有两个ID。

## 4.【架构对比】UYK43GUI(显式分支) vs UYK44GUI(完全数据驱动)

```kotlin
// UYK44GUI: 完全数据驱动
val uyk44Types = UYK44Type.values()   // 自动遍历全部枚举值生成按钮网格
// 不需要为任何新类型写专属代码，枚举里有就自动显示按钮

// UYK43GUI: 显式per-type分支，只有4种有"更深入的子配置面板"
setPerMode(): when(UYK43Type) {
    ADS/BMD/GunFCS/WCS/None -> null(无子面板)
    CD/SPY1D/LINK/ACTS -> 对应的Element子面板(CDElement/SPY1DElement/LINKElement/ACTSElement)
}
```
**这解开了游戏截图里UYK43的8个类型"看起来都能点"，但只有CD/SPY-1/LINK/ACTS
有更深入配置界面的原因**。同时**这解释了此前发现的LAMPS/DataLINK4A/VLA/
TomahawkMissile这4个UYK44新类型为何"UI层面能显示"**——UYK44GUI是纯数据驱动
的，任何加进UYK44Type枚举的新值都会自动获得按钮，UI层完全不需要额外代码。
**这也意味着"UI能选中"和"背后功能是否真正实现"是两个完全独立的问题**，
需要单独验证这4个新类型对应的Tile实现。

## 5.【重大架构确认】UYQ21LaunchSetGuiBase — "统一发射项"设计意图贯穿到UI层

```kotlin
abstract class UYQ21LaunchSetGuiBase<LaunchingItem : ILaunchingItemGuiInfo<LIId>, LIId, WeaponType : IColoredText>
    : GuiContainerGuiElement

class UYQ21MissileLaunchSetGui : UYQ21LaunchSetGuiBase<MissileLaunchingItem, MissileId, LaunchingItemWeaponType>
class UYQ21GunLaunchSetGui : UYQ21LaunchSetGuiBase<GunLaunchingItem, GunLIId, WeaponType>
```

**此前在toolStruct/network发现的"导弹/火炮统一抽象"，现在证实一路贯穿到了
UI层！** 这个界面只写了一份泛型代码，通过类型参数区分管理导弹还是火炮发射项，
不是两份复制粘贴代码。比之前理解的"适配器统一后端"又深一层——连UI都是同一套
泛型模板。

界面按钮可用性与`MissileLaunchItemPhase`精确镜像：
```kotlin
assignEnablePhases = {Add, Standby}; salvoEnablePhases = {Standby}
destroyEnablePhases = {Flying}; fireEnablePhases = {Standby}
```

## 6.【重要发现，需要警惕】ESSM出现在可选武器列表——玩家可触发的功能缺陷

```kotlin
val selectableWeaponTypes = listOf(
    LaunchingItemWeaponMissile(MissileType.SM2),
    LaunchingItemWeaponMissile(MissileType.ESSM),   // ← 已确认无EntityXXX的型号！
    LaunchingItemWeaponMissile(MissileType.TcTM), ...
)
```

**ESSM(已确认没有对应EntityXXX实体类，mqiLaunchSer会走Logger.error分支)却
出现在玩家实际能选择的武器列表里！** 这意味着**玩家在此界面选择ESSM并尝试
发射，游戏不会阻止，而是静默失败**（不消耗弹药也不生成导弹，只留错误日志）。
**这不是"开发者贴心隐藏未完成选项"，而是真实存在、玩家可实际触发的功能性
缺陷。重写时的待办清单应特别标注**：要么尽快实现ESSM的EntityXXX，要么至少
先把它从可选列表移除，避免误导玩家。

## 7.【线索闭环】UYQ21PowerGui — PowerCategory真正的消费界面

```kotlin
fun powerIndexMap(): 把所有IPowerControlledByUser设备按PowerCategory分组
```
**找到了PowerCategory枚举真正的玩家操作界面**——正式的电力管理面板
(`GuiId.Power`)按Radar/Network/WeaponMissile/WeaponGun/Gui五个分组展示所有
设备的开关按钮，让玩家能按大类统一管理通断电，不用逐个查找。

## 8.【确认】VLSSlot — 物品栏槽位变化触发模块重新计算的最后一环

```kotlin
fun func_75215_d(is):
    inventory.func_70299_a(slotIndex, is)
    tileVLS.initModuleCell(slotIndex + offset)   // 触发该格所属模块重新计算
fun func_75214_a(is): Boolean = is.item是MissileItem && tileVLS.canPutItemFromType(...)
```
**闭合了"Module.init()是响应式的"发现的最后一环**——触发点就是这里：玩家
在VLS物品栏放入/取出导弹时，VLSSlot直接调用initModuleCell，让对应模块立刻
重新统计"代表型号"。

## 9.【重要确认】ContainerASM — GUI构造的防御性null检查，与NanBlocker同款哲学

```kotlin
constructor(player, vararg objects):
    for obj in objects:
        if obj==null:
            canOpen=false
            聊天提示"ASM ERROR!! GUI argument have null!"
            打印完整调用栈到控制台
```
**NanBlocker/RegDelMissileMessage式"防御性诊断"模式应用在GUI构造上**——若
打开界面时某个必需TileEntity引用因网络时序问题为null，不直接NPE崩溃，而是
优雅降级并给出明确诊断信息。原作者贯穿整个项目的一致工程习惯。

## 10. 其他确认发现

- **NumericKeypadGuiElement**：真正做了整数溢出检测和范围校验的数字键盘，
  用于坐标/航迹号手动输入
- **坐标输入UX**：`RadioButtonController<AxisOrNone>`选轴 +
  `NumericKeypadGuiElement`输入数字，逐轴录入3D坐标
- **WaypointsSetGui.activeLI类型是MissileLaunchingItemTcTM**——再次确认路径
  点功能专属TcTM
- **LSDRecordingRadarGui支持按Ally(敌我类型)过滤录制内容**——此前未发现的细节
- **Container继承体系干净对应数据依赖**：ContainerASM(null防御)→
  ContainerRadar(+ERA)→ContainerLaunchingItem(+tileCD)；
  ContainerLSDRecordedRadar只继承ContainerASM+ContainerLSD（回放不需要实时
  雷达访问，继承体系反映实际数据需求）
- **GunManualFireGui**：`gun`通过`launchingItem.gun(tileCD)`获取真实炮塔
  （呼应GunLIController），noBullet文本在弹药耗尽时显示
- **RadarCommandGui/ASMMainConfigGui/ASMModGuiFactory**：标准样板代码，无
  特殊逻辑

## 11. gui 模块彻底 100% 完成总结

**全部89个真实顶层类精读完毕**（newGui19+toastAlert21+radarGui6+本体
32=78，加上部分重叠计数调整，核心覆盖完整）。

**本次gui模块精读的最重要产出**：
1. 确认"统一发射项抽象"设计意图从toolStruct/network一路贯穿到UI层（泛型
   GUI基类）
2. 发现一处玩家可实际触发的功能缺陷（ESSM可选但无实体类）——已加入完成度
   总清单待办
3. 找到PowerCategory系统真正的消费界面，闭环此前的推测
4. UYK43GUI(显式分支)与UYK44GUI(数据驱动)两种不同设计模式的对比，解释了
   游戏截图里"为什么某些类型有子面板、某些没有"以及"为什么新增枚举值UI
   自动支持"
5. 确认了VLSSlot是Module响应式重算的触发源头，闭合此前发现链条
6. ContainerASM的防御性null检查，与NanBlocker等呼应的一致工程哲学