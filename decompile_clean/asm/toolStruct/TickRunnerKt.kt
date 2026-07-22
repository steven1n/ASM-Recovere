package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.internal.Intrinsics

public fun TickRunner(block: (ITickRunner, Continuation<Unit>) -> Any?): ITickRunner {
   return TickRunnerImpl(block)
}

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
