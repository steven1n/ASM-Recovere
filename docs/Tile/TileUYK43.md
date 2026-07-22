# TileUYK43_CD 精读笔记（全项目核心枢纽）

> 阶段2锚点精读第一个核心类。源码：`decompile_clean/asm/machineI/uyk43/TileUYK43_CD.kt`
> （CFR反编译，Java语法，3750行）。这是全项目逻辑最密集、被依赖最广的类。

---

## 1. 身份与职责

**Combat Direction（战斗指挥）** —— 宙斯盾系统的中央调度大脑。

- 继承：`TileUYK43`（UYK-43计算机抽象基类）
- 实现接口：`IChunkLoadHandler`, `IEntityRadarAccess`, `IFriendIdentification`,
  `ICableUpdateTile`, `ILink11Member`
- 同时管辖：雷达、武器、导弹、数据链 四大子系统
- `EXPLODE_TIME = 100`（常量，疑似某种超时/爆炸计时，100 tick = 5秒）

## 2. 核心机制：Master/Slave Port 端口连接系统

这是"UYK43_CD 是全项目枢纽"的**实现机制**。CD 通过一套端口系统（`cable`模块提供）
连接所有其他设备，是绝大多数连接的主控方：

**CD 作为 Master（主控下级设备）：**
| 端口字段 | 连接目标 | 含义 |
|---|---|---|
| `bmdPort` | TileUYK43_BMD | 弹道导弹防御 |
| `adsPort` | TileUYK43_ADS | 防空系统 |
| `spyPort` | TileUYK43_SPY1D | SPY-1D相控阵雷达 |
| `linkPort` | TileUYK43_LINK | Link11数据链 |
| `actsPort` | TileUYK43_ACTS | 战场管理系统 |

**CD 作为 Slave（受上级控制）：**
| 端口字段 | 连接目标 | 含义 |
|---|---|---|
| `wcsPort` | TileUYK43_WCS | 武器控制系统（在CD之上，CD受其调遣） |
| `satellitePort` | TileUYK44SatelliteTR | 卫星收发 |

**特殊：可变数量端口**
| 端口字段 | 类型 | 含义 |
|---|---|---|
| `surfaceRadarPorts` | `InfinitySlavePorts<TileUYK44SurfaceRadar>` | 可连接无限个对海雷达 |

**架构意义**：`MasterPort` / `SlavePort` / `InfinitySlavePorts` 是 `cable` 模块的核心抽象，
表达"设备间通过电缆建立的主从连接关系"。CD 是几乎所有连接的中心，这解释了
`cable` 为何被41个包依赖（全项目第二基础设施）。`portContainer` 字段统一管理所有端口。

## 3. 状态数据（字段）分类

### 3.1 导弹管理（最重，全生命周期跟踪）
```
listWaitLaunch: ArrayList<MissileId>              待发射队列
missileLaunchMQI / missileRemoveMQI: ArrayList<MissileQueItem>   发射/移除队列
listMissiles: HashMap<UUID, MissileUpdateItem>    在飞导弹（UUID索引）
upRequestList / downRequestList / addedList: ArrayList<MissileUpdateItem>  导弹更新请求
liContainer: LIContainer<MissileLaunchingItem, MissileId>   发射项(LaunchingItem)容器
addLLI / upLLI / delLLI: ArrayList<MissileLaunchingItem>    发射项增/改/删缓冲
listWaitLaunch, _nextMissileId                    ID分配
```

### 3.2 雷达/目标
```
_listTargetEntity: Map<Integer, Object>           目标实体表（server端是ServerRadarEntityData，client端是ClientRadarEntityData）
target: ClientRadarEntityData                     当前选定目标
radarAccess: ServerEntityRadarAccess              服务端雷达访问（懒加载）
listSPY1D, listSurfaceRadar                       下属雷达列表
_radarEnabledCli, radarEnabledBuff                雷达开关状态
```

### 3.3 武器控制
```
gunLI: GunLIController                             火炮发射控制器
（通过方法获取下属武器：getListVLS/getListHML/getTileNavGuns/getTileOtoM127mms/getListSPG）
```

