# Network 模块 — 核心/基类深度精读

> 精读来源：network/（4个核心文件：ByteBufOutputStream, KotlinUtilKt, PacketHandlerASM,
> TileEntityMessage）。这是全项目网络协议的调度中枢，揭示了一个此前未知的
> "世界套世界"(ACTS)寻址机制。

---

## 1. PacketHandlerASM.init() — 完整的66种Packet注册清单

一次性注册66种消息类型，可作为整个network子模块的功能地图（按Packet名反推子系统）：

- **导弹/发射管理**：LancingItemData*/LaunchingItem*/MissileLaunched/MissileExplode/
  MissileStare/RegDelMissile/MissileRequestSync/AddRequestTarget(Result)/ShowToastLIFireResult
- **火炮发射管理(GunLI)**：GunLancingItemData*/GunLaunchingItem*/GunManualFire*/
  GunMessage/SyncAutoWeapon（注意`Lancing`是`Launching`的笔误，全项目一致，
  是原作者习惯性错字，非随机）
- **雷达数据同步**：RadarDataNew/RadarDataUpdate/RadarEnabled/RequestRadarEnabled/
  ClearRadarData/AllyShare
- **Link11数据链**：RequestLink11Setting/SetLink11Setting/ShowToastLink11Channel(Nothing/TooFar)
- **Cable/电力**：CableUpdate/CableConnectionDataPacket/RequestCableConnectionData/
  Power/RPower/PowerCantChange/RotateONOFF
- **UYK43/UYK44/UYQ21模式**：UYKModeSet/UYK44ModeSet/RUYKMode/OperatingMode/
  RequestUYQ21ModeChange/ActsModeSet
- **LSD雷达显控台GUI**：LSDOperation/LSDGuiOperation/CTULShow
- **VLS操作**：SwitchVLSPage/WaypointUpdate
- **杂项/调试/UI**：RequestSpawnDemoEntity/SendChat/SetASMDebug/PositionSound/
  MSetSeat/DEAD/AngPitchYaw/NBTData/RequestNBTData/DebugShowConnections/DebugGetInfo

**这是目前对整个mod功能面覆盖最完整的清单**——每种玩家交互（切VLS页面、设Link11
信道、手动开火权限、雷达开关）都对应一个具体Packet，比模块地图更细粒度。

## 2.【重大发现】TileEntityMessage — "世界套世界"(ACTS)寻址机制

```kotlin
abstract class TileEntityMessage : IMessage {
    pos: Vec3I           // 目标TileEntity坐标
    actsPos: Vec3I?      // 可选：ACTS世界锚点坐标

    fun getWorld(ctx): World? =
        if (actsPos != null):
            # 先在当前世界找坐标actsPos处的TileUYK43_ACTS
            # 再从该ACTS方块取得它关联的"活动ACTS世界"
            actsTile.getActiveActsWorld()
        else:
            当前上下文世界(正常情况)
}
```

**此前完全没有文档记录的高级设计**：`acts`模块（之前只列为"世界级战斗系统管理"
但从未深入）实现了**"世界套世界"的寻址机制**——网络包默认操作发送方所在世界，
但若携带`actsPos`，会先定位主世界里的一个`TileUYK43_ACTS`方块，再从它取得一个
**独立的"活动ACTS世界"**，把操作重定向进去。

结合`enums.ActsMode`(`Normal`/`ACTS`)现在可以推断：**`ACTS`大概率是训练/模拟
子系统**，利用Minecraft的多维度(dimension)机制，在主世界之外开辟独立的"训练场
世界"，供CD的自动交战/训练系统演练而不影响主世界真实状态。解释了为什么CD有
`ActsMode`字段、为什么有`TileUYK43_ACTS`专门端口。**值得后续单独深挖`acts`模块**。

## 3.【线索闭环】KotlinUtilKt.sendPacketPlayersLoadingTheBlock

```kotlin
fun sendPacketPlayersLoadingTheBlock(message, block):
    找到block所在世界（若是ActsWorld，特殊处理定位回真正的服务端世界）
    HooksKt.getLoadingPlayersAt(playerManager, chunkX, chunkZ)   ← CoreMod注入的方法！
    只把消息发给正在加载该区块的玩家
```

**直接证实coreMod模块精读时的判断**——`PlayerManagerHookVisitor`/
`PlayerInstanceHookVisitor`注入的"查询区块观察玩家列表"方法，被network模块
直接调用，是`sendToLoadingPlayers`"按需网络同步"机制的最后一环。**从CoreMod的
字节码注入，到network的调用点，这条线现在完全闭环。**

