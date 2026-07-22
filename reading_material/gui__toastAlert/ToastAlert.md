# 精读材料: ToastAlert
> 源文件: asm/gui/toastAlert/ToastAlert.kt  总行数: 67

## 算法密集方法（1个，建议逐行精读）

### `public fun getAllToasts(guiModes: Set<GuiId>): List<ToastItem> {`  (行 51-65, 15行)
```kotlin
   public fun getAllToasts(guiModes: Set<GuiId>): List<ToastItem> {
      val `$this$filterTo$iv$iv`: java.lang.Iterable = toastItemList
      val `destination$iv$iv`: java.util.Collection = ArrayList()
      val var7: java.util.Iterator = `$this$filterTo$iv$iv`.iterator()

      while (var7.hasNext()) {
         val `element$iv$iv`: Any = var7.next()
         if (`element$iv$iv` as ToastItem.getGuiMode() === GuiId.Any
            || guiModes.contains(`element$iv$iv` as ToastItem.getGuiMode())) {
            `destination$iv$iv`.add(`element$iv$iv`)
         }
      }

      return `destination$iv$iv` as MutableList<ToastItem>
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public ToastAlert INSTANCE = ToastAlert();` (行15)
- `public fun addToast(type: TemplateToasts) {` (行28)
- `public fun addToast(TI: ToastItem) {` (行32)
- `public fun clearTiMode(mode: GuiId) {` (行37)