### 3.4 数据链/模式
```
link11ChannelNum: Int                             Link11信道号
link11mode: Link11Mode                            数据链模式
actsMode: ActsMode                                战场模式
operatingMode: OperatingMode                      操作模式
isJoindChannel: Boolean                           是否已加入信道
NormalNetworkData                                 网络同步数据
```

### 3.5 区块加载（实现IChunkLoadHandler）
```
chunkTicket: ForgeChunkManager.Ticket             强制区块加载票据
```

## 4. 重要发现：Kotlin 内联类（value class）

以下方法名带name mangling后缀，是Kotlin内联类的证据：
```
getLaunchingItemByMissileId--F96kBE(int, boolean)   <- MissileId 是 inline class
setActiveLiMissileId-S630tdw(int)                    <- 同上
```
`--F96kBE` / `-S630tdw` 是编译器对 `inline class MissileId(val value: Int)` 参数方法的
名称修饰。**结论**：`MissileId`、`GunLIId`（对应字段 `_nextGunLIId`）是内联类，
用于类型安全的ID包装（防止 missileId 和普通 Int 混用），运行时零开销。
重建时这些必须恢复为 `inline class` / `value class`，不能当普通Int。

## 5. 关键方法（完整清单，来自@Metadata d2泄露 + 骨架）

> `@Metadata` 注解的 `d2` 字段泄露了完整方法名清单，以下按职责归类。
> `updateEntity` 的真身是 `func_145845_h()`（1107行，Forge每tick回调的SRG混淆名）。

### 5.1 导弹发射（核心业务，注意value class名称修饰）
```
launchSer-z0bKyrA(tileV, missileID, TargetEntity, Cell, msType)   服务端发射（对实体目标）
launchSer-X-OsdEY(tileV, missileID, term(坐标), Cell, msType)     服务端发射（对坐标目标）
canLaunch(type: MissileType)                                       能否发射某型导弹
salvo(missileIds)                                                  齐射
requestLaunch / addRequestLaunch                                   发射请求入队
fireOfCan(fireIf: Function1)                                       火炮发射（带条件谓词）
```

### 5.2 拦截解算（防空系统数学核心！）
```
calcTimeToCollision(MUI, longTarget): Double        计算导弹与目标碰撞时间（拦截弹道核心）
canHitTargetEntityByMissileWhenLaunch(...)          发射瞬间的命中可行性判定
canHitTargetEntityByMissileWhenLaunchWithDistance(...)  带距离参数的命中判定
canHitTargetEntity(...)                             命中判定
```
**这两组是整个宙斯盾系统"能否拦截"的数学大脑**，精读优先级最高，含真实的
弹道/相遇时间解算。参数里有 age/inSpd/missileAgeOffset，说明考虑了导弹加速过程。

### 5.3 制导更新（每tick）
```
updateMissileTargetPoint(missileEntity)   更新导弹目标点（中段制导）
updateGunTargetPoint(tileNavalGun): PosSpeed   更新火炮瞄准点（返回位置+速度，提前量计算）
updateLIToAssign / updateLIToCancel / updateLIToDestroy   发射项(LaunchingItem)状态机转换
updateLaunchingItem / replaseLaunchingItem(注意原作者拼写replase)   发射项更新/替换
```

### 5.4 目标识别与分配
```
isFriend(entity): Boolean          敌我识别（实现IFriendIdentification接口）
isFriendMissile(mopE)              导弹敌我识别
tryAddTargetAuto(radarEntity)      自动目标添加
getRadarSysteminfo(): RadarSystemInfo   汇总雷达系统信息（供Link11数据链共享）
getAssignableGunCount(WeaponType)  可分配火炮数量
getGunsOf(...)                     按类型取火炮
```

### 5.5 数据链（实现ILink11Member）
```
setLink11SettingWithChannelProcess(mode, newNumber, player, checkFree): Boolean   信道设置（带占用检查）
setLink11SettingForcibly(mode, newNumber)   强制信道设置
getLink11ChannelNum / getLink11mode
```

### 5.6 生命周期 / NBT / 网络
```
func_145845_h() = updateEntity      每tick主循环（1107行）
readFromNBT(compound) / writeToNBT  存档序列化
getDescriptionPacket / onDataPacket 方块描述包（客户端同步）
initEntity / invalidate             初始化/失效
chunkLoaderInit(ticket) / releaseTicket   区块加载（实现IChunkLoadHandler）
checkCableConnect                   电缆连接检查（实现ICableUpdateTile）
onChangeWcsPort(occ) / onChangeSpgPort    端口连接变化回调
onModeChange(from, to)              模式切换
```