同时再次出现"若目标世界是ActsWorld需特殊重定位"的处理，与`TileEntityMessage`
是同一套"世界套世界"机制的不同侧面。

## 4. 网络序列化工具函数库

`gzip()`/`gunzip()`（呼应cable模块的GZIP压缩同步）、泛型的`readList/writeList`/
`readCollectionTo/writeCollection`、`ByteBuf.readUTF8String/writeUTF8String`——
原作者自己封装的一套网络序列化工具库，比Forge/Netty原生API更方便复用。
重写时值得做一套类似的扩展函数集合（可以复用vector模块已写的序列化扩展作为起点）。

## 5. 待续
- `network.tileSync`（23文件，该子包最大，方块状态同步）
- `network.li` / `network.gunLi`（之前一直未明确含义，需深入）
- `network.radar` / `network.missile`（与CD拦截系统对接）
- `network.link11`（数据链协议本体）
- `network.other`（杂项，15文件）
- `acts`模块本体（"世界套世界"机制的实现细节，新确认的重要探索方向）

---

# network.li 子包精读（AddRequestTargetMessage, LancingItemDataUpdateToServerMessage,
# LaunchingItemDataNewMessage, LaunchingItemUpdateToCliMessage, ShowToastLIFireResult,
# WaypointUpdateMessage）

## 6.【悬案解开】network.li = LaunchingItem的网络同步包

`li`就是`LaunchingItem`的缩写。这个子包全部围绕`MissileLaunchingItem`的网络
同步：新增/更新/取消/摧毁/清空/开火/齐射等操作的Client↔Server往返。
`network.gunLi`大概率是同一模式换成`GunLaunchingItem`（待验证）。

## 7.【重大发现】AddRequestTargetMessage — CD"添加目标"的完整决策链

揭示了canHitTargetEntityByMissileWhenLaunch的**另一个使用场景**（此前只知道
它用于CD每tick的飞行中拦截判断）：

```
玩家点"添加目标" → onMessage(tileSC, target):
    if target是固定坐标: 直接 addLaunchingItem(坐标)
    else (target是实体):
        遍历所有导弹型号，用canHitTargetEntityByMissileWhenLaunch判断能否打中
        找到第一个OK的型号就停(找到能打的证据即可，不求最优)
        if isThereWeapon(): 强制OK（有武器就允许建项的兜底逻辑）
        if debug.addTargetLimitFreeEnabled: 强制OK（调试模式无视限制）
        if OK: addLaunchingItem(目标); 若自动模式则setMissileType()自动选型
```

**这把"能否命中"的拦截解算和"玩家操作是否被允许"的UI层决策连接了起来**——
之前只理解了纯粹的物理/数值解算，现在理解了它在游戏交互流程里的实际作用点。

## 8.【重大发现】setMissileType — 自动导弹选型算法（含一处脆弱设计）

```
setMissileType(li, tileSC):
    仅对 TargetKind.Planes(飞机类目标) 且敌方 才自动选型 —— 水面/潜艇目标
    未见对应的自动选型逻辑（可能压根没做，或走VLA反潜等别的路径）

    for missileType in 所有型号:
        if effectiveRange非空:
            dis = canHitTargetEntityByMissileWhenLaunchWithDistance(...).拦截点距离
            if dis²在missileType有效射程平方区间内: missileTypes.add(missileType)

    tileSC.updateLIToAssign(id, CollectionsKt.single(missileTypes))
```

**脆弱点**：`single()`要求集合**恰好1个元素**，0个或2个以上都会抛异常。若两种
型号（如SM-2与未来的SM-2Block4）的有效射程区间有重叠，同时满足条件时会直接崩溃。
**重写时的改进建议**：换成"选第一个匹配"或"按某种优先级/拦截概率选最优"，
不要用要求"恰好一个"的`single()`。

## 9. WaypointUpdateMessage — 印证TcTM训练靶弹的可编程飞行路径

```
只有 MissileLaunchingItemTcTM 类型才有 waypoints(路径点列表)
Add: 追加路径点   Del: 删除最后一个路径点
```

**新细节**：TcTM不仅是简化靶弹，还有**可编程飞行路径**——玩家可设定一串路径点，
模拟更复杂的来袭航迹（如规避机动），是相当用心的训练系统设计，强化了此前
"TcTM专为CD自动交战系统测试而设计"的判断。

