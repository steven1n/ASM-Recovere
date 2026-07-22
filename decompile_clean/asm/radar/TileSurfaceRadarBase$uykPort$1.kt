package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SurfaceRadar
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileSurfaceRadarBase$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileSurfaceRadarBase$uykPort$1();

   override fun getName(): java.lang.String {
      "surfaceRadarPort"
   }

   override fun getSignature(): java.lang.String {
      "getSurfaceRadarPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44SurfaceRadar.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44SurfaceRadar.getSurfaceRadarPort()
   }
}
