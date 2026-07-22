package com.gitlab.minecraft_defense_force.asm.particle

import net.minecraft.client.particle.EntitySplashFX
import net.minecraft.world.World

public class CustomParticleSplashWater(p_i1230_1_: World?,
   p_i1230_2_: Double,
   p_i1230_4_: Double,
   p_i1230_6_: Double,
   p_i1230_8_: Double,
   p_i1230_10_: Double,
   p_i1230_12_: Double
) : EntitySplashFX(p_i1230_1_, p_i1230_2_, p_i1230_4_, p_i1230_6_, p_i1230_8_, p_i1230_10_, p_i1230_12_) {
   init {
      this.field_70181_x += p_i1230_10_
      this.field_70544_f = 4.0F
   }
}