## 10. 网络协议实现细节：GZIP压缩逐包应用

每个`TileEntityMessage`子类**自己**在`write()`/`read()`内调用`gzip`/`gunzip`，
不是在传输层统一处理。**重写建议**：可以考虑把压缩逻辑上提到`TileEntityMessage`
基类统一处理，减少每个子类的重复样板代码。

## 11. 待续
- `network.gunLi`（验证是否为GunLaunchingItem的镜像实现）
- `network.tileSync`（最大子包，方块状态同步）
- `network.radar` / `network.missile` / `network.link11` / `network.other`

---

# network.gunLi 子包精读（GunLancingItemDataUpdateToServerMessage,
# GunLaunchingItemDataNewMessage, GunLaunchingItemUpdateToCliMessage,
# GunManualFireLaunchMessage, GunManualFirePermissionMessage,
# GunShowToastTargetCantHit）

## 12.【印证】network.gunLi是network.li的镜像实现，但非机械复制

结构完全对应：
```
LancingItemDataUpdateToServerMessage  ↔  GunLancingItemDataUpdateToServerMessage
LaunchingItemDataNewMessage           ↔  GunLaunchingItemDataNewMessage
LaunchingItemUpdateToCliMessage       ↔  GunLaunchingItemUpdateToCliMessage
ShowToastLIFireResult                 ↔  GunShowToastTargetCantHit
```

但内部的`MissileLaunchSyncManual`枚举**并非同一套**——Gun版是私有定义的
`(Assign, Suspend, Cancel, Clean, Fire, ManualFire)`，比Missile版
`(Assign, Cancel, Destroy, Clean, Fire, FireRecommendingOnly, Salvo)`多了
`Suspend`(暂停)，少了`Destroy`(摧毁，炮弹无此概念)/`FireRecommendingOnly`
(自动模式特有)/`Salvo`(VLS齐射特有，炮塔不需要)。**说明原作者虽然用"镜像
设计"思路，但没有生搬硬套同一套枚举，而是按武器类型真实语义微调**——
"形似神不似"的良好设计判断，重写时应保留这种"共享抽象+各自定制细节"的模式，
而非强行统一。

## 13.【重大发现】人工瞄准手动开火：多玩家炮塔控制权协议

`GunManualFireLaunchMessage` + `GunManualFirePermissionMessage`揭示了此前完全
未知的"玩家争抢/独占炮塔控制权"机制：

```
玩家点"手动准备" → GunManualFireLaunchMessage(mode=Ready)
    服务端: realLI.manualReady(player, gun)
    → phase=ManualReady, 记录 manualFiringPlayer=该玩家

玩家点"手动开火" → GunManualFireLaunchMessage(mode=Launching)
    服务端: realLI.manualFire(player) → phase=ManualFire

权限协议(GunManualFirePermissionMessage)：
  服务端→客户端(authority=true): 授权打开"手动开火GUI"，记录本地
      CommonVars.gunManualFirePermission=该炮ID
  服务端→客户端(authority=false): 撤销权限（超时或被抢占）
  客户端→服务端(authority=false, 用于释放):
      **权限校验**：检查该炮当前操作者是否确为发消息的玩家本人
      是本人才释放（phase改回Ready），并回发ack确认
```

**这是一套完整的"人工瞄准占用/释放"协议**，服务端严格track"谁在操作这门炮"并
校验权限，防止非当前操作者的消息意外抢占/释放他人的炮塔控制权。暗示原mod支持
**多人协作，不同玩家可各自接管不同炮位手动瞄准射击**——此前完全未发现的多人
协作特性，值得在weapon/gui模块重写时保留这一设计。

## 14.【模式确认】single()脆弱写法再次出现，应作为重写时的统一规范项

`GunLancingItemDataUpdateToServerMessage`的ManualFire分支：
```kotlin
CollectionsKt.single(missileIds) as GunLIId  // 要求恰好1个元素，否则抛异常
```
与network.li的`setMissileType`同一脆弱模式。**这是跨越多个模块反复出现的
原作者习惯**——重写时建议统一规范：对所有来自网络的、期望长度为1的集合，
显式做长度校验并给出合理的错误处理/日志，而非依赖`single()`抛异常崩溃。

## 15.【已知反编译artifact，无需重复验证】