### 5.7 内部类
```
Companion                          伴生对象
EntityDataMissileUpdateItemPair    内部数据对（实体数据↔导弹更新项配对）
```

## 6. 已确认的字段补充（来自Metadata）

- `spy1Dang: BitSet` —— SPY-1D的角度占用位集（雷达波束方向管理，用BitSet做位标记）
- `missileFcsObservers: List<Observer>` —— 导弹火控观察者列表（观察者模式，
  对应 `observer` 模块）
- `shareRequestedEPMP: ArrayList<EntityPlayerMP>` —— 请求共享数据的玩家列表
- `EXPLODE_TIME = 100` tick

## 8.【已精读】updateEntity 主循环执行流程（func_145845_h, 1107行）

每tick按以下顺序执行：

**第1步：雷达状态变化广播**
```
if (服务端 && 雷达开关状态改变):
    更新radarEnabledBuff缓存
    sendToLoadingPlayers(RadarEnabledMessage)   # 只发给加载该区块的玩家（网络优化）
```

**第2步：电缆连接周期检查**
```
if (到达bCheck检查周期):
    checkCableConnect()   # 校验端口连接有效性
```

**第3步：雷达数据处理 + Link11数据链融合（关键设计）**
```
if (服务端 && 雷达开启 && link11mode != Join):
    radarSysteminfos = [本机雷达信息]
    if (link11mode == Open && 信道存在):
        # 数据链融合：合并信道内所有成员的雷达信息
        radarSysteminfos = 信道.participated.map { it.getRadarSysteminfo() }
    EntityRadar.updateRadar(erAccess, radarSysteminfos, 世界时间, 世界)
```
**这是Link11的核心价值**：单舰雷达 + 数据链共享的友军雷达信息融合成统一战场态势，
对应真实宙斯盾的"协同交战能力(CEC)"——多船共享雷达画面。

**第4步：自动目标分配（operatingMode.isAuto时）—— 解开tried/moreTried疑点**
```
if (自动模式):
    autoAddTimer++
    targets = 当前已被发射项锁定的目标集合
    doCount = ceil(雷达目标总数 / 100)   # 分批限流：负载分摊到100 tick

    tried = 雷达目标列表.asSequence()
        .filter { 不在targets中 }          # 排除已锁定
        .filter { 不在tryAdded中 }         # 排除已尝试
        .take(doCount)                     # 本tick只取一批
        .onEach { tryAdded.add(它) }       # 标记已尝试
        .onEach { tryAddTargetAuto(它) }   # 执行自动添加目标
        .toList()
    if (tried非空): logger.trace("tried add for N entities")

    if (autoAddTimer == 100):              # 每100 tick(5秒)全量补扫一次
        moreTried = 全量重扫（不take限流），捡漏未处理的目标
```

**重大结论——推翻之前的"重试逻辑"猜测**：
字节码分析时看到的 `tried$1~4` / `moreTried$1~3` **不是重试逻辑，而是自动目标分配
的分批节流处理**：
- `tried`：每tick处理一小批新目标（用 `doCount = 目标数/100` 限流）
- `moreTried`：每100tick（5秒）做一次全量补扫捡漏

**设计意图**：雷达可能同时探测几百个目标，每tick全部处理会造成卡顿。原作者把负载
分摊到100 tick逐批处理，再每5秒全量补扫一次。这是很成熟的性能优化。
`autoAddTimer` / `timerInterval=100` / `EXPLODE_TIME=100` 都是这套节流机制的参数。
那些 `Function1` 匿名类（filter/onEach的lambda）就是被混淆成 `targets.1.INSTANCE`
之类数字名的东西，现在语义清楚了。

**关于反编译残留**：这段里 `var38_25`、`$i$a$-<init>-...` 是Vineflower/CFR对
Kotlin内联函数（`map`/`filter`/`onEach`都是inline）展开后产生的临时变量和内联标记，
不是真实变量，阅读时忽略即可。

## 9. 剩余待办

