package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponRadarEntityData
import kotlin.jvm.internal.markers.KMappedMarker

// $VF: local visibility outside of methodSupplier
internal class `EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1` : java.lang.Iterable<WeaponRadarEntityData>, KMappedMarker {
   fun `EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1`(var1: java.lang.Iterable) {
      this.$entities$inlined = var1
   }

   public override operator fun iterator(): Iterator<Any> {
      return EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1$lambda$1(
         this.$entities$inlined.iterator()
      )
   }
}
