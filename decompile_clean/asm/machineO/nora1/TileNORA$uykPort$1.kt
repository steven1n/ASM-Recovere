package com.gitlab.minecraft_defense_force.asm.machineO.nora1

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SatelliteTR
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileNORA$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileNORA$uykPort$1();

   override fun getName(): java.lang.String {
      "norPort"
   }

   override fun getSignature(): java.lang.String {
      "getNorPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44SatelliteTR.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44SatelliteTR.getNorPort()
   }
}