`read()`方法里的`for (var74 in var61..var71)`（var71=0）循环，与此前用javap
验证过的`Mat3x3D.pow()`/`getXSpeedAverage`是同一种Vineflower循环resugar缺陷
（正常的`for(i=0;i<size;i++)`被错误渲染成"反向死区间"形式）。基于已验证的两个
案例结论，此处直接判定为同理的反编译显示问题，是正常的升序集合读取，非bug，
不需要再单独用javap验证。

## 16. 待续
- `network.tileSync`（最大子包，23文件，方块状态同步）
- `network.radar` / `network.missile` / `network.link11` / `network.other`

---

# network.tileSync 子包精读（第一批：18个简单状态同步消息）

## 17. 统一设计模式：Request/Response配对

```
RequestRadarEnabledMessage → RadarEnabledMessage(广播)
RequestCableConnectionDataMessage → CableConnectionDataPacketMessage
RequestNBTDataMessage → NBTDataMessage
RPowerMessage(RequestPower) → PowerMessage(广播)
RUYKMode(RequestUYKMode) → UYKModeSetMessage/UYK44ModeSetMessage(按TileUYK43/
  TileUYK44类型分派)
```
一致的"客户端请求当前状态，服务端权威计算后广播结果"范式。**重写建议**：抽象成
`RequestMessage<T>`/`ResponseMessage<T>`基类对，减少每个具体类重复"读tile、判
type、返回结果"的样板代码。

## 18.【重大发现】PowerMessage — 电力系统真实运作机制 + 值得学习的容错设计

```
onMessage(message, ctx):
    if tileEntity不是IPower: 报错返回
    旧状态 = tileEntity.power
    try:
        tileEntity.power = 请求的新状态
        if 设置后真的变成了新状态:
            通知方块更新; 广播最终状态给所有玩家
        else if tileEntity是IPowerControlledByUser:
            # 设置了但没生效(如未通电/被电缆网络约束)，且该设备"受用户控制"
            单独告知发起者："这个电源改不了"(PowerCantChangeMessage)
    catch (PowerCantChangeException):
        # 业务规则主动拒绝
        若IPowerControlledByUser，同样发PowerCantChangeMessage(携带具体原因文本)
    最后总是广播一次PowerMessage —— 不管改没改成功，把"当前真实状态"广播给所有人
```

**解开了PowerCategory一直悬而未决的运作机制**——电力系统不是简单开关，而是
"尝试设置→验证是否真生效→失败时给出明确反馈"的健壮流程。`IPower`(通用电源
接口)与`IPowerControlledByUser`(该设备电源是否由用户直接控制)是两层接口设计——
不是所有IPower设备都能被用户手动开关（有些设备供电完全由自动电力网络决定）。

**值得学习的容错设计**：`PowerCantChangeException`不是让请求静默失败，而是
**捕获后转化成明确的、面向发起者的反馈消息**（携带具体原因），配合"无论如何都
广播真实状态"的兜底，保证客户端UI状态**最终与服务端真实状态一致**（eventual
consistency），不会出现"客户端以为开了但服务端其实没开"的显示错乱。重写时值得
在其他状态同步场景复用这个"try+验证+失败反馈+兜底广播"的模式。

## 19. 按需广播 vs 全服广播的区分

```
UYKModeSetMessage → sendPacketPlayersLoadingTheBlock (只发给观察该区块的玩家)
OperatingModeMessage / PowerMessage / RotateONOFFMessage → sendPacketAll (全服广播)
```
再次印证coreMod的"查询区块观察玩家"机制的实际使用场景——UYK-43/UYK-44的模式
切换是局部GUI状态，不必广播全服；但CD的操作模式(OperatingMode)变化影响整个
战斗系统行为逻辑，值得全服广播。原作者对"谁需要知道这个状态变化"做过明确区分。

## 20. MSetSeat — 多人协作的座位分配机制

`seatId == -1`表示"任意座位"，否则指定具体座位号。呼应`network.gunLi`发现的
"多人协作操作武器系统"设计主线——多操作台设备（如UYK-44）支持多人分别落座、
各自视角操作。

## 21. 待续
- `LSDOperationMessage` / `LSDGuiOperationMessage`（两个大文件，雷达显控台核心逻辑）
- `network.radar` / `network.missile` / `network.link11` / `network.other`

## 22.【重要设计模式】LSDOperationMessage / LSDGuiOperationMessage — 网络层的命令模式

