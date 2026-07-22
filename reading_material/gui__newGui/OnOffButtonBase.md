# 精读材料: OnOffButtonBase
> 源文件: asm/gui/newGui/OnOffButtonBase.kt  总行数: 45

## 类声明
```
public abstract class OnOffButtonBase : NGuiButtonBase {
public final var push: Boolean
internal set

```

## 算法密集方法（1个，建议逐行精读）

### `protected fun getHoverState(): Int {`  (行 11-26, 16行)
```kotlin
   protected fun getHoverState(): Int {
      var state: Int = 1
      if (!this.getEnabled()) {
         state = 0
      } else {
         if (this.getHovering()) {
            state = 2
         }

         if (this.push) {
            state += 2
         }
      }

      return state
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `open fun OnOffButtonBase(offset: Vec2D, onClick: () -> Unit) {` (行29)
- `open fun OnOffButtonBase(offset: Vec2D) {` (行36)
- `open fun OnOffButtonBase() {` (行41)
