package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_SPY1D
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileSPY1D$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileSPY1D$uykPort$1();

   override fun getName(): java.lang.String {
      "spy1dPorts"
   }

   override fun getSignature(): java.lang.String {
      "getSpy1dPorts()Lkotlin/sequences/Sequence;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK43_SPY1D.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK43_SPY1D.getSpy1dPorts()
   }
}
