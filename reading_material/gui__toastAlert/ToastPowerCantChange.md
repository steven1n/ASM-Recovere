# 精读材料: ToastPowerCantChange
> 源文件: asm/gui/toastAlert/ToastPowerCantChange.kt  总行数: 23

## 类声明
```
public class ToastPowerCantChange(powerName: String, reason: String) : ToastItem {
public final val powerName: String
public final val reason: String

```

## 算法密集方法（1个，建议逐行精读）

### `public class ToastPowerCantChange(powerName: String, reason: String) : ToastItem {`  (行 6-22, 17行)
```kotlin
public class ToastPowerCantChange(powerName: String, reason: String) : ToastItem {
   public final val powerName: String
   public final val reason: String

   init {
      Intrinsics.checkParameterIsNotNull(powerName, "powerName")
      Intrinsics.checkParameterIsNotNull(reason, "reason")
      super(
         GuiId.Power,
         120,
         true,
         if (reason.length() == 0) CollectionsKt.listOf("$powerName can't Change Power!") else CollectionsKt.listOf("$powerName can't Change Power!", reason)
      )
      this.powerName = powerName
      this.reason = reason
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