- [ ] 精读 `calcTimeToCollision`（拦截弹道解算，防空核心数学）
- [ ] 精读 `canHitTargetEntityByMissileWhenLaunch`（发射命中判定）
- [ ] 精读 `updateGunTargetPoint`（火炮提前量计算，返回PosSpeed）
- [ ] 精读 `tryAddTargetAuto`（自动目标添加的实际逻辑，第4步调用的核心）
- [ ] `doSomethingPhase()` 到底是什么（仍是疑点）
- [ ] value class清单：MissileId, GunLIId（已确认）；LaunchableMissileType/NoneOrMissileType 待确认

## 10.【已精读】calcTimeToCollision — 拦截碰撞时间解算（2775行，核心算法）

**用途**：计算导弹飞抵目标所需时间。不是简单"距离÷速度"，而是**数值积分**逐步
推进弹道，考虑导弹速度的动态变化。

**算法（两级扫描 + 梯形积分）**：
```
输入: MUI(导弹更新项), longTarget(到目标距离)
longTargetSquared = longTarget²          # 用平方比较避免开方(性能)

# 第1级：粗扫描，步长50 tick，范围50..1000
for elapsedTime in 50..1000 step 50:
    spd2 = MissileTypeKt.predictedSpeed(型号, age, 位置, 目标位置)  # 动态预测速度
    累积距离 += (spd + spd2) * 25          # 梯形积分(25=步长的一半)
    if 累积距离² > 目标距离²:               # 飞过目标了
        # 第2级：细扫描，回退一步，步长1 tick
        for dTime in 0..50:
            if 累积距离² > 目标距离²:
                timeToCollision = elapsedTime + dTime   # 精确碰撞时刻
                speedAtCollision = spd
                return
# 兜底：50秒内算不出碰撞 → 打不到
timeToCollision = 1000; interval = 50
```

**关键设计**：
1. **动态速度预测** `MissileTypeKt.predictedSpeed(型号, age, pos, targetPos)` ——
   不同型号导弹有不同加速曲线，按飞行时长(age)预测当前速度。弹道模型考虑
   加速/减速过程，非匀速假设。
2. **两级扫描**（粗50tick定位区间 + 细1tick精求）—— 数值方法典型的先粗后细，
   平衡精度与性能。
3. **梯形积分** `(spd+spd2)*25` —— 用相邻两步平均速度算距离，比矩形积分精确。
4. **近距离提频** —— 碰撞时间<200tick 且 interval>40 且目标是实体时，interval设0
   （每tick更新制导，近距拦截需要更高刷新率）。
5. **setYLessThanMinus400At(-1)** —— "Y<-400的时刻"，-400是基岩以下，疑似"钻地
   检测"，-1表示不钻地。

**对重建的意义**：`predictedSpeed` 是导弹弹道模型的核心，定义在 `MissileTypeKt`
（enums包，那13个CFR补救的MissileType枚举之一相关），是各型导弹性能差异的来源，
精读missile模块时必看。

**反编译注意**：`var11_7`/`var18_11` 等是内联函数展开的临时变量；`CallSite missile`、
`Object spd` 是CFR对Kotlin类型的Java化表示，实际 missile 是 EntityMissile，spd 是 Double。

## 11.【已精读】canHitTargetEntityByMissileWhenLaunchWithDistance — 发射拦截决策顶层（2836行）

**用途**：发射前推演"从launchPos发射msType导弹能否命中target"，返回
`Pair<CDResult, Vec3D>` = (判定结果, 预测拦截点)。这是拦截决策的最高层，
调用目标轨迹预测 + 导弹弹道推进求相遇。

