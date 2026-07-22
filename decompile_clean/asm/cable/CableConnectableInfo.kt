package com.gitlab.minecraft_defense_force.asm.cable

import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics

public class CableConnectableInfo(connectableSignals: Set<SignalKind>) {
   public final val connectableSignals: Set<SignalKind>

   init {
      Intrinsics.checkParameterIsNotNull(connectableSignals, "connectableSignals")
      super()
      this.connectableSignals = connectableSignals

      for (connectableSignal in this.connectableSignals) {
         if (connectableSignal == null) {
            throw IllegalArgumentException("one of connectableSignals is null!!!!".toString()) as java.lang.Throwable
         }
      }
   }

   public constructor(vararg connectableSignals: SignalKind) : Intrinsics.checkParameterIsNotNull(connectableSignals, "connectableSignals") {
      val v: java.util.Set = LinkedHashSet()
      val var7: Array<SignalKind> = connectableSignals
      val var8: Int = connectableSignals.length

      repeat(var8) { var9 ->
         v.add(var7[var9])
      }

      this(v)
   }
}
