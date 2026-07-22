package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ADS
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileLSD$adsPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileLSD$adsPort$1();

   override fun getName(): java.lang.String {
      "radarPort"
   }

   override fun getSignature(): java.lang.String {
      "getRadarPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK43_ADS.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK43_ADS.getRadarPort()
   }
}
