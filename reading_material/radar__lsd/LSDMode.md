# 精读材料: LSDMode
> 源文件: asm/radar/lsd/LSDMode.kt  总行数: 47

## 类声明
```
public class RecordedRadar(player: RecordingDataPlayer) : LSDMode {
public final var paused: Boolean
internal set

public final val player: RecordingDataPlayer

```

## 算法密集方法（1个，建议逐行精读）

### `public sealed class LSDMode private constructor(guiId: GuiId, name: String) {`  (行 9-46, 38行)
```kotlin
public sealed class LSDMode private constructor(guiId: GuiId, name: String) {
   public final val guiId: GuiId
   public final val name: String

   init {
      this.guiId = guiId
      this.name = name
   }

   public class RecordedRadar(player: RecordingDataPlayer) : LSDMode {
      public final var paused: Boolean
         internal set

      public final val player: RecordingDataPlayer

      init {
         Intrinsics.checkParameterIsNotNull(player, "player")
         super(GuiId.RecordedRadar, "recorded", null)
         this.player = player
      }
   }

   public class RecordingRadar(recorder: RadarDataRecorder) : LSDMode {
      public final val startAt: Date

      public final var recorder: RadarDataRecorder
         internal set

      init {
         Intrinsics.checkParameterIsNotNull(recorder, "recorder")
         super(GuiId.RecordingRadar, "recording", null)
         this.recorder = recorder
         this.startAt = Date()
      }
   }

   public object ShowRadarOnly : LSDMode(GuiId.EntityRadar, "radar")
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
