# 精读材料: ObserverKt
> 源文件: asm/observer/ObserverKt.kt  总行数: 23

## 算法密集方法（1个，建议逐行精读）

### `public inline fun subscribes(vararg observers: Observer, block: () -> Unit) {`  (行 7-22, 16行)
```kotlin
public inline fun subscribes(vararg observers: Observer, block: () -> Unit) {

   try {
      block.invoke()
   } finally {
      InlineMarker.finallyStart(1)
      val var6: Array<Any> = observers
      val var7: Int = observers.length

      repeat(var7) { `element$iv` ->
         (Observer)var6[`element$iv`].unsubscribe()
      }

      InlineMarker.finallyEnd(1)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
