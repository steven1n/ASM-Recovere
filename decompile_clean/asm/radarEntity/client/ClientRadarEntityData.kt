package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.TargetKind
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

public sealed class ClientRadarEntityData : IRadarEntityData, Serializable {
   public final var entityName: String
      internal set

   public final var status: RadarEntityStatus
      internal set

   public final val trNo: Int
   private final var posBuff0: Vec3D
   private final var posBuff1: Vec3D
   private final var timeBuff1: Int

   protected final lateinit var erAccess: ClientEntityRadarAccess
      internal set

   @JvmStatic
   public int COMPLEX = 0;
   @JvmStatic
   public int SINGLE = 1;
   @JvmStatic
   public ClientRadarEntityData.Companion Companion = ClientRadarEntityData.Companion(null);

   public open val entityPos: Vec3D
      public open get() {
         return this.posBuff0
      }


   public final val entityX: Double
      public final get() {
         return this.getEntityPos()
            .x
      }


   public final val entityY: Double
      public final get() {
         return this.getEntityPos()
            .y
      }


   public final val entityZ: Double
      public final get() {
         return this.getEntityPos()
            .z
      }


   public final val motionX: Double
      public final get() {
         return (this.posBuff0.x - this.posBuff1.x) / this.timeBuff1
      }


   public final val motionY: Double
      public final get() {
         return (this.posBuff0.y - this.posBuff1.y) / this.timeBuff1
      }


   public final val motionZ: Double
      public final get() {
         return (this.posBuff0.z - this.posBuff1.z) / this.timeBuff1
      }


   public abstract override fun toString(): String {
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData")
      } else {
         return this.trNo == (other as ClientRadarEntityData).trNo
      }
   }

   public override fun hashCode(): Int {
      return this.trNo
   }

   public abstract var ally: Ally
      internal final set

   public fun bindFor(era: ClientEntityRadarAccess) {
      this.erAccess = era
   }

   protected abstract fun updateValuesFromERA() {
   }

   public fun update(packet: ClientRadarEntityData) {
      if (packet.trNo != this.trNo) {
         throw IllegalArgumentException(
            "invalid packet.trNo".toString()
         ) as java.lang.Throwable
      } else {
         this.entityName = packet.entityName
         this.posBuff0 = packet.posBuff0
         this.posBuff1 = packet.posBuff1
         this.timeBuff1 = packet.timeBuff1
         this.status = packet.status
         this.updateCustomData(packet)
         this.updateValuesFromERA()
      }
   }

   protected abstract fun updateCustomData(packet: ClientRadarEntityData) {
   }

   public fun writeData(out: DataOutput) {
      out.writeUTF(this.entityName)
      out.writeByte(this.status.getId())
      out.writeInt(this.trNo)
      UtilKt.writeVec3D(out, this.posBuff0)
      UtilKt.writeVec3D(out, this.posBuff1)
      out.writeInt(this.timeBuff1)
      if (this is ComplexClientRadarEntityData) {
         out.writeByte(0)
         this as ComplexClientRadarEntityData.writeThisData$ASM__1_7_10_(out)
      } else if (this is SingleClientRadarEntityData) {
         out.writeByte(1)
         this as SingleClientRadarEntityData.writeThisData$ASM__1_7_10_(out)
      }
   }

   private constructor(baseData: ServerRadarEntityData, dummy1: Int)  {
      this.status = baseData.status
      this.entityName = baseData.entityName
      this.trNo = baseData.trNo
      this.posBuff0 = baseData.entityPos
      this.posBuff1 = baseData.entityPosBuff1
      this.timeBuff1 = baseData.timeBuff1
   }

   private constructor(entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int)  {
      this.entityName = entityName
      this.status = status
      this.trNo = trNo
      this.posBuff0 = posBuff0
      this.posBuff1 = posBuff1
      this.timeBuff1 = timeBuff1
   }

   override fun getKind(): TargetKind {
      DefaultImpls.getKind(this)
   }

   public companion object {
      public fun readData(input: DataInput): ClientRadarEntityData {
val entityName: java.lang.String = input.readUTF()
val status: RadarEntityStatus = RadarEntityStatus.Companion.getRadarEntityStatusFromInt(input.readByte())
val trNo: Int = input.readInt()
val posBuff0: Vec3D = UtilKt.readVec3D(input)
val posBuff1: Vec3D = UtilKt.readVec3D(input)
val timeBuff1: Int = input.readInt()
var var10: ClientRadarEntityData
         when (input.readByte()) {
            0 -> {
               val var11: ComplexClientRadarEntityData.Companion = ComplexClientRadarEntityData.Companion
               var10 = var11.readThisData$ASM__1_7_10_(input, entityName, status, trNo, posBuff0, posBuff1, timeBuff1)
            }
            1 -> {
               val var10000: SingleClientRadarEntityData.Companion = SingleClientRadarEntityData.Companion
               var10 = var10000.readThisData$ASM__1_7_10_(input, entityName, status, trNo, posBuff0, posBuff1, timeBuff1)
            }
            else -> throw IllegalStateException(
                  "invalid tag".toString()
               ) as java.lang.Throwable
         }

         return var10
      }
   }
}
