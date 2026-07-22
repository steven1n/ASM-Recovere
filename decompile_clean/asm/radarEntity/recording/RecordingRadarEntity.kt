package com.gitlab.minecraft_defense_force.asm.radarEntity.recording

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ComplexClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.SingleClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ComplexServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics

public data class RecordingRadarEntity(trackNo: Int,
   posX: Double,
   posY: Double,
   posZ: Double,
   motionX: Double,
   motionZ: Double,
   name: String,
   ally: Ally,
   status: RadarEntityStatus,
   complexTrNo: Int?,
   complexElements: Set<Int>?
) {
   public final val trackNo: Int
   public final val posX: Double
   public final val posY: Double
   public final val posZ: Double
   public final val motionX: Double
   public final val motionZ: Double
   public final val name: String
   public final val ally: Ally
   public final val status: RadarEntityStatus
   public final val complexTrNo: Int?
   public final val complexElements: Set<Int>?

   public fun toRadarEntity(): ClientRadarEntityData {
      return if (this.complexElements != null)
         ComplexClientRadarEntityData.Companion.fromRecording$ASM__1_7_10_(this)
         else
         SingleClientRadarEntityData.Companion.fromRecording(this)
      }

   init {
      Intrinsics.checkParameterIsNotNull(name, "name")
      Intrinsics.checkParameterIsNotNull(ally, "ally")
      Intrinsics.checkParameterIsNotNull(status, "status")
      super()
      this.trackNo = trackNo
      this.posX = posX
      this.posY = posY
      this.posZ = posZ
      this.motionX = motionX
      this.motionZ = motionZ
      this.name = name
      this.ally = ally
      this.status = status
      this.complexTrNo = complexTrNo
      this.complexElements = complexElements
   }

   public constructor(data: ServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(data, "data") {
      var `$this$mapTo$iv`: java.lang.Double = data.entityPos.x
      val var12: Int = data.trNo
      val var13: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10002: Double = var13 ?: 0.0
      `$this$mapTo$iv` = data.entityPos.y
      val var15: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10003: Double = var15 ?: 0.0
      `$this$mapTo$iv` = data.entityPos.z
      val var17: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10004: Double = var17 ?: 0.0
      `$this$mapTo$iv` = data.motion.x
      val var19: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10005: Double = var19 ?: 0.0
      `$this$mapTo$iv` = data.motion.z
      val var21: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10000: RecordingRadarEntity = this
      var var10001: Int = var12
      var10002 = var10002
      var10003 = var10003
      var10004 = var10004
      var10005 = var10005
      val var10006: Double = var21 ?: 0.0
      val var10007: java.lang.String = data.entityName
      val var10008: Ally = data.ally
      val var10009: RadarEntityStatus = data.status
      var var10010: SingleServerRadarEntityData = data
      if (data !is SingleServerRadarEntityData) {
         var10010 = null
      }

      run label105@{
         var10010 = var10010
         if (var10010 != null) {
            val var107: ComplexServerRadarEntityData = var10010.registerComplex
            if (var107 != null) {
               var108 = var107.getTrNo()
               return@label105
            }
         }

         var108 = null
      }

      var var10011: ComplexServerRadarEntityData = data
      if (data !is ComplexServerRadarEntityData) {
         var10011 = null
      }

      run label111@{
         var10011 = var10011
         if (var10011 != null) {
            val var110: java.util.Set = var10011.entityList
            if (var110 != null) {
               val var33: java.lang.Iterable = var110
               val var39: java.util.Collection = LinkedHashSet()

               for (`item$iv` in var33) {
                  var39.add((`item$iv` as SingleServerRadarEntityData).getTrNo())
               }

               var10000 = this
               var10001 = var12
               var10002 = var10002
               var10003 = var10003
               var10004 = var10004
               var10005 = var10005
               var111 = var39 as java.util.Set
               return@label111
            }
         }

         var111 = null
      }

      var10000./* $VF: Unable to resugar constructor */<init>(
         var10001, var10002, var10003, var10004, var10005, var10006, var10007, var10008, var10009, var108, var111
      )
   }

   public operator fun component1(): Int {
      return this.trackNo
   }

   public operator fun component2(): Double {
      return this.posX
   }

   public operator fun component3(): Double {
      return this.posY
   }

   public operator fun component4(): Double {
      return this.posZ
   }

   public operator fun component5(): Double {
      return this.motionX
   }

   public operator fun component6(): Double {
      return this.motionZ
   }

   public operator fun component7(): String {
      return this.name
   }

   public operator fun component8(): Ally {
      return this.ally
   }

   public operator fun component9(): RadarEntityStatus {
      return this.status
   }

   public operator fun component10(): Int? {
      return this.complexTrNo
   }

   public operator fun component11(): Set<Int>? {
      return this.complexElements
   }

   public fun copy(
      trackNo: Int = this.trackNo,
      posX: Double = this.posX,
      posY: Double = this.posY,
      posZ: Double = this.posZ,
      motionX: Double = this.motionX,
      motionZ: Double = this.motionZ,
      name: String = this.name,
      ally: Ally = this.ally,
      status: RadarEntityStatus = this.status,
      complexTrNo: Int? = this.complexTrNo,
      complexElements: Set<Int>? = this.complexElements
   ): RecordingRadarEntity {
      return RecordingRadarEntity(trackNo, posX, posY, posZ, motionX, motionZ, name, ally, status, complexTrNo, complexElements)
   }

   public override fun toString(): String {
      return StringBuilder().append("RecordingRadarEntity(trackNo=").append(this.trackNo).append(", posX=").append(this.posX).append(", posY=").append(this.posY).append(", posZ=").append(this.posZ).append(", motionX=").append(this.motionX).append(", motionZ=").append(this.motionZ).append(", name=").append(this.name).append(", ally=").append(this.ally).append(", status=").append(this.status).append(", complexTrNo=").append(this.complexTrNo).append(", complexElements=").append(this.complexElements).append(")").toString()
   }

   public override fun hashCode(): Int {
      var var10000: Int = this.trackNo * 31
      var var10001: Long = Double.doubleToLongBits(this.posX)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.posY)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.posZ)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.motionX)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.motionZ)
      return (
               (
                        (
                                 (
                                          (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
                                             + (
                                                if (this.name != null)
                                                   this.name.hashCode()
                                                   else
                                                   0
                                             )
                                       )
                                       * 31
                                    + (
                                       if (this.ally != null)
                                          this.ally.hashCode()
                                          else
                                          0
                                    )
                              )
                              * 31
                           + (
                              if (this.status != null)
                                 this.status.hashCode()
                                 else
                                 0
                           )
                     )
                     * 31
                  + (
                     if (this.complexTrNo != null)
                        this.complexTrNo.hashCode()
                        else
                        0
                  )
            )
            * 31
         + (
            if (this.complexElements != null)
               this.complexElements.hashCode()
               else
               0
         )
      }

   public override operator fun equals(other: Any?): Boolean {
      label41@
      if (this != var1) {
         return var1 is RecordingRadarEntity
            && this.trackNo == (var1 as RecordingRadarEntity).trackNo
            && Double.compare(this.posX, (var1 as RecordingRadarEntity).posX)
               == 0
            && Double.compare(this.posY, (var1 as RecordingRadarEntity).posY)
               == 0
            && Double.compare(this.posZ, (var1 as RecordingRadarEntity).posZ)
               == 0
            && Double.compare(this.motionX, (var1 as RecordingRadarEntity).motionX)
               == 0
            && Double.compare(this.motionZ, (var1 as RecordingRadarEntity).motionZ)
               == 0
            && Intrinsics.areEqual(this.name, (var1 as RecordingRadarEntity).name)
            && Intrinsics.areEqual(this.ally, (var1 as RecordingRadarEntity).ally)
            && Intrinsics.areEqual(this.status, (var1 as RecordingRadarEntity).status)
            && Intrinsics.areEqual(this.complexTrNo, (var1 as RecordingRadarEntity).complexTrNo)
            && Intrinsics.areEqual(this.complexElements, (var1 as RecordingRadarEntity).complexElements)
         } else {
         return true
      }
   }
}
