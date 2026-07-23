# Acts 模块 — 骨架精读（第一批：5个小文件）

> 精读来源：IGunNetwork, ActsGunNetwork, ActsConnectChunk, ActsUYK43_SPY1D,
> ActsExplosion。ACTS = 训练/模拟子系统，"世界套世界"寻址机制（见network模块
> TileEntityMessage.getWorld()）背后的具体实现。待续：ActsManager(14.8KB)/
> ActsWorld(12.2KB)两个核心大文件、ActsChunkProvider、ActsNetworkData。

---

## 1.【重要发现】ActsWorld通过自定义Chunk/ChunkProvider实现"轻量级世界"

```
ActsChunkProvider  — 自定义区块提供器
ActsConnectChunk   — 自定义Chunk实现，重写func_76622_b(实体移除区块回调)，
                     转发给chunkProvider管理的"10区块坐标数据"结构
Acts10ChunkData    — 按"10个区块为一组"打包管理的数据结构（命名推断）
```

**ACTS世界不是Minecraft标准的"新维度(dimension)"重量级实现，而是原作者自己
写的简化区块管理系统**——标准Minecraft维度需要完整存档文件/区块生成器等开销，
ACTS只用于临时演练，原作者自建了一套更轻量的区块提供者，专门服务训练沙盒场景。
相当有工程深度的定制。

## 2. ActsExplosion — 复刻并可能抑制副作用的爆炸逻辑

继承Minecraft原版`Explosion`，整体重写`doExplosionA`(混淆名func_77278_a)：
范围内实体检测、距离衰减、伤害计算、冲击力施加，与原版算法基本一致。**推测
用途**：让ACTS世界里的爆炸不触发某些原版副作用（如破坏方块、触发全局事件），
只保留"对实体的伤害/冲击力"部分，符合训练沙盒"不破坏东西只做演练"的定位。
**待确认**：具体在ActsWorld/ActsManager里何处调用ActsExplosion替代原版Explosion。

## 3.【重要设计模式】"多对一代理"——ActsUYK43_SPY1D

```kotlin
class ActsUYK43_SPY1D(worldObj, pos, listSPY1D: ArrayList<TileSPY1D>) : TileEntity, IPowerControlledByUser {
    power: Boolean
        set(value):
            广播PowerMessage
            listSPY1D.forEach { it.setPower(value) }  // 同步给一整批真实设备
    powerCategory = PowerCategory.Radar
    powerName = "SPY-1D"
    init: power = listSPY1D.any { it.power }  // 只要有一个真实设备开着就算开着
}
```

**这不是真实游戏内方块，而是汇总多个真实TileSPY1D设备的虚拟聚合代理**——用于
ACTS训练场景统一控制/展示一组雷达设备（现实宙斯盾是4面阵列雷达）的电源状态。
**解释了ACTS模块为何要写这么多"影子/代理"类**：核心目的不是简单复制主世界，
而是为主世界复杂的多方块协同系统（如4面阵雷达）在训练场景提供简化的统一接口。

## 4. IGunNetwork / ActsGunNetwork — 火控网络的ACTS代理（体量小，待确认完整度）

```kotlin
interface IGunNetwork  // 8行文件，内容极简
class ActsGunNetwork(_tileFCSBase: TileGunFCSBase?) : IGunNetwork {
    tileFCSBase: TileGunFCSBase?  // 仅持有一个火控系统引用
}
```
与ActsUYK43_SPY1D同类"影子代理"模式在火控系统上的应用，但实现明显更简单，
可能是未完成或占位。**待读完ActsManager后回来确认实际使用场景。**

## 5. 待续
- `ActsManager`(14.8KB) / `ActsWorld`(12.2KB) — 核心大文件
- `ActsChunkProvider`(6.1KB) / `ActsNetworkData`(6.1KB)

---

# ActsManager 精读（437行，ACTS系统的调度中枢）

## 6.【核心机制】setNetwork — "设备克隆"是ACTS系统的精髓

对CD连接的每种设备（对海雷达/NORA/SPY1D阵列/USC42/VLS/HML/SPG/CIWS/火炮...）
重复同一模式：
```
1. 读出设备当前的NBT数据(writeToNBT)
2. 按设备具体子型号(如OPS20/24B/28/SPS49，Mk158/159VLS)创建同类型"空白"新Tile
3. 把NBT数据读回新实例(readFromNBT) —— 完成"深拷贝"
4. registerBlockTile(...) 注册进ActsWorld
5. 加入newNetworkData对应列表
```

