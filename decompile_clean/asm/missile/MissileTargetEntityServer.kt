package com.gitlab.minecraft_defense_force.asm.missile

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import kotlin.jvm.internal.Intrinsics

public data class MissileTargetEntityServer(target: ServerRadarEntityData) : MissileTargetEntity {
   public open val target: ServerRadarEntityData

   private fun writeObject(stream: ObjectOutputStream) {
      throw IllegalStateException(
         "serialize unsupported".toString()
      ) as java.lang.Throwable
   }

   private fun readObject(stream: ObjectInputStream) {
      throw IllegalStateException(
         "serialize unsupported".toString()
      ) as java.lang.Throwable
   }

   init {
      Intrinsics.checkParameterIsNotNull(target, "target")
      super(null)
      this.target = target
   }

   public operator fun component1(): ServerRadarEntityData {
      return this.getTarget()
   }

   public fun copy(
      target: ServerRadarEntityData = this.getTarget()
   ): MissileTargetEntityServer {
      return MissileTargetEntityServer(target)
   }

   public override fun toString(): String {
      return StringBuilder().append("MissileTargetEntityServer(target=").append(this.getTarget()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: ServerRadarEntityData = this.getTarget()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is MissileTargetEntityServer
            && Intrinsics.areEqual(this.getTarget(), var1 as MissileTargetEntityServer.getTarget())
         } else {
         return true
      }
   }
}