```kotlin
sealed class Operation {
    abstract fun write(buf: ByteBuf)   // 自己知道怎么序列化自己
    abstract fun run(lsd: TileLSD)      // 自己知道被接收后要执行什么
    companion object {
        fun read(buf): Operation = when(buf.readByte()) { 0->Pause; 1->Restart; ... }
    }
}
```

**不是"一个消息类对应一种操作"，而是把多种操作全部塞进同一个外壳Message里，
靠内部的Operation密封类区分具体行为**——命令模式在网络协议层的应用。每个
Operation子类既是数据(参数)也是行为(run里直接调用对应方法)。

**好处**：新增一种LSD操作只需新增一个Operation子类，**不需要在PacketHandlerASM
里注册新的Packet ID**——比network.li/gunLi那种"每种操作一个独立Packet类"的做法
更节省Packet ID资源，也更容易扩展。**值得在重写时推广**：凡"同一TileEntity的
多种细粒度操作、不需要独立网络包序号"的场景，都应该用这种"一个外壳Message +
内部sealed class Operation"模式，而非每个操作单独注册Packet。

## 23.【悬案解开】LSD雷达显控台完整操作面板 + 录制回放系统交互

**LSDOperationMessage.Operation**（客户端→服务端，操作TileLSD）的7种操作：
```
Pause / Restart / Speed(speed)                    — 播放控制(暂停/重启/调速)
OpenShowRadarOnly                                  — 切换到"仅显示实时雷达"
OpenRecordingRadar                                 — 开始录制雷达数据
OpenRecordedRadar(name)                            — 按名字打开已保存的录像
ShowRecordedDataNames                              — 请求列出所有已保存录像
```

**印证并具体化了radarEntity/recording子系统的完整用户交互**——LSD显控台不只是
"看实时雷达"，还是一套完整的**"雷达录像机"**：录制、回放、暂停/调速播放、
按名字管理多个录像。之前只从`RadarDataRecorder`类名猜到存在，现在确认了具体
操作面板设计。

**LSDGuiOperationMessage.Operation**（服务端→客户端，配套反馈）：
```
RecordedDataNames(names)                — 服务端把查到的录像列表返回GUI显示
ToastMaximumRecordingTimeHasReached      — 录制时长到上限的提示
ToastEndOfRecordHasReached               — 回放到录像结尾的提示
```

两个方向合起来是完整的"录像机"UI交互协议：请求列表→展示列表→选择播放→
边界情况弹提示。此前完全没有具体细节的子系统，现在通过网络协议层完整还原
了用户体验设计。

## 24. GZIP压缩规范的再确认

即使只传输一个字符串列表（录像名字），`RecordedDataNames`依然用gzip压缩——
巩固"但凡是列表/集合类数据就默认走压缩通道"是这个mod网络层一以贯之的编码规范。

## 25. network.tileSync 精读收尾

至此tileSync子包（23个文件）全部精读完毕。核心收获：
1. Request/Response配对模式（可抽象为通用基类对）
2. PowerMessage的"try+验证+失败反馈+兜底广播"容错模式（值得复用）
3. 按需广播vs全服广播的性能区分
4. LSD Operation的命令模式（值得推广的网络协议设计）
5. 雷达录制回放系统的完整交互还原

## 26. 待续（network模块剩余）
- `network.radar` / `network.missile` / `network.link11` / `network.other`
- `acts`模块本体（"世界套世界"机制的实现细节）

---

# network.radar 子包精读（AllyShareMessage, ClearRadarDataMessage,
# RadarDataNewMessage, RadarDataUpdateMessage）

## 27.【巧妙技巧】哨兵值编码代替可空标记字节

```kotlin
MAX_VEC3I = Vec3I(Int.MAX_VALUE, Int.MAX_VALUE, Int.MAX_VALUE)
// 写: if (pos != null) writeVec3I(pos) else writeVec3I(MAX_VEC3I)
// 读: pos = readVec3I(); if (pos == MAX_VEC3I) pos = null
```
**用业务上不可能出现的坐标值（整个世界不可能有Int.MAX_VALUE坐标）复用值本身
的编码空间表达"空"**，省去额外1字节的null标记开销。在高频同步的雷达数据包里
积少成多。**重写时可选择性采用**（如果追求字节效率；也可以选更直白的显式
boolean标记，取舍看优先级）。

## 28.【核心机制】全量同步(New) vs 增量同步(Update)