**这是"训练沙盒能1:1复刻主世界战斗系统状态"的核心机制**——不是引用主世界对象，
而是**通过NBT序列化做完整深拷贝**，在ACTS世界重建出行为完全独立、但初始状态
与主世界一致的设备副本。训练操作(开火/探测/拦截)完全隔离在ACTS世界，不影响
主世界真实设备状态。

**关键印证**：
- `ActsUYK43_SPY1D`(多对一代理)在此被实际构造——主世界配置SPY-1D阵列时，ACTS
  世界创建聚合代理统一管理克隆出的雷达面
- `ActsGunNetwork`在此被实际使用——火炮的FCS被克隆后包装进ActsGunNetwork挂到
  克隆炮塔Tile上

**明确的未完成缺口**：`when(火炮类型){ 1 -> throw NotImplementedError(...) }`——
某种武器类型（据WhenMappings枚举顺序推测可能是CIWS或mk137/mk141发射器）在ACTS
克隆逻辑里**完全没实现**，训练场景若尝试克隆此类武器会直接崩溃。**这是acts模块
第一个明确的"未完成会导致崩溃"的缺口**，与network.other发现的CDResult缺口同类。

## 7. startActs / stopActs — 训练模式进入/退出

```
startActs(tileACTS):
    if CD当前是NormalNetworkData(非ACTS模式):
        创建ActsWorld; setNetwork()克隆所有设备
        配独立的ServerEntityRadarAccess(全新雷达追踪器，与主世界完全分离)
        清空CD的火炮LIId/发射项列表(进入训练前重置实际交战数据)
        CD.setActsMode(ACTS)
        雷达数据订阅关系从主世界转移到ACTS世界
        actsChannels[坐标]=newWorld(全局注册)
        手动触发WorldEvent.Load(给ForgeInternalHandler等原版监听器"世界加载"信号)

stopActs(tileACTS):
    (仅当"tileACTS所在世界不是ActsWorld"时执行 —— 见下方疑点)
    清空ACTS网络数据; CD发射项/火炮容器清空; CD.setActsMode(Normal)
    雷达订阅转回主世界; actsChannels.remove(...)
    DemoEntity.removeAllDemoEntities(...); tileACTS.setActiveActsWorld(null)
```

## 8.〔疑点，待验证〕stopActs的判断条件疑似反直觉

```kotlin
if (tileACTS.func_145831_w() !is ActsWorld) { /* 执行停止逻辑 */ }
```
字面意思"如果tileACTS所在世界**不是**ActsWorld，才执行停止清理"，读起来反直觉。
两种可能解释：
1. 反编译artifact（同Vec3IRange.contains模式，需字节码验证）
2. 语义合理：`tileACTS`（控制开关）本身固定放在主世界，不会跟随进入它创建的
   ActsWorld，所以"tileACTS.world不是ActsWorld"即"tileACTS仍在主世界"就是能
   执行停止操作的正确前提条件
   **待读完ActsWorld本体、理解tileACTS与ActsWorld空间关系后判断，暂不视为bug。**

## 9. 待续
- `ActsWorld`(12.2KB) — 核心大文件，ActsManager创建出的世界对象本体
- `ActsChunkProvider` / `ActsNetworkData`

---

# ActsWorld 精读（464行，Minecraft引擎级深度定制）

## 10.【关键发现】"10区块打包"——160格边长的自定义空间分区

```kotlin
chunk10X = floor(entity.x / 160.0)   // 160 = 16(标准Chunk边长) × 10
chunk10Z = floor(entity.z / 160.0)
```

**Minecraft标准区块16×16格，ACTS世界用160×160格的空间分区**——把10×10=100个
标准区块打包成一个"超级区块"管理（这正是`Acts10ChunkData`命名里"10"的含义）。

**这是为大尺度军事场景专门优化的空间索引方案**：舰船/雷达探测范围/导弹飞行
距离动辄几千甚至上万格，若用标准16格区块索引，实体查询、加载/卸载判断开销
会随场景尺度暴涨。用160格粗粒度分区大幅减少需维护的"区块"数量——**专门针对
"超大尺度海战场景"需求做的性能优化，工程深度很高的定制**。

## 11.【解谜】FloorHeight — ACTS世界的"人造地板"，及DemoEntity坐标之谜的解答

```kotlin
func_72933_a(from, to):  // 直线碰撞检测（子弹/视线检测）
    if from.y > FloorHeight && to.y <= FloorHeight:
        插值计算穿过FloorHeight平面的交点 → 返回碰撞点

func_72945_a(entity, boundingBox):  // 碰撞箱检测
    collidingBoundingBoxes.add(从(x1,FloorHeight-2,z1)到(x2,FloorHeight,z2)的箱子)
    // 在FloorHeight下方2格处人为放置一个无形"地板"碰撞箱
```

