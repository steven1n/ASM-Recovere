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
import java.util.ArrayList
import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics

public class ComplexClientRadarEntityData private constructor(entityName: String,
      status: RadarEntityStatus,
      trNo: Int,
      posBuff0: Vec3D,
      posBuff1: Vec3D,
      timeBuff1: Int,
      entityEntityTrackList: Set<Int>,
      ally: Ally
   ) : ClientRadarEntityData(entityName, status, trNo, posBuff0, posBuff1, timeBuff1),
   Serializable {
   public final lateinit var entityList: Set<SingleClientRadarEntityData>
      internal set

   public open var ally: Ally
      public open set(value) {
         val var4: java.util.Iterator = this.entityList.iterator()

         while (var4.hasNext()) {
            var4.next() as SingleClientRadarEntityData.setAlly(value)
         }

         this.ally = value
      }


   public final var entityEntityTrackList: Set<Int>
      internal set

   @JvmStatic
   public ComplexClientRadarEntityData.Companion Companion = ComplexClientRadarEntityData.Companion(null);

   protected override fun updateValuesFromERA() {
      if (this.entityList != null) {
         val `$this$filterIsInstanceTo$iv$iv`: java.util.Iterator = this.entityList.iterator()

         while (`$this$filterIsInstanceTo$iv$iv`.hasNext()) {
            `$this$filterIsInstanceTo$iv$iv`.next() as SingleClientRadarEntityData.setRegisterComplex$ASM__1_7_10_(null as ComplexClientRadarEntityData)
         }
      }

      var var22: java.lang.Iterable = this.entityEntityTrackList
      val var25: ClientEntityRadarAccess = this.getErAccess()
      val var32: java.util.Collection = ArrayList()
      val var9: java.util.Iterator = var22.iterator()

      while (var9.hasNext()) {
         val var10000: Any = var25.getEntityDataFromTrack(var9.next() as java.lang.Number.intValue())
         if (var10000 != null) {
            var32.add(var10000)
         }
      }

      var22 = var32 as java.util.List
      val `destination$iv$ivx`: java.util.Collection = ArrayList()
      val var35: java.util.Iterator = var22.iterator()

      while (var35.hasNext()) {
         val var36: Any = var35.next()
         if (var36 is SingleClientRadarEntityData) {
            `destination$iv$ivx`.add(var36)
         }
      }

      this.entityList = CollectionsKt.toSet(`destination$iv$ivx` as java.util.List)
      val var27: java.util.Iterator = this.entityList.iterator()

      while (var27.hasNext()) {
         var27.next() as SingleClientRadarEntityData.setRegisterComplex$ASM__1_7_10_(this)
      }
   }

   protected override fun updateCustomData(packet: ClientRadarEntityData) {
      if (packet !is ComplexClientRadarEntityData) {
         throw IllegalArgumentException(
            "packet must be SingleClientRadarEntityData".toString()
         ) as java.lang.Throwable
      } else {
         this.entityEntityTrackList = (packet as ComplexClientRadarEntityData).entityEntityTrackList
      }
   }

   public override fun toString(): String {
      return StringBuilder().append(this.getEntityName()).append("(trNo=").append(this.getTrNo()).append(", entityEntityTrackList=").append(this.entityEntityTrackList).append(", status=").append(this.getStatus()).append(')').toString()
   }

   internal fun writeThisData(out: DataOutput) {
      val `$this$writeCollection$iv`: DataOutput = out
      val `list$iv`: java.util.Collection = this.entityEntityTrackList
      out.writeInt(this.entityEntityTrackList.size())
      val var5: java.util.Iterator = `list$iv`.iterator()

      while (var5.hasNext()) {
         `$this$writeCollection$iv`.writeInt(var5.next() as java.lang.Number.intValue())
      }

      out.writeByte(this.getAlly().getMemberID())
   }

   init {
      this.entityEntityTrackList = entityEntityTrackList
      this.ally = ally
   }

   public constructor(baseData: ComplexServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(baseData, "baseData") {
      val var10001: java.lang.String = baseData.getEntityName()
      val var10002: RadarEntityStatus = baseData.getStatus()
      val var10003: Int = baseData.getTrNo()
      val var10004: Vec3D = baseData.getEntityPos()
      val var10005: Vec3D = baseData.getEntityPosBuff1()
      val `$this$map$iv`: java.lang.Iterable = baseData.entityList
      val var17: Int = baseData.getTimeBuff1()
      val `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10))

      for (`item$iv$iv` in `$this$map$iv`) {
         `destination$iv$iv`.add((`item$iv$iv` as SingleServerRadarEntityData).getTrNo())
      }

      this(var10001, var10002, var10003, var10004, var10005, var17, CollectionsKt.toSet(`destination$iv$iv`), baseData.ally)
   }

   public companion object {
      internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): ComplexClientRadarEntityData {
         val ally: DataInput = input
         val var23: java.util.Collection = LinkedHashSet()
         val `size$iv`: Int = input.readInt()
         var var24: Int = 0

         for (var15 in `size$iv`..var24) {
            var23.add(Integer.valueOf(ally.readInt()))
         }

         val entityEntityTrackList: java.util.Set = var23 as java.util.Set
         val var10000: Ally = Ally.Companion.getFFFromInt(input.readByte())
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return ComplexClientRadarEntityData(entityName, status, trNo, posBuff0, posBuff1, timeBuff1, entityEntityTrackList, var10000, null)
      }

      internal fun fromRecording(from: RecordingRadarEntity): ComplexClientRadarEntityData {
         val var10000: ComplexClientRadarEntityData = ComplexClientRadarEntityData
         val var10002: java.lang.String = from.getName()
         val var10003: RadarEntityStatus = from.getStatus()
         val var10004: Int = from.getTrackNo()
         val var10005: Vec3D = Vec3D(
            from.getPosX(),
            from.getPosY(),
            from.getPosZ()
         )
         val var10006: Vec3D = Vec3D(
            from.getPosX()
               - from.getMotionX(),
            from.getPosY(),
            from.getPosZ()
               - from.getMotionZ()
         )
         val var10008: java.util.Set = from.getComplexElements()
         if (var10008 == null) {
            Intrinsics.throwNpe()
         }

         var10000./* $VF: Unable to resugar constructor */<init>(
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            1,
            var10008,
            from.getAlly(),
            null
         )
         return var10000
      }
   }
}
