package com.gitlab.minecraft_defense_force.asm.particle

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.IIcon
import net.minecraft.world.World

@SideOnly(Side.CLIENT)
public class CustomParticleFlueGas(renderer: TextureManager,
      p_i1226_1_: World?,
      p_i1226_2_: Double,
      p_i1226_4_: Double,
      p_i1226_6_: Double,
      p_i1226_8_: Double,
      p_i1226_10_: Double,
      p_i1226_12_: Double,
      p_i1226_14_: Float,
      dpy: Double
   )
   : CustomParticleBase {
   private final val deadPosY: Double

   fun func_70537_b(): Int {
      0
   }

   fun func_110125_a(p_110125_1_: IIcon) {
      this.field_70550_a = p_110125_1_
   }

   fun func_70536_a(p_70536_1_: Int) {
      this.field_94054_b = p_70536_1_ % 16
      this.field_94055_c = p_70536_1_ / 16
   }

   fun func_70070_b(p_70070_1_: Float): Int {
      var f1: Float = this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_)
      if (this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_) < 0.0F) {
         f1 = 0.0F
      }

      if (f1 > 1.0F) {
         f1 = 1.0F
      }

      val i: Int = super.func_70070_b(p_70070_1_)
      var j: Int = i and 255
      val k: Int = i shr 16 and 255
      j = j + (int)(f1 * 15.0F * 16.0F)
      if (j + (int)(f1 * 15.0F * 16.0F) > 240) {
         j = 240
      }

      (j or k) shl 7
   }

   fun func_70071_h_() {
      this.field_70169_q = this.field_70165_t
      this.field_70167_r = this.field_70163_u
      this.field_70166_s = this.field_70161_v
      if (this.field_70546_d++ >= this.field_70547_e) {
         this.func_70106_y()
      }

      if (this.deadPosY != 0.0 && this.field_70163_u > this.deadPosY) {
         this.func_70106_y()
      }

      this.func_70536_a(7 - (this.field_70547_e - this.field_70546_d) * 8 / this.field_70547_e)
      this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y)
      this.field_70181_x += 0.005
      if (Math.abs(this.field_70159_w) > 0.01) {
         this.field_70159_w *= 0.8
      }

      if (this.field_70181_x > 0.2) {
         this.field_70181_x *= 0.9
      }

      if (Math.abs(this.field_70179_y) > 0.01) {
         this.field_70179_y *= 0.8
      }

      if (this.field_70122_E && this.field_70547_e > 5) {
         this.field_70546_d = 5
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(renderer, "renderer")
      super(p_i1226_1_, p_i1226_2_, p_i1226_4_, p_i1226_6_, 0.0)
      this.field_70159_w *= 0.1F
      this.field_70181_x *= 0.1F
      this.field_70179_y *= 0.1F
      this.field_70159_w += p_i1226_8_
      this.field_70181_x += p_i1226_10_
      this.field_70179_y += p_i1226_12_
      this.field_70551_j = this.field_70146_Z.nextFloat() * 0.25F + 0.75F
      this.field_70553_i = this.field_70551_j
      this.field_70552_h = this.field_70553_i
      this.field_70544_f = this.field_70146_Z.nextFloat() * 2.0F
      this.setSmokeParticleScale(this.field_70544_f)
      this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2)) * 5
      this.field_70547_e = (int)(this.field_70547_e * p_i1226_14_)
      this.field_70145_X = true
      this.setRenderer(renderer)
      this.deadPosY = if (p_i1226_4_ != 0.0) dpy + p_i1226_4_ else 0.0
   }

   public constructor(renderer: TextureManager,
      p_i1225_1_: World?,
      p_i1225_2_: Double,
      p_i1225_4_: Double,
      p_i1225_6_: Double,
      p_i1225_8_: Double,
      p_i1225_10_: Double,
      p_i1225_12_: Double,
      dpy: Double
   ) : Intrinsics.checkParameterIsNotNull(renderer, "renderer") {
      this(renderer, p_i1225_1_, p_i1225_2_, p_i1225_4_, p_i1225_6_, p_i1225_8_, p_i1225_10_, p_i1225_12_, 1.0F, dpy)
   }
}
