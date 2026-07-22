package com.gitlab.minecraft_defense_force.asm.datalink

import com.gitlab.minecraft_defense_force.asm.radar.IRadarAntenna
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

public data class BmdExtraRadarInfo(bmdTargetEntityIds: Iterable<Int>, bmdRadar: IRadarAntenna) {
   @JvmField
   @NotNull
   public final var bmdTargetEntityIds: Iterable<Int>
      private set

   @JvmField
   @NotNull
   public final var bmdRadar: IRadarAntenna
      private set

   init {
      Intrinsics.checkParameterIsNotNull(bmdTargetEntityIds, "bmdTargetEntityIds")
      Intrinsics.checkParameterIsNotNull(bmdRadar, "bmdRadar")
      super()
      this.bmdTargetEntityIds = bmdTargetEntityIds
      this.bmdRadar = bmdRadar
   }

   public operator fun component1(): Iterable<Int> {
      return this.bmdTargetEntityIds
   }

   public operator fun component2(): IRadarAntenna {
      return this.bmdRadar
   }

   public fun copy(bmdTargetEntityIds: Iterable<Int> = this.bmdTargetEntityIds, bmdRadar: IRadarAntenna = this.bmdRadar): BmdExtraRadarInfo {
      return BmdExtraRadarInfo(bmdTargetEntityIds, bmdRadar)
   }

   public override fun toString(): String {
      return StringBuilder().append("BmdExtraRadarInfo(bmdTargetEntityIds=").append(this.bmdTargetEntityIds).append(", bmdRadar=").append(this.bmdRadar).append(")").toString()
   }

   public override fun hashCode(): Int {
      return (
               if (this.bmdTargetEntityIds != null)
                  this.bmdTargetEntityIds.hashCode()
                  else
                  0
            )
            * 31
         + (if (this.bmdRadar != null) this.bmdRadar.hashCode() else 0)
      }

   public override operator fun equals(other: Any?): Boolean {
      label23@
      if (this != var1) {
         return var1 is BmdExtraRadarInfo
            && Intrinsics.areEqual(this.bmdTargetEntityIds, (var1 as BmdExtraRadarInfo).bmdTargetEntityIds)
            && Intrinsics.areEqual(this.bmdRadar, (var1 as BmdExtraRadarInfo).bmdRadar)
         } else {
         return true
      }
   }
}