**解开了RequestSpawnDemoEntity里`DemoEntity(actsWorld, x=10000, y=5000, z=10000)`
坐标的含义**：ACTS世界**没有真正的地形**（不是标准Minecraft方块堆出的地面），而是
用一个数学意义的水平面`FloorHeight`，直接在物理引擎层面模拟"地板"，实体掉落到
该高度就被挡住——不需要真的用方块铺出几万格见方的地面（临时训练场景没必要）。
`y=5000`这类坐标也解释清楚了：**ACTS世界"地面"设在很高的Y值，给上方留出足够
大的自由飞行空间**，让舰艇模型/导弹弹道/雷达探测这些需要"大尺度三维空间"的场景
自由展开，不受Minecraft原版最高256格世界高度限制。

## 12. 方块交互能力保留

`func_147453_f`（邻居方块变化通知）与标准Minecraft的`notifyBlocksOfNeighborChange`
逻辑基本一致——**说明ACTS世界虽是轻量化定制，但保留了核心方块交互能力**（玩家
依然可以在训练场景放置/操作设备方块，红石/连锁更新逻辑正常工作）。

## 13. 区域完整性检测（基于自建160格分区）

```kotlin
func_72904_c(范围):
    遍历该范围覆盖的所有"10区块"坐标
    if 任意一个不存在: 返回false(区域不完整)
    全部存在才返回true
```
"判断空间范围是否已完整加载"的检测逻辑，基于自定义160格分区，非原版16格逻辑
——**进一步确认ACTS世界区块系统是完全独立自建的并行实现，不是简单包装原版逻辑**。

## 14. Acts模块精读总结

**技术水准评价**：ActsWorld是目前发现的**技术含量最高的Minecraft引擎级定制**——
自定义160格空间分区索引、数学平面地板替代真实地形、深拷贝设备克隆机制、
"多对一代理"聚合复杂协同系统。这套"轻量级训练世界"实现比标准Minecraft维度
系统更适合超大尺度海战场景，是原作者工程能力的又一次有力证明（继CD拦截解算、
LaunchingItem统一抽象、Cable端口协议、CoreMod字节码注入、雷达编队聚类算法之后
第八个证据）。

**已确认结论**：
1. 火炮类型克隆的NotImplementedError缺口（ActsManager.setNetwork）
2. **stopActs判断条件已用javap字节码证实为真实逻辑，非反编译artifact，非bug**
   （见下方补充说明）

## 20.【债务清偿】三处遗留疑点的最终核查结果

**IGunNetwork/ActsGunNetwork调用点**：`grep`确认只有一处调用
`var48.setGunNetwork(ActsGunNetwork(var50))`（ActsManager.setNetwork内），
与此前"火炮FCS克隆后包装进ActsGunNetwork挂到克隆炮塔"的推测完全一致，
`IGunNetwork`确认只是一个简单标记接口。

**ActsExplosion调用点**：仅一处，`ActsWorld.kt:159`
`ActsExplosion(this, p_72885_1_, ...)`，替换了原版`World.newExplosion`。
确认是`ActsWorld`重写爆炸创建逻辑的定制类。具体抑制了原版爆炸的哪些副作用
（破坏方块/触发全局事件等）仍需对比`doExplosionA`完整实现，留待需要时再深挖。

**stopActs判断条件——javap字节码证实为真实逻辑，非bug**：
```
15: aload_2
16: instanceof #92   // class ActsWorld
19: ifne 183          // 若"是"ActsWorld实例(true) → 跳到183(方法末尾，不执行清理！)
22: ...(执行完整停止清理流程)...
```
**含义**：只有当`tileACTS`所在世界**不是**ActsWorld时（即tileACTS仍在主世界），
才执行stopActs的清理逻辑；若tileACTS所在世界已经是ActsWorld（异常情况），直接
跳过、什么都不做。**这确认了"tileACTS作为控制开关，正常应始终待在主世界，不
会跟随进入它创建的训练世界"这一设计意图**——是合理且必要的前置校验，防止在
错误上下文里重复执行清理逻辑，**非bug，也非反编译artifact**（此处是纯粹的
`instanceof`+`ifne`跳转，不涉及循环边界重构，未踩到Vineflower的已知缺陷）。

**待续（如需要）**：ActsChunkProvider（区块管理细节）、ActsNetworkData（网络
数据结构）、datalink模块本体（Link11距离阈值等）

---

# ActsChunkProvider + ActsNetworkData 精读（acts模块收官，9/9文件全部完成）

