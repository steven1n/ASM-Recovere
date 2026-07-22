# 精读材料: TickRunnerKt
> 源文件: asm/toolStruct/TickRunnerKt.kt  总行数: 73

## 算法密集方法（1个，建议逐行精读）

### `public suspend fun ITickRunner.yieldTicks(count: Int) {`  (行 11-72, 62行)
```kotlin
public suspend fun ITickRunner.yieldTicks(count: Int) {
   var `$continuation`: Continuation
   run label52@{
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE
            return@label52
         }
      }

      `$continuation` = {
         // $VF: Could not decompile lambda - root function was not found. Is this a suspend lambda?
      }
   }

   val `$result`: Any = `$continuation`.result
val var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED()
var i: Int
var var4: Int
   when (`$continuation`.label) {
      0 -> {
         ResultKt.throwOnFailure(`$result`)
         i = 1
         var4 = count
         if (1 > count) {
            return Unit.INSTANCE
         }
      }
      1 -> {
         var4 = `$continuation`.I$2
         i = `$continuation`.I$1
         count = `$continuation`.I$0
         `$this$yieldTicks` = `$continuation`.L$0 as ITickRunner
         ResultKt.throwOnFailure(`$result`)
         if (i == var4) {
            return Unit.INSTANCE
         }

         i++
         break
      }
      else -> throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
   }

   while (true) {
      `$continuation`.L$0 = `$this$yieldTicks`
      `$continuation`.I$0 = count
      `$continuation`.I$1 = i
      `$continuation`.I$2 = var4
      `$continuation`.label = 1
      if (`$this$yieldTicks`.yield(`$continuation`) === var7) {
         return var7
      }

      if (i == var4) {
         return Unit.INSTANCE
      }

      i++
   }
}
```

## 简单方法（1个，getter/setter/短方法，折叠）
- `public fun TickRunner(block: (ITickRunner, Continuation<Unit>) -> Any?): ITickRunner {` (行7)
