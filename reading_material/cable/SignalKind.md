# 精读材料: SignalKind
> 源文件: asm/cable/SignalKind.kt  总行数: 26

## 算法密集方法（1个，建议逐行精读）

### `public final val cables: Set<CableKind> = SetsKt.emptySet()`  (行 10-24, 15行)
```kotlin
   public final val cables: Set<CableKind> = SetsKt.emptySet()

   public companion object {
      private final var init: Boolean

      internal fun init() {
         if (!SignalKind.access$getInit$cp()) {
            SignalKind.access$setInit$cp(true)
            val cables: Field = SignalKind.class.getDeclaredField("cables")
            cables.setAccessible(true)
            cables.set(SignalKind.White, SetsKt.setOf(arrayOf(CableKind.White, CableKind.Black)))
            cables.set(SignalKind.Gray, SetsKt.setOf(arrayOf(CableKind.Gray, CableKind.Black)))
         }
      }
   }
```

## 简单方法（0个，getter/setter/短方法，折叠）