```
RadarDataNewMessage    — 全量：entityList(全部目标)+debugPoints(全部调试点)+搜索位置
RadarDataUpdateMessage — 增量：addEntityList(新增)+upEntityList(更新)+
                          delEntityList(仅track号，移除)+updateMap(调试点增删改)
```
**是ServerEntityRadarAccess三个观察者事件(onAdd/onModification/onRemove)在
网络层的落地**——服务端雷达数据变化被归拢打包成周期性的RadarDataUpdateMessage，
而非每次变化单独发包。RadarDataNewMessage是客户端首次连接/数据被清空后的全量
快照。标准的"全量+增量"同步范式。

**待留意的写法**：`onMessage`里对`addEntityList`做了两次遍历（先addRadarEntity，
再entity.update(entity)"用自己更新自己"）——推测`update(self)`内部除同步字段外
还触发"数据到位后的初始化副作用"（如首次计算历史缓冲区、触发观察者通知）。
**重写时不要简化成一遍循环**，除非验证过合并安全。

## 29.【重要发现】AllyShareMessage — 敌我识别变更触发即时自动交战判断

```
onMessage:
    找到对应radarData和目标entity; setDataUpdate(true)
    if entity是Single: 同步EntityBasicInfo; 转发给shareRequestedEDP订阅者
    更新目标Ally状态
    if 服务端 && CD自动模式 && entity是ServerRadarEntityData:
        tileCD.tryAddTargetAuto(entity)   # 敌我状态一变，立刻触发自动交战！
```
**揭示事件驱动+周期轮询并存的设计**：大部分目标发现走updateEntity的周期性
分批扫描，但"手动/被动改变敌我属性"这种关键事件会**立刻**触发响应，不等下一轮
扫描——对响应及时性的优化考虑。

## 30. shareRequestedEDP — 数据共享订阅机制再确认

与ComplexServerRadarEntityData中的`shareRequestedEDP`是同一机制——玩家可"订阅"
某雷达系统的数据（如队友共享雷达画面），订阅后关键事件额外转发给订阅者。
再次印证"按需精准同步、不做无差别广播"的网络设计哲学。

## 31. 待续
- `network.missile` / `network.link11` / `network.other`
- `acts`模块本体

---

# network.missile 子包精读（LaunchingMessage, MissileExplodeMessage,
# MissileLaunchedMessage, MissileRequestSyncMessage, MissileStareMessage,
# RegDelMissileMessage）

## 32.【核心机制】导弹生命周期的完整消息链

```
LaunchingMessage        — 客户端→服务端: "VLS的第module模块第cell格，发射某型号导弹"
        ↓ 服务端: tileV.launch(module, cell, type)
MissileLaunchedMessage  — 服务端→客户端: "导弹已发射"(entityID/missileID/cell)
        ↓ 客户端: 发射格状态→Launched；弹药物品→对应储运箱外观(getCanister)
        ↓ 若是VLS: 给EntityMissile绑定tileCD/tileLauncher引用
MissileStareMessage     — 导弹进入"STARE"（疑似"凝视/末端寻的"）状态
MissileExplodeMessage   — 导弹爆炸(命中或自毁)
```
与`MissileLaunchItemPhase`状态机对应——Launched/Flying/hit/destroyed等phase变化
背后由这些网络消息驱动。`CellMissileStatus`(Lunched笔误/STARE/Explode)是VLS
发射格自己的细粒度状态，与MissileLaunchItemPhase是两个不同粒度的状态机
（一个管发射格UI，一个管交战决策）。

## 33.【解谜】MissileType.getCanister的实际使用场景

```kotlin
onMessage(MissileLaunchedMessage):
    tileV.setCellItem(cell, MissileType.getCanister(missileType))
```
**解开了getCanister的真实用途**——导弹发射后，VLS发射格显示的物品从"待发射导弹"
切换成"空发射罐"外观，模拟真实VLS"导弹飞出后，发射管露出已清空储运箱"的视觉
细节。讲究的细节表现。

## 34.【罕见但有价值】RegDelMissileMessage的"自我诊断+自动降级"容错

```kotlin
onMessage(RegDelMissileMessage):
    entity = world.getEntityByID(missileId)   # 第一次尝试：按ID直接查
    if entity不是EntityMissile:
        # 降级：遍历世界所有已加载实体，按entityId手动匹配EntityMissile
        entity = allMissiles.find { it.entityId == missileId }
        Logger.error("ASM ERROR! M_MRD Can't get EM byID")   # 记录首次失败
        if entity != null: Logger.info("ASM M_MRD get EM by for loop!")  # 记录降级成功
```
**"自我诊断+自动降级"容错设计**——原作者遇到过"按实体ID直接查找失败"的真实
问题（可能是网络延迟导致entityID与服务端当前世界状态不同步），写了O(n)全量
扫描兜底，且**用日志明确记录降级发生**——既是应急修复也是诊断埋点（若该error
日志频繁出现，说明"按ID直接查找"机制本身有系统性问题）。

