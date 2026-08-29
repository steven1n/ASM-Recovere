# RadarEntity/recording 子包 — 雷达录像机的完整实现（7/7文件）

> 精读来源：DataKt, RecordingData, RecordingFrame, RecordingPoint,
> RadarDataRecorder, RecordingDataPlayer, RecordingRadarEntity。
> 这是LSDOperationMessage那套"录制/回放"操作面板背后的完整数据结构和逻辑。

---

## 1.【核心机制】RecordingFrame — 增量记录，类似视频编码的I帧/P帧思路

```kotlin
class RecordingFrame(
    worldTime: Long,
    addEntities: List<RecordingPoint>,      // 这一帧新增目标
    updateEntities: List<RecordingPoint>,   // 这一帧更新的目标
    removeEntityTrNos: List<Int>,           // 这一帧移除的目标(仅track号)
)
```
**不是每帧存完整快照，而是像视频编码一样只存"变化量"**——与`network.radar`
（RadarDataUpdateMessage）的增量同步是**同一套逻辑复用到"录制"场景**。压缩了
存储空间（录制可能持续很长时间，完整快照开销太大）。

## 2. RecordingData — 录像文件顶层容器

```kotlin
class RecordingData(name: String, frames: List<RecordingFrame>, startTime: Long)
```
`name`对应LSDOperationMessage.Operation里"按名字打开录像"的标识符，与GUI层
的交互设计完全对应。

## 3.【明确的重写改进点】RecordingDataPlayer — 缺少关键帧机制

```kotlin
class RecordingDataPlayer(data: RecordingData) {
    currentFrameIndex: Int
    currentEntities: MutableMap<Int, RecordingRadarEntity>

    fun seekToFrame(index):
        if index < currentFrameIndex:
            currentEntities.clear(); currentFrameIndex = 0   // 往回跳必须清空重放！
        while currentFrameIndex < index:
            应用下一帧(add/update/remove); currentFrameIndex++
}
```

**增量存储的必然代价**：跳到任意一帧必须从最近已知状态顺序重放中间帧重建完整
画面。向前跳可以继续叠加；**向回跳(倒退录像)必须清空、从第0帧重新开始全部
重放**——录像很长时倒退操作有明显性能开销（如录10分钟，倒退到第1分钟，理论上
要重放前面全部10分钟的增量）。

**明确的重写改进点**：加入周期性"关键帧"（完整快照，如每500帧存一次），倒退时
只需找最近的关键帧重放，把"倒退录像"最坏情况从O(录像总长度)降到O(关键帧间隔)。
这是视频编码里的标准解法，原mod似乎未实现（这批材料未见"关键帧"概念）。

## 4. RecordingRadarEntity / RecordingPoint — 第三套雷达实体表示

```kotlin
RecordingPoint(trackNo, pos, ally, kind, ...)   // 单帧里一个目标的快照数据
RecordingRadarEntity(...)                        // 播放器重建出的持续存在目标对象
```
与`ClientRadarEntityData`（实时展示）、`ServerRadarEntityData`（权威计算）是
平行的"第三套"雷达实体表示——专门服务"回放录像"场景，接口形状相似但数据来源
和用途完全不同（前两者接收实时网络数据，这套读取的是录像文件）。

## 5. RadarDataRecorder — 录制端驱动器

监听雷达系统实时变化（ServerEntityRadarAccess的三个观察者事件：新增/修改/
移除），逐帧写入RecordingFrame。**印证了观察者模式"一对多"的实际应用**——
雷达系统同一套事件源，同时驱动"实时同步给客户端"和"录制成录像文件"两个
完全独立的下游消费者。

## 6. 待续
- `radarEntity/debugPoint`子包（DebugPointDataKt, DebugPointInfo, DebugPointData）