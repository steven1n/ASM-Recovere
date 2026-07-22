package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.Result.Companion
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.internal.Intrinsics

private class TickRunnerImpl(block: (ITickRunner, Continuation<Unit>) -> Any?) : ITickRunner, Continuation<Unit> {
   private final var state: State
   private final var nextStep: Continuation<Unit>?

   public override fun doTick(): Boolean {
      when (TickRunnerImpl$WhenMappings.$EnumSwitchMapping$1[this.state.ordinal()]) {
         1, 2 -> {
            this.state = State.Running

            try {
               if (this.nextStep == null) {
                  Intrinsics.throwNpe()
               }

               val var4: Companion = Result.Companion
               this.nextStep.resumeWith(Result.constructor-impl(Unit.INSTANCE))
            } catch (var8: java.lang.Throwable) {
               this.state = State.End
               this.nextStep = null as Continuation<in Unit>
               throw var8
            }

            var var10000: Boolean
            when (TickRunnerImpl$WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()]) {
               1, 2 -> {
                  this.state = State.End
                  var10000 = false
               }
               3 -> var10000 = true
               else -> throw IllegalStateException(
                     "invaid state".toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
         3 -> throw IllegalStateException(
               "the corutine is ended".toString()
            ) as java.lang.Throwable
         else -> throw IllegalStateException(
               "invaid state".toString()
            ) as java.lang.Throwable
      }
   }

   public override suspend fun yield() {
      this.state = State.Yield
      this.nextStep = `$completion`
      val var10000: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED()
      if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(`$completion`)
      }

      return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED())
         var10000
         else
         Unit.INSTANCE
      }

   public suspend fun waitTicks(count: Int) {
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
            this = `$continuation`.L$0 as TickRunnerImpl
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
         `$continuation`.L$0 = this
         `$continuation`.I$0 = count
         `$continuation`.I$1 = i
         `$continuation`.I$2 = var4
         `$continuation`.label = 1
         if (this.yield(`$continuation`) === var7) {
            return var7
         }

         if (i == var4) {
            return Unit.INSTANCE
         }

         i++
      }
   }

   public override fun resumeWith(result: Result<Unit>) {
      ResultKt.throwOnFailure(result)
      this.state = State.End
   }

   public open val context: CoroutineContext
      public open get() {
         return EmptyCoroutineContext.INSTANCE
      }


   init {
      Intrinsics.checkParameterIsNotNull(block, "block")
      super()
      this.state = State.Ready
      this.nextStep = IntrinsicsKt.createCoroutineUnintercepted(block, this, this as Continuation<in Unit>)
   }
}