**重写建议**：保留"降级+诊断日志"思路，但可以加上频率统计——若降级路径频繁
触发应去修复根本原因（如实体ID同步时机问题），而非让降级方案长期成为主路径。

## 35.【新发现的value class候选】Module

```kotlin
constructor(tileV: TileVLS, module: Module, cell: Int, missileType: LaunchableMissileType)
```
签名用`Module`类型，但`read()`里对应字段`moduleNum`是`Int`——暗示`Module`可能是
inline/value class包装Int，与`MissileId`/`GunLIId`同一设计模式（类型安全ID
包装）。**待toolStruct模块深挖时补充确认**。

## 36. 待续
- `network.link11` / `network.other`
- `acts`模块本体

---

# network.link11 子包精读（RequestLink11Setting, SetLink11SettingMessage,
# ShowToastLink11ChannelNothing, ShowToastLink11ChannelTooFar）

## 37.【核心机制】Link11信道设置的完整往返流程

```
RequestLink11Setting(客户端→服务端): "告诉我当前Link11设置"
    → 服务端读取tileCD当前状态，包成SetLink11SettingMessage(marker=1)返回

SetLink11SettingMessage(双向复用):
    服务端收到(客户端发起的"设置请求"):
        setLink11SettingWithChannelProcess(mode, number, player, checkFree=false)
             ← 即CD核心类精读时见过的"信道占用检查"方法！这里确认了触发点
        if 成功: sendPacketPlayersLoadingTheBlock(新状态, marker=-1)广播给观察者
    客户端收到(服务端下发的最终状态):
        setLink11SettingForcibly(mode, number) — 无条件强制显示，不做校验
```
**补全了TileUYK43_CD.setLink11SettingWithChannelProcess的网络层触发路径**：
玩家在GUI改Link11信道号 → 客户端发SetLink11SettingMessage → 服务端跑信道占用
校验（避免多单位抢占同一信道）→ 校验通过才广播观察者。

## 38.【设计模式对比】marker参数复用 vs 命令模式

`SetLink11SettingMessage(tileEntity, mode, number, marker: Int)` —— 同一消息类
靠一个整数marker区分"响应查询(1)"和"主动广播变更(-1)"语义。**与LSDOperationMessage
的命令模式(sealed class Operation)是两种不同的复用哲学**：
- 命令模式：一个外壳 + 多种具体操作子类（每个自带序列化+行为）
- marker模式：一个外壳 + 一个语义标记位（靠调用方约定int含义）

marker模式能省一个Packet ID，但可读性较差（marker具体含义需读代码才知道）。
**重写建议**：若要复用"同一消息、不同来源"场景，给marker用具名枚举而非裸Int。

## 39.【架构确认】服务端权威(server-authoritative)模式再确认

```
服务端: setLink11SettingWithChannelProcess — 真正的信道占用校验
客户端: setLink11SettingForcibly — 无条件强制设置，不校验
```
与PowerMessage的"try+验证+失败反馈+兜底广播"同属"服务端说了算"的设计哲学，
在不同子系统的一致体现——客户端只显示服务端告知的结果，不做自己的校验逻辑。

## 40. Link11的距离限制（新发现的参数细节）

`ShowToastLink11ChannelNothing`(信道无参与者) / `ShowToastLink11ChannelTooFar`
(信道内友军距离太远，数据链连不上) —— 两个纯客户端提示，印证**Link11有距离
限制**（非无限距离全局数据链，需在一定范围内才能组网）。具体阈值定义应在
`datalink.Link11`模块本体，**值得后续深挖datalink时留意**。

## 41. 待续
- `network.other`
- `acts`模块本体
- `datalink`模块本体（Link11距离阈值等具体实现）

---

# network.other 子包精读（ActsModeSet, AddRequestTargetResultMessage,
# CTULShowMessage, DEADMessage, DebugGetInfoMessage, DebugShowConnectionsMessage,
# PositionSoundMessage, PowerCantChangeMessage, RequestSpawnDemoEntity,
# SendChatMessage, SetASMDebug, ShowToastInternalError, SwitchVLSPage）

