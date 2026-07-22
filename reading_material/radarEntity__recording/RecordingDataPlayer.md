# 精读材料: RecordingDataPlayer
> 源文件: asm/radarEntity/recording/RecordingDataPlayer.kt  总行数: 133

## 类声明
```
public class RecordingDataPlayer(radarData: ClientEntityRadarAccess, data: RecordingData) {
private final val iterator: Iterator<RecordingFrame?>

public final var speed: Int
internal set

private final var currentTick: Int
private final val _onFrame: Subject<RecordingFrame>
```

## 算法密集方法（1个，建议逐行精读）

### `public class RecordingDataPlayer(radarData: ClientEntityRadarAccess, data: RecordingData) {`  (行 11-132, 122行)
```kotlin
public class RecordingDataPlayer(radarData: ClientEntityRadarAccess, data: RecordingData) {
   private final val iterator: Iterator<RecordingFrame?>

   public final var speed: Int
      internal set

   private final var currentTick: Int
   private final val _onFrame: Subject<RecordingFrame>

   public final val onFrame: Observable<RecordingFrame>
      public final get() {
         return this.onFrame$delegate.getValue(this, $$delegatedProperties[0])
      }


   public final val radarData: ClientEntityRadarAccess
   public final val data: RecordingData

   public fun nextTick(): Boolean {
      this.currentTick = this.currentTick + this.speed

      while (this.currentTick >= this.data.getIntervalTick()) {
         this.currentTick = this.currentTick - this.data.getIntervalTick()
         if (!this.iterator.hasNext()) {
            return true
         }

         val var10000: RecordingFrame = this.iterator.next() as RecordingFrame
         if (var10000 != null) {
            this._onFrame.invoke(var10000)
         }
      }

      return false
   }

   private fun drawFrame(frame: RecordingFrame) {
      var updateEntities: java.lang.Iterable = frame.getAddEntities()
      val `$i$f$forEach`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(updateEntities, 10)
      )
      val `element$iv`: java.util.Iterator = updateEntities.iterator()

      while (`element$iv`.hasNext()) {
         `$i$f$forEach`.add(`element$iv`.next() as RecordingRadarEntity.toRadarEntity())
      }

      val addEntities: java.util.List = `$i$f$forEach` as java.util.List
      var `$this$map$ivx`: java.lang.Iterable = frame.getUpdateEntities()
      val `destination$iv$ivx`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10)
      )
      val var39: java.util.Iterator = `$this$map$ivx`.iterator()

      while (var39.hasNext()) {
         `destination$iv$ivx`.add(var39.next() as RecordingRadarEntity.toRadarEntity())
      }

      updateEntities = `destination$iv$ivx` as java.util.List
      `$this$map$ivx` = frame.getRemoveEntities()
      val var33: java.util.Iterator = addEntities.iterator()

      while (var33.hasNext()) {
         this.radarData.addRadarEntity(var33.next() as ClientRadarEntityData)
      }

      val var34: java.util.Iterator = addEntities.iterator()

      while (var34.hasNext()) {
         val var41: ClientRadarEntityData = var34.next() as ClientRadarEntityData
         var41.update(var41)
      }

      val var28: java.util.Iterator = updateEntities.iterator()

      while (var28.hasNext()) {
         val var21: ClientRadarEntityData = var28.next() as ClientRadarEntityData
         val var10000: ClientRadarEntityData = this.radarData.getEntityDataFromTrack(var21.getTrNo())
         if (var10000 != null) {
            var10000.update(var21)
         }
      }

      val var29: java.util.Iterator = `$this$map$ivx`.iterator()

      while (var29.hasNext()) {
         this.radarData.lostRadarEntityByTrack(var29.next() as java.lang.Number.intValue())
      }

      val var30: java.util.Iterator = frame.getUpdatePoints().iterator()

      while (var30.hasNext()) {
         val var35: DebugPointData = var30.next() as RecordingPoint.toDebugPoint()
         this.radarData.setDebugPoint(var35.getId(), var35.getPos(), var35.getName())
      }

      val var31: java.util.Iterator = frame.getRemovePoints().iterator()

      while (var31.hasNext()) {
         this.radarData.removeDebugPoint(var31.next() as java.lang.String)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(radarData, "radarData")
      Intrinsics.checkParameterIsNotNull(data, "data")
      super()
      this.radarData = radarData
      this.data = data
      this.iterator = this.data.frames.iterator()
      this.speed = 1
      this.currentTick = this.data.intervalTick
      this._onFrame = Subject<>()
      this.onFrame$delegate = this._onFrame
      this.onFrame
         .invoke(
            { p1: RecordingFrame ->
               RecordingDataPlayer.access$drawFrame(this.receiver as RecordingDataPlayer, p1)
            } as (RecordingFrame?) -> Unit
         )
      }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
