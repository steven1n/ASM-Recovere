# RadarEntity 模块 — 深度精读（第一批：核心/基类层）

> 精读来源：Ally, CommonEntityRadarAccess, IEntityRadarAccess, IRadarEntityData,
> ISingleRadarEntityData, RadarEntityStatus, TargetKind, UtilKt, ClientEntityRadarAccess。
> 待续：radarEntity/server（含全项目最大文件ComplexServerRadarEntityData 88.5KB）、
> recording、debugPoint。

---

## 1. Ally — 敌我识别四态系统

```kotlin
enum class Ally { Friend, Neutral, Enemy, Unknown }
companion getFFFromInt(ordinal): -2→null, -1→Enemy, 0→Unknown, 1→Neutral, 2→Friend
```
非常规的`-2..2`自定义整数编码（不是标准枚举ordinal 0起始），`-2`返回null（可能
表示"尚未判定"）。对应`TileUYK43_CD.isFriend()`（IFriendIdentification接口）的
底层判断，推测源自实体某种标记值（如NBT里存的-2~2整数）到语义枚举的转换。

## 2. TargetKind — 按Y轴高度自动分类目标（巧妙的启发式）

```kotlin
enum class TargetKind { Planes, Surface, Submarine }
getByYPos(yPos): yPos>70→Planes(飞机), yPos>=60→Surface(水面), else→Submarine(潜艇)
```
**不需要额外元数据字段，直接用Minecraft世界坐标Y轴高度推断目标类型**。Minecraft
海平面约Y=63，这套阈值（>70飞机/60-70水面/<60水下）符合直觉。**善用游戏引擎自身
物理规则简化实现的好例子**——不用给每个实体额外打"这是飞机还是船"的标记，高度
本身就蕴含了这个信息。

## 3.【重要】单目标(Single) vs 复合目标(Complex) —— 雷达数据两种结构并存

`UtilKt.isLiving`揭示关键类型分支：
```kotlin
World.isLiving(entity: ServerRadarEntityData): Boolean =
    if entity is SingleServerRadarEntityData:
        world.getEntityByID(entity.entityID) != null      // 单实体：直接查存活
    else if entity is ComplexServerRadarEntityData:
        entity.getEntityList().all { isLiving(it) }        // 复合体：所有子实体都存活才算存活
```
**`ServerRadarEntityData`是密封类型体系，分Single（单实体）和Complex（复合/编队
目标）两种**。印证了此前基于文件大小的猜测——`ComplexServerRadarEntityData`
（全项目最大文件88.5KB）用于表示"一组实体作为一个雷达回波整体"，比如多方块结构
目标或紧密编队飞行的一群物体在雷达上被合并识别成一个航迹点。这是**真实雷达系统的
建模**——现实雷达确实会把编队目标合并成单一航迹。

## 4. CommonEntityRadarAccess — 调试点(DebugPoint)增量同步子系统

```kotlin
abstract class CommonEntityRadarAccess {
    debugPointMap: ConcurrentHashMap<String, DebugPointInfo>   // 线程安全！跨线程访问
    debugPointUpdates: MutableSet<String>                        // 脏标记集合

    setDebugPoint(id, pos, name):
        用 putIfAbsent 原子操作新建或更新（避免竞态条件）
    getUpdateMap():
        只打包"标脏"的调试点用于同步 —— 增量同步，非全量
}
```
**用`ConcurrentHashMap`说明存在跨线程访问**（推测：网络线程写入、主线程读取，或
反过来）——是Minecraft mod里少见的、认真考虑线程安全的代码。`getUpdateMap`的
增量同步设计，与cable模块的`needUpdate`按需更新是**同一套性能优化哲学的延伸**：
只传输变化的部分，不做无谓的全量同步。

## 5. ClientEntityRadarAccess — 客户端雷达数据接收入口

```kotlin
onRadarDataNewMessage(entityList, debugPoints, radarSearchPosition):
    clearRadarData()                    // 先清空旧数据
    更新radarSearchPosition(如果非null)
    第一遍循环: entityList.forEach { it.bindFor(this) }     // 先统一绑定归属
    第二遍循环: entityList.forEach { addRadarEntity(it) }   // 再统一正式添加
    ...(后续截断)
```
**两遍循环而非一遍**——先bind后add，可能是为保证"所有实体完成绑定后再触发添加
逻辑"的顺序性（避免addRadarEntity内部回调访问到尚未绑定完的其他实体的不一致状态）。

