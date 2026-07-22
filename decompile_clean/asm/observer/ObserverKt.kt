package com.gitlab.minecraft_defense_force.asm.observer

import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.Intrinsics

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