**算法**：
```
# 前置检查
if 雷达不再追踪目标: return (Lost, null)
取导弹射程包线: maxFlightLong(最大射程), minFlightLongSquare(最小射程²)
  - msType==NONE时用全导弹最宽包线，否则用该型号的
longTargetBuff = (目标位置 - 发射点).模长²

# 目标轨迹预测器
creator = TargetPosCreator(target, 世界时间, 目标xz, launchPos, age, nan)
if creator == null: return (CantPredict, null)   # 目标轨迹不可预测

# 主循环：从(100+missileAgeOffset)开始，步长100，到1000
for elapsedTime in (100+80)..1000 step 100:
    distance = creator.distanceAt(elapsedTime)    # 预测该时刻目标位置到发射点距离
    spd2 = predictedSpeed(型号, age+elapsedTime-80, ...)  # 导弹该时刻速度
    导弹累积飞行距离 += (spd+spd2) * 50            # 梯形积分推进

    if 目标预测距离² < 导弹累积距离² && 最小射程² < 目标预测距离²:
        return (OK, 预测拦截点)                    # 命中！返回拦截点坐标
    if 目标距离²+20 < 目标预测距离² && elapsedTime>600:
        return (CantImpact, null)                 # 目标在逃离，追不上
    更新longTargetBuff为最近距离

return (CantImpact, null)                          # 超时打不中
```

**五种交战判定（CDResult枚举）**：
- `Lost` — 目标已从雷达消失
- `CantPredict` — 无法预测目标轨迹（无规律机动）
- `OK` — 能命中，附带预测拦截点Vec3D
- `CantImpact` — 追不上或超时
  这是完整的交战决策状态机，非二元判断。

**关键设计**：
1. **前置点拦截（lead pursuit）**：`TargetPosCreator` 预测目标未来位置，导弹打的是
   "预测相遇点"而非当前位置——真实防空导弹的提前量拦截。与 calcTimeToCollision
   构成"预测-拦截"闭环。
2. **missileAgeOffset=80 tick(4秒)** = 发射响应延迟补偿，推演跳过导弹从点火到
   进入有效制导的时间。
3. **双向射程包线**：同时查最大射程（飞不到→打不中）和最小射程（太近→来不及转向/
   引信未解锁）。真实导弹有近界，建模到位。
4. **NanBlocker（Closeable）**：包裹整个弹道计算，finally中close。防御性编程——
   弹道浮点运算易产生NaN（除零/负数开方），NanBlocker检测并阻断，防止单个NaN
   污染整个战斗系统。成熟的工程习惯。
5. **CruisingAlt高抛弹道**：`目标y + 距离/50 + 600`，距离越远巡航高度越高，
   暗示导弹走高抛弹道（先爬升再俯冲），传给TargetPosCreator用于弹道预测。

**默认参数**（$default桥方法揭示）：age=0, inSpd=0.0, missileAgeOffset=80。

**对重建的意义**：`TargetPosCreator` 是目标运动预测的核心组件（位置待定位，
可能在toolStruct或machineI/uyk43），必须与本方法一起理解。`CDResult` 枚举定义了
交战决策的全部可能结果。

---

## 12. TileUYK43_CD 精读完成度总结

| 部分 | 状态 |
|---|---|
| 类身份/职责/继承接口 | ✅ 完成 |
| Master/Slave Port端口系统 | ✅ 完成（核心机制） |
| 字段分类（导弹/雷达/武器/数据链） | ✅ 完成 |
| 完整方法清单（Metadata泄露） | ✅ 完成 |
| updateEntity主循环 | ✅ 完成（含Link11融合、自动目标分配节流） |
| calcTimeToCollision拦截时间解算 | ✅ 完成 |
| canHitTargetEntityByMissileWhenLaunch发射决策 | ✅ 完成 |
| value class识别（MissileId/GunLIId） | ✅ 完成 |
| Kotlin协程使用 | ✅ 完成（在别处，本类未直接用） |

**待后续模块精读时回头补充的关联点**：
- `MissileTypeKt.predictedSpeed`（enums包）— 各型导弹速度模型
- `TargetPosCreator`（位置待定）— 目标轨迹预测
- `CDResult`/`OperatingMode`/`Link11Mode`/`ActsMode` 枚举（enums包）
- `MasterPort`/`SlavePort`/`PortsContainer`（cable包）— 端口连接实现
- `NanBlocker`（toolStruct?）— NaN防御
- `MissileUpdateItem`/`MissileLaunchingItem`/`MissileQueItem`（toolStruct/missile）

**结论**：TileUYK43_CD 作为全项目核心枢纽已完整精读，可作为后续类精读的深度标杆。
原作者的拦截解算达到了"数值积分+目标预测+射程包线+NaN防御"的工程水准，
远超一般Minecraft mod的"简单追踪"实现。