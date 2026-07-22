package com.gitlab.minecraft_defense_force.asm.cable

import java.lang.reflect.Field
import kotlin.jvm.internal.Intrinsics

public enum class SignalKind {
   White,
   Gray;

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
}
