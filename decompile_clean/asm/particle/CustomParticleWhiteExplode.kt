package com.gitlab.minecraft_defense_force.asm.particle

import net.minecraft.client.particle.EntityExplodeFX
import net.minecraft.world.World

public class CustomParticleWhiteExplode @JvmOverloads  public constructor(p_i1205_1_: World?,
   p_i1205_2_: Double,
   p_i1205_4_: Double,
   p_i1205_6_: Double,
   p_i1205_8_: Double,
   p_i1205_10_: Double,
   p_i1205_12_: Double,
   bright: Double = 0.9,
   flare: Boolean = false
) : EntityExplodeFX(p_i1205_1_, p_i1205_2_, p_i1205_4_, p_i1205_6_, p_i1205_8_, p_i1205_10_, p_i1205_12_) {
   fun func_70071_h_() {
      super.func_70071_h_()
      this.field_70181_x -= 0.0025
   }

   init {
      var brightx: Double = bright
      if (bright == 0.0) {
         brightx = 0.9
      }

      this.field_70551_j = this.field_70146_Z.nextFloat() * 0.1F + (float)brightx
      this.field_70553_i = this.field_70551_j
      this.field_70552_h = this.field_70553_i
      this.field_70547_e = (int)(64.0 / (this.field_70146_Z.nextFloat() * 0.8 + 0.2)) + 2
      this.field_70544_f = this.field_70146_Z.nextFloat() * 2.0F + 2.2F
      this.field_70181_x = this.field_70181_x + (this.field_70146_Z.nextDouble() * 0.1 - 0.113)
      if (flare) {
         this.field_70181_x = this.field_70181_x + (this.field_70146_Z.nextDouble() * 0.3 - 0.125)
         this.field_70159_w = this.field_70159_w + (this.field_70146_Z.nextDouble() * 0.3 - 0.15)
         this.field_70179_y = this.field_70179_y + (this.field_70146_Z.nextDouble() * 0.3 - 0.15)
      }
   }

   @JvmOverloads
   fun CustomParticleWhiteExplode(
      p_i1205_1_: World?,
      p_i1205_2_: Double,
      p_i1205_4_: Double,
      p_i1205_6_: Double,
      p_i1205_8_: Double,
      p_i1205_10_: Double,
      p_i1205_12_: Double,
      bright: Double
   ) {
      this(p_i1205_1_, p_i1205_2_, p_i1205_4_, p_i1205_6_, p_i1205_8_, p_i1205_10_, p_i1205_12_, bright, false, 256, null)
   }

   @JvmOverloads
   fun CustomParticleWhiteExplode(
      p_i1205_1_: World?, p_i1205_2_: Double, p_i1205_4_: Double, p_i1205_6_: Double, p_i1205_8_: Double, p_i1205_10_: Double, p_i1205_12_: Double
   ) {
      this(p_i1205_1_, p_i1205_2_, p_i1205_4_, p_i1205_6_, p_i1205_8_, p_i1205_10_, p_i1205_12_, 0.0, false, 384, null)
   }
}
