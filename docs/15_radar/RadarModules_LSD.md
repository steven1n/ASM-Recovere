# radar.lsd 子包 — LSD显控台深度精读（7/7文件）

> 精读来源：BlockLSD, LSDGuiMode, LSDMode, LSDModel, LSDRenderer,
> RecordedVideoSaveController, TileLSD。这是radar模块体量最大的子包。
> 注：TileLSD.kt有已知的CallSite_ASM残留（详见04_Deobfuscation.md记录，
> 是Vineflower局部反编译失败，非新问题），本次通过参数信息仍能读懂逻辑语义。

---

## 1.【重要发现】TileLSD.erAccess — LSD显示的是CD的画面，非独立追踪

```kotlin
val erAccess: ServerEntityRadarAccess
    get() {
        if 服务端 && tileCD != null && tileCD.erAccess != null:
            return tileCD.erAccess   // 直接借用CD的雷达访问对象
        else:
            return this.erAccess     // 未连CD时退回空白本地实例(安全兜底)
    }
```
**解开"LSD显示的雷达画面是自己独立追踪还是CD画面搬过来看"的问题——答案是后者。**
LSD正常工作时直接借用连接CD的`ServerEntityRadarAccess`实例，显示的就是CD正在
处理的实时数据，不是独立维护的一份。未连CD时退回本地空实例避免空指针（此时
屏幕大概率无内容）。

## 2.【确认】LSD→ADS→CD的接线链路

```kotlin
val ads: TileUYK43_CD? get() = adsPort.otherPeer(ADS) → ADS.cdPort.otherPeer(CD)
val noraEnabled: Boolean get() = tileCD?.asmNetworkData?.noraEnabled ?: false
val radarEnabled: Boolean get() = tileCD?.radarEnabled ?: false
```
确认LSD通过ADS中转连到CD（呼应此前"ADS是雷达显示汇聚点"的判断），可查询
NORA(卫星下行)是否激活、雷达是否开启，状态均从CD转发。

## 3.【架构确认】LSDMode — 与network层Operation命令完全对应的状态机

```kotlin
sealed class LSDMode {
    object ShowRadarOnly                                    // 纯实时雷达显示
    class RecordingRadar(recorder: RadarDataRecorder, startAt: Date)  // 正在录制
    class RecordedRadar(player: RecordingDataPlayer, paused: Boolean) // 正在回放
}
```
**正是LSDOperationMessage命令(OpenShowRadarOnly/OpenRecordingRadar/
OpenRecordedRadar)真正操作的状态对象**——此前只看到网络层的"命令外壳"，现在
看到背后真正的模式状态机，首尾闭环。

## 4.【实现细节】录像持久化机制 — 独立JSON文件，非NBT

```kotlin
class RecordedVideoSaveController {
    recordedVideoLocation = File(存档根目录, "AegisSystemMod/Radar")
    gson = Gson()
    fun getAllRecordedDataNames(): 扫描目录下所有.json文件，去扩展名返回文件名列表
    fun saveRecorded(name, data): 用Gson序列化写入磁盘
    fun getRecorded(name): 读取JSON反序列化回RecordingData
}
```
**确认雷达录像不存进方块NBT，而是作为独立JSON文件存在存档目录的
`AegisSystemMod/Radar/`文件夹**，用Gson序列化。务实的设计决策——录像数据可能
很大，独立文件比塞进方块NBT更合理，也方便未来"导入/导出录像"扩展。

## 5. BlockLSD — "大方块"4向不规则碰撞箱，移除时清理座位

```kotlin
private fun getCollisionBoundingBox(x,y,z,meta) =
    when (meta and 3) { 0/1/2/3 -> 四种朝向对应的不规则碰撞箱(类似UYK43控制台形态) }

fun 方块被移除时: tileR.seats?.forEach { it.despawn() }   // 清理座位实体，避免残留
```
与UYK43/UYQ21同款"控制台形碰撞箱+朝向旋转"模式一致，移除方块时主动清理关联
座位实体，负责任的资源清理细节。

## 6. 待续（radar剩余24个类：6个具体雷达型号）
- spy1d_V5, spy1d_V6, sps49, ops28, ops24b, ops20（各4文件，预计模板化程度高）