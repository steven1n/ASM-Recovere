package com.gitlab.minecraft_defense_force.asm.missile.entity

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class EntitySRBOC : EntityMissileBase {
   @JvmStatic
   public EntitySRBOC.Companion Companion = EntitySRBOC.Companion(null);

   protected override fun explode(explosionEntity: Entity) {
      this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t, this.field_70163_u, this.field_70161_v, 6.0F, true)
   }

   override fun func_70106_y() {
      if (this.field_70170_p.field_72995_K) {
         var i: Int = 0

         for (m in 30..i) {
            this.field_70170_p.func_72869_a("explode", this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian() * (double)2 - (double)1, this.field_70146_Z.nextGaussian() * (double)2 - (double)1, this.field_70146_Z.nextGaussian() * (double)2 - (double)1)
         }
      }

      super.func_70106_y()
   }

   public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {
      super(world, false)
      this.func_70105_a(0.4F, 0.4F)
   }

   fun EntitySRBOC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, Cell: Int, x: Double, y: Double, z: Double, pitch: Double, yaw: Double, missileID: Int) {
      super(tileSC, tileL, Cell, x, y, z, missileID, null)
      this.func_70105_a(0.4F, 0.4F)
      this.field_70125_A = (float)pitch
      this.field_70177_z = (float)yaw
      this.field_70181_x = 1.5 * Math.sin(Math.toRadians(pitch))
      val xz: Double = 1.5 * Math.cos(Math.toRadians(pitch))
      this.field_70159_w = xz * Math.cos(Math.toRadians(yaw))
      this.field_70179_y = xz * Math.sin(Math.toRadians(yaw))
      this.setTileNullCheck(false)
   }

   public companion object
}
