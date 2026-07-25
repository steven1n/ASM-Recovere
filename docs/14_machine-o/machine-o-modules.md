# machineO 模块 — 完整精读（52类，14个子包）+ 完成度全景图

> 精读来源：全部14个子包（TileGunFCSBase本体 + bmd/bmdL/bmdRUHF/fcS2/fcS2_31/
> nolQ2/nora1/norq1/orq1/spg62/spq_9/strAntena/tacan/usc42）。
> 本次精读的核心价值是产出了机O设备的完成度全景图——用户明确提醒这里有大量
> 未完成设备，精读结果证实并精确定位了具体范围。

---

## 1. 完成度全景图

| 设备 | 完成度 | 依据 |
|---|---|---|
| TileFCS2 | ✅ 完整 | 继承TileGunFCSBase，有真实瞄准逻辑 |
| TileSPQ9 | ✅ 完整 | 同上，继承TileGunFCSBase |
| TileSPG62 | ✅ 完整 | 独立实现的多目标照射逻辑，最复杂 |
| TileNORA | ✅ 完整 | 功能性卫星中继端口 |
| TileUSC42 | ✅ 完整 | 功能性电源受控卫星通信中继 |
| TileBMD/BMDL/BMDR | ❌ 空壳 | 只有外观和碰撞箱，无瞄准逻辑 |
| TileFCS2_31 | ❌ 空壳 | FCS2的"变体"但未继承TileGunFCSBase，无真实逻辑 |
| TileNOLQ2(ECM干扰) | ❌ 空壳 | enabled硬编码true，无干扰逻辑 |
| TileNORQ1 | ❌ 空壳 | 只有netChannelNum字段，无实际接线/逻辑 |
| TileORQ1 | ❌ 空壳 | 同上 |
| TileSTR(天线) | ❌ 空壳 | 同上 |
| TileTACAN | ❌ 空壳 | 同上 |

**14个子模块中7个是纯粹"能放置、有模型，但无任何游戏逻辑"的占位设备。**

## 2.【重大发现】TileGunFCSBase — 火控雷达"真实转向瞄准"的共享实现

```kotlin
abstract class TileGunFCSBase : RotateModelTile2, ICableUpdateTile {
    target: WeaponEntityData?   // 复用toolStruct发现的"统一真实实体/雷达航迹"抽象

    fun func_145845_h() {  // updateEntity
        if target已死: 清空
        if target存在:
            diff = target.pos - 自身中心位置
            yaw = atan2(diff.z, diff.x)
            pitch = -atan2(diff.y, sqrt(diff.x²+diff.z²))
            setTYP(yaw, pitch)   // 真的转动雷达天线指向目标
    }
}
```
**TileFCS2和TileSPQ9都继承此基类**——解释了火控雷达"物理转向瞄准目标"的真实
实现，且复用了`WeaponEntityData`统一抽象（目标可以是真实实体也可以是纯雷达
数据）。这是`machineO`里被验证过的核心瞄准机制。

## 3.【重大发现】TileSPG62 — 唯一独立实现的最复杂照射雷达

```kotlin
class TileSPG62 : RotateModelTile2, ICableUpdateTile {
    targetEL: HashMap<ServerRadarEntityData, MissileUpdateItem>(最多6个)

    fun func_145845_h() {
        清理已死亡目标(用UtilKt.isLiving，Single/Complex通用判断)
        目标被移除时调用 tileCD.downRequest(...)
        计算所有分配目标的平均位置，转动照射天线指向该平均点
    }
}
```
**SPG-62(真实装备是SM-2半主动雷达照射器)在此实现"最多同时照射6个目标"**——
比真实装备(通常单目标照射)更宽松，是游戏性的简化/强化，非bug。未复用
TileGunFCSBase而是独立实现"多目标平均瞄准"逻辑，是machineO里逻辑最丰富的设备。

## 4.【确认】9个空壳设备的共同特征

```kotlin
class TileTACAN/TileSTR/TileORQ1/TileNORQ1 : CustomTileEntity {
    netChannelNum: Int = 1   // 或 enabled: Boolean = true
    // 仅有：getRenderBoundingBox + 标准NBT/网络包同步样板代码
    // 没有：cable端口、目标追踪、任何业务逻辑
}
```
这些设备**连电缆端口都没有**——目前甚至无法接入cable网络，纯粹是"能摆在场景
里的模型道具"。`FCS2_31`比较特殊——**看起来像FCS2的变体**(可能是不同基座/
型号)，但**没有继承TileGunFCSBase**，虽然名字暗示"火控雷达"实际无任何瞄准
逻辑。`NOLQ2`(电子对抗干扰)的`enabled`字段硬编码true且从未被使用，说明"干扰"
功能概念存在但完全未实现。

## 5. TileNORA / TileUSC42 — 功能性中继端口

```kotlin
TileNORA: uykPort(Master→TileUYK44SatelliteTR)  // 卫星中继上行，功能性接线
TileUSC42: implements IPowerControlledByUser, uykPort(Master→TileUYK44DataLINK11)
           // 电源受控的卫星通信中继，与Link11的USC-42依赖关系吻合
```
两者虽逻辑简单（主要是端口拓扑本身），但相比"9个空壳"确实是可用的功能节点，
被Link11/CD正确引用（此前datalink/network精读已确认USC42Enabled等检查依赖它们）。

## 6. machineO 模块精读 100% 完成总结

**全部52个类（14个子包）精读完毕。**

**待重建/待开发的明确清单**（对应用户提醒的"很大一部分没完成"）：
1. BMD系列(BMDL/BMDR) — 需要补充真实的BMD雷达瞄准/探测逻辑（可参照
   TileGunFCSBase或TileSPG62的模式实现）
2. FCS2_31 — 需要让它继承TileGunFCSBase获得真实瞄准能力（或明确其与FCS2的
   差异化设计意图后针对性实现）
3. NOLQ2(ECM电子对抗) — 需要设计并实现干扰逻辑（目前是完全的空概念）
4. NORQ1/ORQ1/STR/TACAN — 需要设计cable端口拓扑和实际功能（目前甚至没有
   接入cable网络的能力）

**这份完成度地图和enums模块的"导弹型号完成度清单"性质相同**——是给继续开发
提供的明确"待办清单"，而非阅读理解层面的缺口。