package com.gitlab.minecraft_defense_force.asm.radarEntity

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D

public interface IRadarEntityData {
   public val entityPos: Vec3D

   public val trNo: Int

   public val status: RadarEntityStatus

   public val entityName: String

   public var ally: Ally
      internal final set

   public open val kind: TargetKind
      public open get() {
      }


   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getKind(`$this`: IRadarEntityData): TargetKind {
         TargetKind.Companion.getByYPos(`$this`.getEntityPos()
               .y)
      }
   }
}
