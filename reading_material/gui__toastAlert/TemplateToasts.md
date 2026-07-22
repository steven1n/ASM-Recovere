# 精读材料: TemplateToasts
> 源文件: asm/gui/toastAlert/TemplateToasts.kt  总行数: 27

## 算法密集方法（1个，建议逐行精读）

### `public enum class TemplateToasts(menverID: Int, bodyGenerator: () -> ToastItem) {`  (行 3-26, 24行)
```kotlin
public enum class TemplateToasts(menverID: Int, bodyGenerator: () -> ToastItem) {
   SELL_LONGER_POS,
   WCS_FULL,
   ToastLink11ChannelNothing,
   ToastUSC42isNotConnected,
   ToastLink11ChannelTooFar,
   ToastSelectedTargetEntityisCantHit,
   ToastInternalError,
   ToastTargetIsLost,
   ToastTargetCantHit,
   ToastCantPredict,
   ToastPosNotSupported,
   ToastMaximumRecordingTimeHasReached,
   ToastEndOfRecordHasReached,
   ToastNoHasBulletVersion;

   public final val menverID: Int
   public final val bodyGenerator: () -> ToastItem

   init {
      this.menverID = menverID
      this.bodyGenerator = bodyGenerator
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
