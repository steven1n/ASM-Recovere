# 精读材料: RadarDataRecorder
> 源文件: asm/radarEntity/recording/RadarDataRecorder.kt  总行数: 248

## 类声明
```
public class RadarDataRecorder {
private final var currentTime: Int = -1
private final var removeEntities: MutableList<Int> = ArrayList() as java.util.List
private final var removePoints: MutableList<String> = ArrayList() as java.util.List
private final var addEntities: MutableList<RecordingRadarEntity> = ArrayList() as java.util.List
private final var updateEntities: MutableList<RecordingRadarEntity> = ArrayList() as java.util.List
private final var updatePoints: MutableList<RecordingPoint> = ArrayList() as java.util.List
private final val frames: MutableList<RecordingFrame?> = ArrayList() as java.util.List
```

## 算法密集方法（1个，建议逐行精读）

### `private fun removeDuplicates() {`  (行 175-224, 50行)
```kotlin
   private fun removeDuplicates() {
      this.addEntities.removeIf({ it: RecordingRadarEntity ->
            return RadarDataRecorder.access$getRemoveEntities$p(RadarDataRecorder.this).contains(Integer.valueOf(it.getTrackNo()))
         })
      this.updateEntities.removeIf({ it: RecordingRadarEntity ->
            return RadarDataRecorder.access$getRemoveEntities$p(RadarDataRecorder.this).contains(Integer.valueOf(it.getTrackNo()))
         })
      this.updatePoints.removeIf({ it: RecordingPoint ->
            return RadarDataRecorder.access$getRemovePoints$p(RadarDataRecorder.this).contains(it.getPointId())
         })
      val updateEntities: java.lang.Iterable = this.updatePoints
      val `nextOp$iv`: java.util.Map = LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(this.updatePoints, 10)), 16)
      )
      val entity: java.util.Iterator = updateEntities.iterator()

      while (entity.hasNext()) {
         val `$this$forEachWithOperator`: Any = entity.next()
         `nextOp$iv`.put(`$this$forEachWithOperator` as RecordingPoint.getPointId(), `$this$forEachWithOperator`)
      }

      this.updatePoints = CollectionsKt.toMutableList(`nextOp$iv`.values())
      val var15: java.lang.Iterable = this.updateEntities
      val var18: java.util.Map = LinkedHashMap()
      val var22: java.util.Iterator = var15.iterator()

      while (var22.hasNext()) {
         val var24: Any = var22.next()
         var18.put(Integer.valueOf(var24 as RecordingRadarEntity.getTrackNo()), var24)
      }

      val var14: java.util.Map = var18
      var var23: NextOp = NextOp.Next

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var25: java.util.ListIterator = this.addEntities.listIterator(0)
      while (true) {
         if (var23.has(var25)) break
         val var27: RecordingRadarEntity = var23.get(var25) as RecordingRadarEntity
         val var31: RecordingRadarEntity = var14.get(Integer.valueOf(var27.getTrackNo())) as RecordingRadarEntity
         if (var31 != null) {
            var25.set(var31)
            var14.remove(Integer.valueOf(var27.getTrackNo()))
         }

         var23 = NextOp.Next
      }

      this.updateEntities = CollectionsKt.toMutableList(var14.values())
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public fun shouldSaveRecordingData(): Boolean {` (行165)
- `public fun saveRecordingData(): RecordingData {` (行169)
- `private fun saveFrame() {` (行226)
- `private fun resetData() {` (行238)
