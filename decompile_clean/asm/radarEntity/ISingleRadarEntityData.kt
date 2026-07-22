package com.gitlab.minecraft_defense_force.asm.radarEntity


public interface ISingleRadarEntityData : IRadarEntityData {
   public val entityID: Int

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getKind(`$this`: ISingleRadarEntityData): TargetKind {
         DefaultImpls.getKind(`$this`)
      }
   }
}
