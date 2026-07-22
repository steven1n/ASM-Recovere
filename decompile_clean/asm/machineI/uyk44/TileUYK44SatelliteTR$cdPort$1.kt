package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK44SatelliteTR$cdPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK44SatelliteTR$cdPort$1();

   override fun getName(): java.lang.String {
      "satellitePort"
   }

   override fun getSignature(): java.lang.String {
      "getSatellitePort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK43_CD.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK43_CD.getSatellitePort()
   }
}
