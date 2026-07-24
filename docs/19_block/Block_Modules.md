# block 模块 — 完整精读（block核心 + cable + hitBox，13/13文件）

> 精读来源：DemoEntity, BlockCable, ItemBlockCable, RenderCable, TileCable,
> BigBlock, BigBlockContainer, BigBlockInternal, BlockHitBox, IBigBlock,
> ItemBigBlock, ItemBlockHitBox, TileHitBox。
> 注：未发现独立的block.seat子目录，座位(EntitySeat)相关内容可能归类在
> toolStruct或machineI等其他模块内，已在此前精读中部分覆盖(ISeat接口)。

---

## 1.【重大补充发现】CableConnectionMaker — 电缆连通分量的洪水填充算法

```kotlin
class CableConnectionMaker(world) {
    allCables: MutableSet<TileCable>
    willSearch: MutableList<TileCable>   // BFS待搜索队列

    fun foo(start): addAllCables(start); resetCables(); runCables()
    fun addAllCables(start):   // 洪水填充式BFS
        allCables.add(start); willSearch.add(start)
        while willSearch非空: searchCables(willSearch.removeFirst())
            // 检查六向相邻是否也是TileCable，加入队列
    fun resetCables(): 清空所有已收集电缆的grayNetwork/whiteNetwork缓存引用
    fun runCables(): 为整个连通分量重新分配/建立共享的CableNetwork对象
}
```

**这是此前深入研究cable模块(MasterPort/SlavePort/PortsContainer.Walker)时
完全没发现的补充机制！** 之前理解的图搜索是**设备端口层面**（CD找WCS沿电缆链
搜索），这次发现的是**电缆方块本身**也维护一套"连通分量"——用洪水填充算法
把物理上连成一片的所有电缆方块归并成共享的`CableNetwork`对象（按gray/white
信号类型分开维护）。

**推测是性能优化**：与其每次端口搜索都重新走一遍BFS遍历整条电缆链，不如给
"物理上连成一片的电缆"预先打包成共享网络对象，后续查询直接查引用不用重新
遍历。经典的"连通分量预计算"技巧，类似其他知名Minecraft mod（工业时代/建筑
工艺等）管理管道/电线网络的标准做法。

## 2.【巧妙发现】BlockCable的动态"连接方向凸起"碰撞箱

```kotlin
fun func_149731_a(world, x,y,z, vecFrom, vecTo): MovingObjectPosition? {
    先用默认碰撞箱(方块中心小立方体0.4~0.6)做一次射线检测
    for 六个方向:
        if 该方向确实连接了兼容电缆:
            临时换成"朝该方向凸起的细长条"形状碰撞箱
            重新射线检测，保留距离更近的命中结果
    恢复默认碰撞箱; return最近命中结果
}
```

**解释了电缆方块"有几个方向的连接凸起可以精确点击"的交互细节**——电缆可点击
碰撞箱不是固定的，而是**根据实际连接方向动态"长出"细长凸起**，玩家能精确
点击特定方向接口，而非笼统点中整个方块。比"整个方块一个固定碰撞箱"更贴近
真实电缆走线的视觉/交互体验。`RenderCable`按6方向渲染"伸出臂"，与该碰撞箱
设计是同一套视觉/交互逻辑的两个方面。

## 3.【核心机制解密】BigBlockInternal.onBlockPlacedBy1 — "大方块"多格占位的真正实现

```kotlin
fun onBlockPlacedBy1(world, x,y,z, player, stack):
    corePos = Vec3I(x,y,z)   // 真正放置的"核心"位置
    hitBoxes = 该设备.getHitBoxes(stack, corePos, player)   // 计算占用的额外格子
    for hitBox in hitBoxes:
        world.setBlock(hitBox位置, BlockHitBox)         // 铺设"HitBox幽灵方块"
        该HitBox.setHitBoxSetting(corePos, ...)          // 记录"核心在哪"
```

