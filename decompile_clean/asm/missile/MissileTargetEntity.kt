package com.gitlab.minecraft_defense_force.asm.missile

import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D

public sealed class MissileTargetEntity private constructor() : MissileTarget() {
   public abstract val target: IRadarEntityData

   public open val position: Vec3D
      public open get() {
         return this.getTarget().getEntityPos()
      }

}
