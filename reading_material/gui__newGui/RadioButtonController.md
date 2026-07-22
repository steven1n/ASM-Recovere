# 精读材料: RadioButtonController
> 源文件: asm/gui/newGui/RadioButtonController.kt  总行数: 149

## 类声明
```
public class RadioButtonController<T> @JvmOverloads  public constructor(noneValue: Any? = null,
uncheckable: Boolean = noneValue != null,
allowUnknownValue: Boolean = false
)
```

## 算法密集方法（3个，建议逐行精读）

### `public final set(value) {`  (行 52-75, 24行)
```kotlin
      public final set(value) {
         var var11: Boolean
         run label23@{
            if (!this.allowUnknownValue) {
               val var10000: BiMap = this.byValue
               if (!var10000 as java.util.Map.containsKey(value)
                  && !Intrinsics.areEqual(value, this.noneValue)) {
                  var11 = false
                  return@label23
               }
            }

            var11 = true
         }

         if (!var11) {
            throw IllegalArgumentException(
               "button for the value is not added".toString()
            ) as java.lang.Throwable
         } else {
            this.pushButtonFor((T)value)
            this._value = (T)value
         }
      }
```

### `private fun onButtonClick(value: Any) {`  (行 86-100, 15行)
```kotlin
   private fun onButtonClick(value: Any) {
      if (this.uncheckable
         && this.noneValue != null
         && Intrinsics.areEqual(this._value, value)
         )
       {
         this.pushButtonFor(this.noneValue)
         this._value = this.noneValue
         this._onChanged.invoke(this.noneValue)
      } else {
         this.pushButtonFor((T)value)
         this._value = (T)value
         this._onChanged.invoke(value)
      }
   }
```

### `private fun pushButtonFor(value: Any) {`  (行 102-121, 20行)
```kotlin
   private fun pushButtonFor(value: Any) {
      if (Intrinsics.areEqual(value, this.noneValue)
         )
       {
         val var3: OnOffButtonBase = this.byValue.get(this._value) as OnOffButtonBase
         if (var3 != null) {
            var3.setPush(false)
         }
      } else {
         val button: OnOffButtonBase = this.byValue.get(value) as OnOffButtonBase
         val var10000: OnOffButtonBase = this.byValue.get(this._value) as OnOffButtonBase
         if (var10000 != null) {
            var10000.setPush(false)
         }

         if (button != null) {
            button.setPush(true)
         }
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public final set(value) {` (行18)
- `public final get() {` (行32)
- `public final get() {` (行42)
- `public fun <E : OnOffButtonBase> E.addAsRadio(value: Any): E {` (行78)
- `fun RadioButtonController(noneValue: T?, uncheckable: Boolean) {` (行135)
- `fun RadioButtonController(noneValue: T?) {` (行140)
- `fun RadioButtonController() {` (行145)