**解开了BlockLSD/BlockSPY1DV5/BlockSPY1DV6这些"大方块"如何在Minecraft原生
只支持1×1×1方块限制下，实现"看起来是整块大型设备"的真正机制！** 真正设备
只放在一个"核心"位置，周围额外占用格子自动铺设一批`BlockHitBox`(幽灵/占位
方块)，每个幽灵方块只记录"核心在哪"，本身不含实际逻辑。

## 4.【巧妙发现】BlockHitBox的交互转发——罗德里格公式第三次实际应用

```kotlin
fun onBlockActivated(world, x,y,z, player, side, hitX,hitY,hitZ):
    coreTile = 从coreBlockPos找到真正核心TileEntity
    转换后坐标 = Mat3x3D.rotateMatrix(核心朝向角度, Y轴) × (点击位置-核心位置) + 核心位置
    核心方块.实际处理点击(转换后坐标)
```

**"透明代理"模式的精妙实现**——玩家点击的是幽灵占位方块，但会把点击事件连同
经旋转修正的精确坐标转发给真正核心设备处理，玩家感觉不到点的是"占位符"而非
"真设备"。**罗德里格旋转公式在这个mod里的第三处实际应用**（此前：SPY-1D
定位、炮口焰方向计算）。

## 5.【确认】TileHitBox.getInfo() — 电缆连接也能透明转发

```kotlin
val info: CableConnectableInfo get() {
    coreTile = 找到核心TileEntity
    if coreTile实现ICableConnectableTile: return coreTile.getInfo()
    else: return 空CableConnectableInfo
}
```
**电缆甚至可以连接到"大方块"的任意占位格子，连接请求透明转发给核心设备**——
不只玩家点击交互被转发，电缆连接这个更底层机制也是透明代理。解释了为何能
在BlockLSD这种大方块的任意一角接电缆，无需精确找到"真正核心格"。

## 6. DemoEntity — ACTS训练靶标的具体飞行行为

```kotlin
fun func_70071_h_():
    speed_x=-5.0; speed_z=-2.0   // 固定速度固定方向，永远直线飞行
    (同样实现IChunkLoadHandler，强制加载飞行路径区块，与导弹一致)

fun addDemoEntity(world, entity):
    actsPos = 该ActsWorld所属TileACTS坐标
    按actsPos分组存入 Map<Vec3I, LinkedList<DemoEntity>>
```
确认DemoEntity是"固定速度固定方向、无限直线飞行"的简单训练靶标，复用导弹
同款"强制加载飞行路径区块"机制。按actsPos分组存储，呼应acts模块的
`removeAllDemoEntities`(能按训练实例批量清理)。

## 7. ItemBigBlock — 复杂的多格放置合法性校验

`func_77648_a`(放置物品处理)含大量边界情况判断（耕地方块特殊处理、不可替换
方块检测、Y=255边界高度检测等）——确保"大型设备真能放在这个位置，所有需要
占用的格子都合法可用"的细致放置前置校验。

## 8. block 模块精读 100% 完成总结

**全部13个文件精读完毕**。核心贡献：
1. 发现电缆自身的连通分量洪水填充网络（cable模块的重要补充机制）
2. 解密"大方块"多格占位的HitBox幽灵方块实现原理
3. 罗德里格旋转公式的第三处实际游戏应用（HitBox交互坐标转换）
4. 电缆和交互事件的"透明代理转发"设计模式（HitBox→核心设备）
5. DemoEntity确认为简单直线飞行的训练靶标

**架构总结**：block模块虽然文件不多，但补全了两个之前理解有缺口的机制——
cable的洪水填充网络分组（补充MasterPort/SlavePort图搜索之外的机制）、
以及"大方块"如何突破Minecraft 1×1×1限制的透明代理实现。这两者都是相当
巧妙的工程解决方案，值得在重写时完整保留。