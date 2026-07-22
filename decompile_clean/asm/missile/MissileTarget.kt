package com.gitlab.minecraft_defense_force.asm.missile

import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import java.io.Serializable
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics

public sealed class MissileTarget private constructor() : Serializable {
   @JvmStatic
   private int TARGET_POSITION = 0;
   @JvmStatic
   private int TARGET_ENTITY_CLIENT = 1;
   @JvmStatic
   public MissileTarget.Companion Companion = MissileTarget.Companion(null);

   public abstract val position: Vec3D

   public fun writeData(out: DataOutput) {
      if (this is MissileTargetPosition) {
         out.writeByte(0)
         UtilKt.writeVec3D(out, this as MissileTargetPosition.getTarget())
      } else if (this is MissileTargetEntityServer) {
         out.writeByte(1)
         ClientRadarEntityDataKt.ClientRadarEntityData(this as MissileTargetEntityServer.getTarget()).writeData(out)
      } else if (this is MissileTargetEntityClient) {
         out.writeByte(1)
         this as MissileTargetEntityClient.getTarget().writeData(out)
      }
   }

   public fun asServer(): MissileTargetEntityServer {
      if (this == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer")
      } else {
         return this as MissileTargetEntityServer
      }
   }

   public fun asClient(): MissileTargetEntityClient {
      if (this == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient")
      } else {
         return this as MissileTargetEntityClient
      }
   }

   public fun asPosition(): MissileTargetPosition {
      if (this == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition")
      } else {
         return this as MissileTargetPosition
      }
   }

   public companion object {
      public fun readData(input: DataInput): MissileTarget {
         val tag: Int = input.readByte()
         val var10000: MissileTarget
         if (tag == 0) {
            var10000 = MissileTargetPosition(
               UtilKt.readVec3D(input)
            )
         } else {
            if (tag != 1) {
               val var4: Array<Any> = arrayOf(Integer.valueOf(tag))
               val var8: java.lang.String = String.format("invalid tag: %02x", Arrays.copyOf(var4, var4.length))
               throw IllegalStateException(var8.toString()) as java.lang.Throwable
            }

            var10000 = MissileTargetEntityClient(
               ClientRadarEntityData.Companion.readData(input)
            )
         }

         return var10000
      }
   }
}
