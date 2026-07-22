package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RecordingRadarEntity
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ComplexServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

public class SingleClientRadarEntityData private constructor(entityName: String,
      status: RadarEntityStatus,
      trNo: Int,
      posBuff0: Vec3D,
      posBuff1: Vec3D,
      timeBuff1: Int,
      ally: Ally,
      registerComplexTrackNo: Int?
   ) : ClientRadarEntityData(entityName, status, trNo, posBuff0, posBuff1, timeBuff1),
   Serializable {
   public open var ally: Ally
      public open set(value) {
         this.ally = value
      }


   public final var registerComplex: ComplexClientRadarEntityData?
      internal final set(value) {
         this.registerComplex = value
         if (Intrinsics.areEqual(if (value != null)
               Integer.valueOf(value.getTrNo())
               else
               null, this.registerComplexTrackNo) xor true) {
            this.registerComplexTrackNo = if (value != null)
               Integer.valueOf(value.getTrNo())
               else
               null
            }
      }


   public final val size: Int = 20
   private final var registerComplexTrackNo: Int?

   protected override fun updateValuesFromERA() {
      if (this.registerComplexTrackNo != null) {
         var var10001: ClientRadarEntityData = this.getErAccess().getEntityDataFromTrack(this.registerComplexTrackNo.intValue())
         if (var10001 !is ComplexClientRadarEntityData) {
            var10001 = null
         }

         this.setRegisterComplex$ASM__1_7_10_(var10001 as ComplexClientRadarEntityData)
      }
   }

   public override fun toString(): String {
      return StringBuilder().append(this.getEntityName()).append("(trNo=").append(this.getTrNo()).append(", status=").append(this.getStatus()).append(')').toString()
   }

   protected override fun updateCustomData(packet: ClientRadarEntityData) {
      if (packet !is SingleClientRadarEntityData) {
         throw IllegalArgumentException(
            "packet must be SingleClientRadarEntityData".toString()
         ) as java.lang.Throwable
      } else {
         this.setAlly(packet.getAlly())
      }
   }

   internal fun writeThisData(out: DataOutput) {
      out.writeByte(this.getAlly().getMemberID())
      if (this.registerComplexTrackNo != null) {
         val var2: Int = this.registerComplexTrackNo
         out.writeInt(this.registerComplexTrackNo.intValue())
         if (var2 != null) {
            return
         }
      }

      out.writeInt(-1)
   }

   init {
      this.registerComplexTrackNo = registerComplexTrackNo
      this.ally = ally
      this.size = 20
   }

   public constructor(baseData: SingleServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(baseData, "baseData") {
      val var10008: ComplexServerRadarEntityData = baseData.registerComplex
      this(
         baseData.getEntityName(),
         baseData.getStatus(),
         baseData.getTrNo(),
         baseData.getEntityPos(),
         baseData.getEntityPosBuff1(),
         baseData.getTimeBuff1(),
         baseData.ally,
         if (var10008 != null) var10008.getTrNo() else null
      )
   }

   public companion object {
      internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): SingleClientRadarEntityData {
         val var10000: Ally = Ally.Companion.getFFFromInt(input.readByte())
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val var10: Int = Integer.valueOf(input.readInt())
         return SingleClientRadarEntityData(
            entityName,
            status,
            trNo,
            posBuff0,
            posBuff1,
            timeBuff1,
            var10000,
            if (var10.intValue() != -1) var10 else null,
            null
         )
      }

      public fun fromRecording(from: RecordingRadarEntity): SingleClientRadarEntityData {
         return SingleClientRadarEntityData(
            from.getName(),
            from.getStatus(),
            from.getTrackNo(),
            Vec3D(
               from.getPosX(),
               from.getPosY(),
               from.getPosZ()
            ),
            Vec3D(
               from.getPosX()
                  - from.getMotionX(),
               from.getPosY(),
               from.getPosZ()
                  - from.getMotionZ()
            ),
            1,
            from.getAlly(),
            from.getComplexTrNo(),
            null
         )
      }
   }
}
