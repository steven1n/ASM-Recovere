package com.gitlab.minecraft_defense_force.asm.particle

import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.particle.EntityFX
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import net.minecraft.world.World

public abstract class CustomParticleBase : EntityFX {
   protected final lateinit var renderer: TextureManager
      internal set

   protected final var smokeParticleScale: Float
      internal set

   @JvmStatic
   private ResourceLocation PARTICLE_TEXTURES = ResourceLocation("textures/particle/particles.png");
   @JvmStatic
   public CustomParticleBase.Companion Companion = CustomParticleBase.Companion(null);

   open fun func_70539_a(
      p_70539_1_: Tessellator, p_70539_2_: Float, p_70539_3_: Float, p_70539_4_: Float, p_70539_5_: Float, p_70539_6_: Float, p_70539_7_: Float
   ) {
      this.renderer.func_110577_a(PARTICLE_TEXTURES)
      var f6: Float = this.field_70547_e / (this.field_70546_d + p_70539_2_) * 32.0F
      if (this.field_70547_e / (this.field_70546_d + p_70539_2_) * 32.0F < 0.0F) {
         f6 = 0.0F
      }

      if (f6 > 1.0F) {
         f6 = 1.0F
      }

      this.field_70544_f = this.smokeParticleScale * f6
      super.func_70539_a(p_70539_1_, p_70539_2_, p_70539_3_, p_70539_4_, p_70539_5_, p_70539_6_, p_70539_7_)
   }

   open fun func_70013_c(p_70013_1_: Float): Float {
      var f1: Float = this.field_70547_e / ((float)this.field_70546_d * 2 + p_70013_1_)
      if (this.field_70547_e / ((float)this.field_70546_d * 2 + p_70013_1_) < 0.0F) {
         f1 = 0.0F
      }

      if (f1 > 1.0F) {
         f1 = 1.0F
      }

      super.func_70013_c(p_70013_1_) * f1 + 1.0F - f1
   }

   open fun CustomParticleBase(p_i1218_1_: World?, p_i1218_2_: Double, p_i1218_4_: Double, p_i1218_6_: Double) {
      super(p_i1218_1_, p_i1218_2_, p_i1218_4_, p_i1218_6_)
   }

   open fun CustomParticleBase(p_i1219_1_: World?, p_i1219_2_: Double, p_i1219_4_: Double, p_i1219_6_: Double, p_i1219_12_: Double) {
      super(p_i1219_1_, p_i1219_2_, p_i1219_4_, p_i1219_6_, 0.0, 0.0, p_i1219_12_)
   }

   public companion object {
      @JvmStatic
      protected final val PARTICLE_TEXTURES: ResourceLocation
   }
}