## 15. ActsChunkProvider — "阉割版"区块提供器的完整实现

```kotlin
class ActsChunkProvider(worldObj) : IChunkProvider {
    loadedChunkHashMap: LongHashMap   // 坐标编码成Long做key，标准区块索引技巧
    blankChunk: EmptyChunk            // 未加载区域的"空区块"占位符

    getChunkFrom10ChunkCoords(x,z) / _WithCreate / chunk10Exists  — 超级区块查询/创建
    func_73158_c / func_73154_d — IChunkProvider要求的标准"取Chunk"，内部换算
        原生chunk坐标/10为超级区块坐标，检查/创建后包一层ActsConnectChunk返回

    大量方法显式短路为false/null/空实现：
        存盘(func_73151_a) → false
        是否有未处理任务(func_73156_b/c) → false
        生成刷怪列表(func_73155_a) → null
        寻找特定结构(func_147416_a) → null
}
```
**证实ActsChunkProvider是"阉割版"区块提供器**——只实现ACTS真正需要的部分（实体
归属哪个超级区块、方块/TileEntity读写），把存盘/地形生成/刷怪/结构生成这些标准
Minecraft世界功能全部**显式禁用**。完全符合"轻量训练沙盒"定位——不需要存档、
地形、自然生成怪物，原作者干脆利落地全部短路掉，避免不必要开销。

## 16.〔防御性编程细节〕Acts10ChunkData.addEntity的坐标校验

```kotlin
addEntity(entity):
    校验entity计算出的超级区块坐标是否等于this.chunk10X/Z
    if 不匹配: Logger.warn(...); Thread.dumpStack()  // 打印完整调用栈！
    触发EnteringChunk事件(兼容原版mod的区块进入事件监听)
    标记实体归属该超级区块
}
```
**`Thread.dumpStack()`是比普通日志更激进的调试手段**——专门用于开发阶段捕捉
"实体被加入错误超级区块"的逻辑错误，触发时打印完整调用栈方便定位坐标计算的
出错位置。说明原作者预料到自定义空间索引的坐标计算可能出错，主动加了运行时
断言式校验。**值得重写时保留这个防御性编程习惯**——自建空间索引系统里坐标
计算错误是最容易发生也最难调试的bug类型。

## 17.【架构确认】ActsNetworkData是IASMNetworkData的可插拔实现——策略模式

`ActsNetworkData`是`ActsManager.setNetwork`克隆出的所有设备的集中存放处，与
主世界的`NormalNetworkData`(挂在CD上)是同一接口`IASMNetworkData`的另一实现。

**这印证了一个重要架构设计**：CD的"当前网络数据"是可插拔的——平时是
`NormalNetworkData`(挂载主世界真实设备)，进入训练模式后整个替换成
`ActsNetworkData`(挂载ACTS世界克隆设备副本)。**CD核心拦截解算代码完全不需要
区分"现在是否训练模式"**，因为两种情况下拿到的都是同一接口`IASMNetworkData`，
只是背后具体设备集合不同。**干净的策略模式应用，解释了ACTS系统为何能"无侵入"
接入**——不需要在CD核心逻辑里到处加`if(isActs)...else...`分支判断。

其余计算属性（surfaceRadarEnabled/noraEnabled/usc42Enabled/listSPY1D_ON/
spy1DAng/tileOtoM127mms等）是标准数据访问层代码，延续toolStruct的集合处理
风格（filterIsInstance筛选特定子类型），无新架构信息。

## 18. acts模块精读100%完成总结

**9/9文件全部精读完毕**：IGunNetwork, ActsGunNetwork, ActsConnectChunk,
ActsUYK43_SPY1D, ActsExplosion, ActsManager, ActsWorld, ActsChunkProvider,
ActsNetworkData。

**最终技术评价**：acts模块是全项目工程深度最高的子系统之一——自定义160格
空间分区索引、FloorHeight数学平面地板、NBT深拷贝设备克隆、多对一代理聚合、
IASMNetworkData可插拔策略模式、坐标计算的防御性断言。这是Minecraft引擎级别
的深度定制，不是简单的"另一个维度"或"数据镜像"。

**已知问题清单（acts模块）**：
1. 火炮类型克隆的NotImplementedError缺口（ActsManager.setNetwork）
2. stopActs判断条件疑似反直觉（未定性为bug还是合理设计，需进一步验证）

## 19. 下一步（按"模块全读完再切换"的新规则）
- `datalink`模块本体（Link11协议实现，含距离阈值等具体细节）—— 与已读的
  network.link11呼应，是最自然的下一站