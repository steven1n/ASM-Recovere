package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D

public sealed class WeaponEntityData private constructor() {
   public final val pos: Vec3D
      public final get() {
         return Vec3D(
            this.getPosX(),
            this.getPosY(),
            this.getPosZ()
         )
      }


   public abstract val posX: Double

   public abstract val posY: Double

   public abstract val posZ: Double

   public abstract val height: Float

   public abstract val lastTickPosX: Double

   public abstract val lastTickPosY: Double

   public abstract val lastTickPosZ: Double

   public abstract val prevPosX: Double

   public abstract val prevPosY: Double

   public abstract val prevPosZ: Double

   public abstract val entityString: String

   public abstract val isDead: Boolean

   public abstract fun canAttackWithItem(): Boolean {
   }
}
