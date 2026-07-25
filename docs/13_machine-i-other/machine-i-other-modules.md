# machineI_other 模块 — uyq21/anuyh3/cicClearBoard/electric 完整精读（16/16类）

> 精读来源：BlockUYQ21, TileUYQ21, UYQ21Mode, UYQ21Model, UYQ21Renderer,
> ANUYH3Model, ANUYH3Renderer, BLockANUYH3, TileANUYH3, BlockClearBoard,
> ClearBoardModel, ClearBoardRenderer, TileClearBoard, BlockElectric,
> ElectricModel, ElectricRenderer, TileElectric。

---

## 1.【重要发现】"先坐下，再点一次才开界面"——两段式交互设计

`TileUYQ21`和`TileElectric`都实现`ISeat`，`onBlockActivated`逻辑同一套模式：

```kotlin
fun onBlockActivated(...):
    if canLaunch(手持物品):   // 手上不是拿电缆才继续（拿电缆是想接线不是想坐下）
        if tileCD已连接:
            if 座位不存在: 创建隐形EntitySeat（随朝向偏移0.8~1.2格）
            if 座位空着: 把玩家"骑"上去（类似右键船）
            else if 座位上坐的正是发起点击的玩家:
                setModeWithConnecting()
                打开真正的操作界面(UYQ21EntryGui)
        else if 客户端: 聊天提示"请用电缆连接UYK43 C&D和ADS或WCS!!"
```

**巧妙的两段式交互**——第一次右键"坐下"，第二次右键（已坐着）才真正打开操作GUI。
防止玩家隔着距离误触打开界面，必须真正"入座"才能操作，符合"坐在控制台前操作"
的沉浸式体验设计。**"手持电缆时跳过交互"**这个细节也很实用——检测到手持电缆
物品就不触发"坐下"逻辑，方便玩家在控制台旁正常布线。

## 2.【重要确认】UYQ21Mode的ADS/WCS互斥——印证"感知vs打击"分工猜测

```kotlin
var mode: UYQ21Mode?
    set(value): when(value) {
        null -> adsPort和wcsPort都接受连接(未配置)
        Missile -> 只接受adsPort，wcsPort拒绝
        Gun -> 只接受wcsPort，adsPort拒绝
    }

fun setModeWithConnecting(): Boolean =
    if 只连了ADS: mode=Missile; true
    else if 只连了WCS: mode=Gun; true
    else: false  // 两者都连或都没连，无法自动判定
```

**确认UYQ21显控台是"双模式共享硬件"**——同一物理方块，取决于布线连ADS(防空/雷达)
还是WCS(武器控制)，自动变成"导弹操作台"或"炮控操作台"。与uyk43/uyk44反复出现
的"电气互锁"设计哲学一致，这次是**由物理接线自动决定**，无需玩家手动选择模式。

`tileCD`的getter同样印证——按当前mode走ADS路径或WCS路径分别追溯到CD，
`radarEnabled`最终委托给CD的雷达状态。

## 3.【重要区分】ANUYH3/ClearBoard是纯装饰性道具，UYQ21/Electric才是真正互动设备

代码量对比：
```
TileANUYH3:     19行，几乎空壳(只有渲染碰撞箱)
TileClearBoard: 16行，几乎空壳(只有渲染碰撞箱，@SideOnly(CLIENT)标记纯客户端展示)
TileUYQ21:      405行，完整座位/雷达显示/双模式互动逻辑
TileElectric:   154行，座位+电源状态指示逻辑
```

**`ANUYH3`(推测对应真实AN/UYH-3磁带存储设备)和`ClearBoard`(推测对应真实海军
CIC的"透明战术显示板"，水兵背面反写供指挥席读取)基本是纯装饰性道具**——只有
外观模型和碰撞箱，无交互或数据逻辑。符合真实CIC场景布置的合理性——不是每个
设备都需要玩法功能，部分纯为场景氛围和真实感服务。

## 4.【发现】TileElectric — "电源状态指示灯"式的CD连接可视化

```kotlin
class TileElectric : ISeat {
    tileUYK43CD: TileUYK43_CD?   // 直接持有到CD的连接引用
    checkWCS: Int                 // 连接健康检查计数器(与SPY1D同款超时自愈机制)
    fun setWCSData(world, check, tileSC): 外部注入连接(推测由WCS或端口机制调用)
}

// ElectricModel.render():
if (tile.tileUYK43CD != null): 用"通电"贴图(tON) else: "断电"贴图(tOFF)
```

**`TileElectric`本质是"CD是否正常连接"的可视化指示灯控制台**——贴图根据是否
连上CD切换"亮/暗"材质，配合`checkWCS`的"连接健康检查+超时自动断开"机制（与
`TileUYK43_SPY1D`的checkWCS是同款设计，第三次见到此模式）。同样实现ISeat，
玩家可坐上去，但更像"状态监视台"而非直接操作武器/雷达的界面。

## 5. 渲染细节：材质高亮的通用惯例

`ElectricModel.render()`用`GL11.glMaterial`给特定OBJ子部件("obj2")上色再复位
——与UYK43Model的"高亮/暗色"切换同一套惯例。**证实"用OBJ子网格+材质颜色表达
设备通电状态"是贯穿多个模块的统一视觉语言**，非孤立个案。

## 6. machineI_other 模块精读 100% 完成总结

**全部16个类精读完毕**。核心发现：
1. 两段式"坐下→开界面"交互设计（UYQ21/Electric共享）
2. UYQ21的ADS/WCS物理接线自动决定双模式（导弹台 vs 炮控台）
3. 明确区分"真正互动设备"(UYQ21/Electric)与"纯装饰道具"(ANUYH3/ClearBoard)——
   并非所有CIC设备都需要玩法功能，装饰性道具增强场景真实感
4. "材质高亮表达通电状态"的统一视觉语言，跨UYK43/Electric等多个模块复用

**待重建时留意**：ANUYH3/ClearBoard若保留，可以纯粹作为装饰方块实现（无需复杂
逻辑），UYQ21/Electric的双模式接线与两段式座位交互设计值得完整保留。