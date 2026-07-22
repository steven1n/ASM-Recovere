package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

public object ExtraConnectionUpdate {
   @JvmStatic
   public ExtraConnectionUpdate INSTANCE = ExtraConnectionUpdate();

   public inline fun nullSetReset(block: () -> Unit) {
      ConnectionKt.get_nullSetReset().set(Boolean.valueOf(true))
      block.invoke()
      ConnectionKt.get_nullSetReset().remove()
   }
}