## 42.【证实】ACTS世界是可生成/清除演示实体的训练沙盒

```kotlin
onMessage(RequestSpawnDemoEntity):
    actsWorld = tileACTS.getActiveActsWorld()
    if flagSpawn: actsWorld.spawnEntity(DemoEntity(actsWorld, x=10000.0, y=5000.0, z=10000.0))
    else: DemoEntity.removeAllDemoEntities(...)
```
**证实了此前从TileEntityMessage.getWorld()推测的"ACTS是训练模拟世界"判断**。
`DemoEntity`生成在(10000,5000,10000)这种远离正常游戏区域的坐标（y=5000远超
正常世界高度）——ACTS世界是独立隔离的演练空间，不与玩家正常游戏世界冲突。
"生成演示目标"开关可用于测试CD自动交战系统：在隔离世界放一个DemoEntity，让CD
探测/判定/拦截它，全程不影响真实游戏世界。**解开了acts模块的核心用途**。

## 43.【工具链确认】完整的运行时调试工具

```
CTULShowMessage             — 打印客户端"电缆tick更新列表"当前内容
DebugShowConnectionsMessage — 打印某方块(或HitBox指向的核心方块)当前所有电缆连接
DebugGetInfoMessage         — 获取某TileEntity的调试信息
```
印证debug包的`ItemDebugConnections`/`ItemDebugGetInfo`实际使用场景——玩家手持
调试道具对方块使用，触发这些消息，服务端把内部状态转成聊天消息打印。一套完整
的"用聊天消息展示内部状态"的运行时可视化调试工具，简单实用，**重写时值得延续**。

## 44.【重要】AddRequestTargetResultMessage — CDResult到用户提示的映射，含未完成缺口

```
CDResult.OK(带实体/坐标)     → "已选定目标：xxx"
CDResult.WCSFull            → "武器控制系统已满"
CDResult.CantImpact/CantPredict/PosNotSupported → 对应各自的Toast提示
(case 7, 8) → NotImplementedError！
```
**把CD拦截解算的CDResult枚举与玩家看到的具体提示文案对应了起来**。但**两个
分支是`NotImplementedError`**——说明CDResult至少有两种取值原作者没写对应Toast
处理，若运行时触发会直接崩溃。**明确的未完成功能点，重写时优先修复**：要么
补全对应文案，要么至少优雅降级为通用错误提示而非崩溃。

## 45. SetASMDebug — 三态调试授权设计

```kotlin
authority: Boolean?  // 0→null(未设置), 1→true(开启), 2→false(关闭)
```
配合`ASMDebugType`(调试功能分类)——调试功能本身有访问控制，非所有玩家可用。

## 46. PowerCantChangeMessage完整字段确认

`powername`(哪个设备的电源) + `reason`(具体原因文本) —— 补全了PowerMessage
"失败反馈"机制携带的完整数据。

## 47. network模块精读全部完成 — 总结

| 子包 | 核心贡献 |
|---|---|
| network(核心) | PacketHandlerASM 66种Packet总览；TileEntityMessage的ACTS寻址机制 |
| network.li | LaunchingItem同步；自动接战决策链；自动选型算法(含single()脆弱点) |
| network.gunLi | 火炮镜像同步；多玩家炮塔控制权协议 |
| network.tileSync | 23文件；PowerMessage容错模式；LSD命令模式；按需/全服广播区分 |
| network.radar | 全量/增量雷达同步；哨兵值编码；敌我变更触发即时自动交战 |
| network.missile | 导弹生命周期消息链；自诊断降级容错；getCanister实际用途 |
| network.link11 | 信道设置往返流程；marker复用模式；服务端权威架构 |
| network.other | ACTS训练沙盒证实；调试工具链；CDResult映射(含未完成缺口) |

**跨子包的共性设计哲学**：
1. 服务端权威(server-authoritative)：客户端只显示，服务端才校验
2. 按需精准同步：区分"仅通知观察者"vs"全服广播"
3. try+验证+失败反馈+兜底广播的容错范式（PowerMessage/Link11共享）
4. GZIP压缩是集合类数据的默认编码规范
5. 命令模式（LSD Operation）vs marker复用（Link11）：两种不同的Packet ID节省策略

## 48. 下一步
- `acts`模块本体（现已有充分线索：ActsManager/ActsWorld/DemoEntity/训练沙盒机制）
- `datalink`模块本体（Link11距离阈值等具体实现）