package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponRadarEntityData
import kotlin.jvm.internal.markers.KMappedMarker

// $VF: local visibility outside of methodSupplier
internal class `EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1$lambda$1` : java.util.Iterator<WeaponRadarEntityData>, KMappedMarker {
   fun `EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1$lambda$1`(`$captured_local_variable$0`: java.util.Iterator) {
      this.$iterator = `$captured_local_variable$0`
   }

   public override operator fun hasNext(): Boolean {
      return this.$iterator.hasNext()
   }

   public open operator fun next(): WeaponRadarEntityData {
      return WeaponRadarEntityData(
         this.$iterator.next() as ServerRadarEntityData
      )
   }

   override fun remove() {
      throw UnsupportedOperationException("Operation is not supported for read-only collection")
   }
}
