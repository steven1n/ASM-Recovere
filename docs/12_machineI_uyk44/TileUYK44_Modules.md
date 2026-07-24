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

---

# 【重要补充】用户提供的实际游戏截图揭示了未精读的4个UYK44类型

> 通过对照实际游戏内GUI截图（UYK44类型选择菜单），发现此前"16/16文件100%完成"
> 的判断有误——`01_ModuleMap.md`最初统计machineI.uyk44包有27个文件，但当时
> 只拿到16个文件的提取材料就误判为完整覆盖，实际遗漏了约11个文件，对应下面
> 4个从未精读过的新类型。

## 游戏截图确认的完整UYK44类型清单（12种，非此前认为的8种）

**已精读(8个)**：CIWS, DataLINK11, GunFCS, HarpoonMissile, MissileFCS,
MissileVLS, SatelliteTR, SurfaceRadar

**未精读，本次通过截图新发现(4个)**：
- **LAMPS**（轻型机载多用途系统）—— 真实对应舰载反潜直升机(SH-60等)的数据链
  终端，用于母舰与直升机之间的战术数据交联
- **DataLINK4A**（Link 4A）—— 真实美国海军战术数据链，比Link 11更早期，
  专门用于舰载机引导。与`DataLINK11`是两种不同的数据链制式，说明这个mod
  同时建模了两套历史上真实存在的Link协议
- **VLA**（此前仅作为导弹型号出现，这里作为UYK44配置选项）—— 暗示可能存在
  专门管理反潜火箭(ASROC)发射的UYK44控制单元，与导弹型号`VLA`是否有直接
  代码关联待确认
- **TomahawkMissile**（战斧巡航导弹）—— 全新的、完全未曾精读过的武器系统
  分支，暗示存在专门的战斧导弹控制/发射逻辑，可能对应一套独立的
  TileUYK44TomahawkMissile + 相关Block/Model/Renderer + 可能的
  EntityTomahawk导弹实体类

## 待办：需要重新提取并精读这4个类型对应的文件

```bash
# 建议重新完整提取uyk44目录，确认实际文件总数
ls ~/IdeaProjects/ASM-Recovere/decompile_clean/asm/machineI/uyk44/
```

这4个新类型可能带来的连锁待读项：
1. `TileUYK44LAMPS`及其可能关联的直升机/反潜相关逻辑（machineO或别处可能
   有对应的LAMPS终端硬件设备，此前未发现）
2. `TileUYK44DataLINK4A`及Link 4A协议实现（`datalink`模块此前只读到Link11，
   可能存在并行的Link4A实现未被发现）
3. `TileUYK44VLA`的具体职责（与反潜火箭ASROC的关系）
4. **`TileUYK44TomahawkMissile`——最重要的缺口**，可能牵连一整套此前完全
   未发现的"战斧巡航导弹"武器系统（专属Entity/发射逻辑/可能是完全独立于
   VLS体系的另一种导弹平台）

**这是通过实际游戏截图交叉验证发现代码精读缺口的好例子**——纯读反编译代码
容易被提取脚本的过滤逻辑遮蔽某些内容，实际运行游戏/查看GUI能提供额外的
交叉验证信息源。