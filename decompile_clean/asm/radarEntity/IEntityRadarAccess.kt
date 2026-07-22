package com.gitlab.minecraft_defense_force.asm.radarEntity

import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.Intrinsics

public interface IEntityRadarAccess<RadarEntityData extends IRadarEntityData> {
   public var radarSearchPosition: Vec3I
      internal final set

   public val entityList: Collection<Any>

   public var dataUpdate: Boolean
      internal final set

   public val listRMED: Set<Any>

   public abstract fun getEntityDataFromTrack(trackNo: Int): Any? {
   }

   public abstract fun addRadarEntity(entity: Any) {
   }

   public open fun lostRadarEntity(entity: Any) {
   }

   public abstract fun lostRadarEntityByTrack(trackNo: Int) {
   }

   public abstract fun containsEntityByTrack(trackNo: Int): Boolean {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun <RadarEntityData extends IRadarEntityData> lostRadarEntity(`$this`: IEntityRadarAccess<RadarEntityData>, entity: RadarEntityData) {
         `$this`.lostRadarEntityByTrack(entity.getTrNo())
      }
   }
}
