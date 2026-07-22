package com.gitlab.minecraft_defense_force.asm.missile

import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

public data class MissileTargetEntityClient(target: ClientRadarEntityData) : MissileTargetEntity, Serializable {
   public open val target: ClientRadarEntityData

   init {
      Intrinsics.checkParameterIsNotNull(target, "target")
      super(null)
      this.target = target
   }

   public operator fun component1(): ClientRadarEntityData {
      return this.getTarget()
   }

   public fun copy(
      target: ClientRadarEntityData = this.getTarget()
   ): MissileTargetEntityClient {
      return MissileTargetEntityClient(target)
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileTargetEntityClient(target=").append(this.getTarget()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: ClientRadarEntityData = this.getTarget()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is MissileTargetEntityClient
            && Intrinsics.areEqual(this.getTarget(), var1 as MissileTargetEntityClient.getTarget())
         } else {
         return true
      }
   }
}
