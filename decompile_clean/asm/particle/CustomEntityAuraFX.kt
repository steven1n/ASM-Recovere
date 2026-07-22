package com.gitlab.minecraft_defense_force.asm.particle

import net.minecraft.client.particle.EntityAuraFX
import net.minecraft.world.World

public class CustomEntityAuraFX(p_i1232_1_: World?,
   p_i1232_2_: Double,
   p_i1232_4_: Double,
   p_i1232_6_: Double,
   p_i1232_8_: Double,
   p_i1232_10_: Double,
   p_i1232_12_: Double
) : EntityAuraFX(p_i1232_1_, p_i1232_2_, p_i1232_4_, p_i1232_6_, p_i1232_8_, p_i1232_10_, p_i1232_12_) {
   init {
      this.field_70544_f *= 4.0F
      this.field_70159_w /= 0.02F
      this.field_70181_x /= 0.02F
      this.field_70179_y /= 0.02F
   }
}
