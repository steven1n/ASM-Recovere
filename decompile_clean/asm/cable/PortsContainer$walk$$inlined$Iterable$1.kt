package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.markers.KMappedMarker

// $VF: local visibility outside of methodSupplier
internal class `PortsContainer$walk$$inlined$Iterable$1` : java.lang.Iterable<ICableUpdateTile>, KMappedMarker {
   fun `PortsContainer$walk$$inlined$Iterable$1`(var1: PortsContainer) {
      this.this$0 = var1
   }

   public override operator fun iterator(): Iterator<Any> {
      return PortsContainer.Walker(this.this$0).walk()
   }
}