`entityByTrackNo: HashMap<Int, ClientRadarEntityData> = HashMap(300)` — **预分配
300容量**，说明原作者对"一次雷达刷新大概多少目标"有经验预估，做了预分配优化，
避免HashMap扩容开销。这是性能考虑周到的证据（与vector的lazy缓存、cable的按需
更新是一脉相承的优化风格）。

## 6. 待读（下一批）
- `radarEntity/server`：`ComplexServerRadarEntityData`(88.5KB全项目最大)、
  `SingleServerRadarEntityData`(36.8KB)——雷达追踪核心算法
- `radarEntity/recording`：雷达录制/回放系统
- `radarEntity/debugPoint`：调试点具体实现

---

# 第二批精读补充（radarEntity/server 包骨架：SREDUpdateConfig,
# SingleServerRadarEntityData骨架, ServerEntityRadarAccess）

## 7. SREDUpdateConfig — 配置开关

```kotlin
class SREDUpdateConfig(surveillanceMaxHeight: Boolean) {
    companion object { val default = SREDUpdateConfig(false) }
}
```
`SRED`=ServerRadarEntityData缩写。`surveillanceMaxHeight`推测控制"是否持续记录
目标曾达到过的最大高度"（如导弹爬升后又俯冲，是否记录/使用曾经的最高点）。
用于区分具体雷达型号的行为差异，默认关闭。

## 8.【核心发现】ServerEntityRadarAccess — 完整的观察者模式事件总线

雷达系统的"数据库+事件中心"，三个独立Subject（观察者模式）：
```kotlin
_onAddEntity: Subject<ServerRadarEntityData>           // 新增目标事件
_onModificationEntity: Subject<ServerRadarEntityData>  // 目标更新事件
_onRemoveEntity: Subject<ServerRadarEntityData>        // 目标移除事件
```
呼应CD笔记中的`missileFcsObservers: List<Observer>`——**雷达系统用观察者模式广播
"目标增/改/删"事件**，其他子系统（CD自动目标分配、GUI雷达显示）订阅这些事件响应
数据变化，而非每tick轮询整个目标列表。解耦良好的事件驱动架构。

## 9.【重要发现】lostRadarEntityByTrack — Complex目标丢失的级联清理与语义区分

```kotlin
lostRadarEntityByTrack(trackNo):
    entity.lost(); entityByTrackNo.remove(trackNo)
    if entity is Single: entityByEntityId.remove(entity.entityID)
    else if entity is Complex:
        listRMED.remove(entity)
        for child in entity.entityList:
            _onModificationEntity.invoke(child)   // 注意：是"修改"事件，非"移除"！
    _onRemoveEntity.invoke(entity); entity.onRemove()
```
**Complex（编队）目标整体丢失时，给每个子实体发的是"修改"事件而非"移除"事件**——
说明子实体本身可能仍存在，只是"作为编队被追踪"这件事结束了（编队解散，子实体可能
重新变成独立Single目标被追踪）。对"编队解散"场景的精细语义区分。

## 10. HashMap(300)预分配再次印证 —— 全局统一的设计常量

```kotlin
entityByEntityId / entityByTrackNo / entityBasicInfoByEntityId = HashMap(300)
```
Client端（`ClientEntityRadarAccess`）和Server端**都用300预分配**——确认"300"是
原作者对"单次雷达追踪目标数量上限"的统一经验值。**待办**：目前是重复的字面量，
未提取为具名常量，重建时可考虑改进为`companion val MAX_TRACKED_ENTITIES = 300`。

## 11. Single↔Complex 双向关联机制

`SingleServerRadarEntityData.update`：
```kotlin
update(newData, radarData):
    继承新数据的敌我状态/速度/搭乘者/高度
    if 已注册某个Complex(registerComplex字段非null):
        按track号查回该Complex对象，通知其"重新注册这个实体"
```
Single实体记录自己"隶属于哪个Complex"，每次更新时若发现隶属于某编队，主动把
最新数据同步回编队对象——**Complex持有Single列表，Single反向记录归属，更新时
双向同步**，这是编队机制的具体实现细节。

## 12. 待深挖线索
- `EventHandler.addInstance(this)` — ServerEntityRadarAccess注册为全局监听器/
  定时任务的机制，`EventHandler`工具类待探索
- `run()`方法暗示实现了某种定时任务接口
- `onPlayerLoggedOut`事件处理 — 玩家登出时的雷达数据清理逻辑

## 13. 待读（核心算法所在）
- `ServerRadarEntityData`(16.8KB) — Single/Complex共同基类/接口实现
- `ComplexServerRadarEntityData`(68.6KB，提取材料，源文件88.5KB全项目最大) —
  真正的核心复杂逻辑所在，需要分段精读