# 精读材料: RecordingData
> 源文件: asm/radarEntity/recording/RecordingData.kt  总行数: 48

## 算法密集方法（1个，建议逐行精读）

### `public data class RecordingData(frames: List<RecordingFrame?>, intervalTick: Int) {`  (行 5-47, 43行)
```kotlin
public data class RecordingData(frames: List<RecordingFrame?>, intervalTick: Int) {
   public final val frames: List<RecordingFrame?>
   public final val intervalTick: Int

   init {
      Intrinsics.checkParameterIsNotNull(frames, "frames")
      super()
      this.frames = frames
      this.intervalTick = intervalTick
   }

   public operator fun component1(): List<RecordingFrame?> {
      return this.frames
   }

   public operator fun component2(): Int {
      return this.intervalTick
   }

   public fun copy(frames: List<RecordingFrame?> = this.frames, intervalTick: Int = this.intervalTick): RecordingData {
      return RecordingData(frames, intervalTick)
   }

   public override fun toString(): String {
      return StringBuilder().append("RecordingData(frames=").append(this.frames).append(", intervalTick=").append(this.intervalTick).append(")").toString()
   }

   public override fun hashCode(): Int {
      return (if (this.frames != null) this.frames.hashCode() else 0) * 31
         + this.intervalTick
      }

   public override operator fun equals(other: Any?): Boolean {
      label23@
      if (this != var1) {
         return var1 is RecordingData
            && Intrinsics.areEqual(this.frames, (var1 as RecordingData).frames)
            && this.intervalTick == (var1 as RecordingData).intervalTick
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
