package com.gitlab.minecraft_defense_force.asm.particle

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.particle.EntityFX
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.IIcon
import net.minecraft.world.World
import org.lwjgl.opengl.GL11

@SideOnly(Side.CLIENT)
public class CustomParticleDarkSmoke(renderer: TextureManager,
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
      1
   }

   fun func_70070_b(p_70070_1_: Float): Int {
      var brightByTime: Float = this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_)
      if (this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_) < 0.0F) {
         brightByTime = 0.0F
      }

      if (brightByTime > 1.0F) {
         brightByTime = 1.0F
      }

      this.field_82339_as = brightByTime * 0.2F
      brightByTime = brightByTime * 0.2F
      val i: Int = super.func_70070_b(p_70070_1_)
      var j: Int = i and 120
      val k: Int = i shr 14 and 120
      j = (int)((j + (int)(brightByTime * 5.0F * 16.0F)) * 0.5)
      if ((int)((j + (int)(brightByTime * 5.0F * 16.0F)) * 0.5) > 85) {
         j = 85
      }

      (j or k) shl 7
   }

   override fun func_70539_a(
      tessellator: Tessellator, partialTickTime: Float, rotationX: Float, rotationXZ: Float, rotationZ: Float, rotationYZ: Float, rotationXY: Float
   ) {
      this.field_70550_a = FireParticleIIconManager.INSTANCE.getCustomIcon(this.field_70146_Z.nextInt(4))
      var scaleByTimes: Float = this.field_70547_e / (this.field_70546_d + partialTickTime) * 32.0F
      if (this.field_70547_e / (this.field_70546_d + partialTickTime) * 32.0F < 0.0F) {
         scaleByTimes = 0.0F
      }

      if (scaleByTimes > 1.0F) {
         scaleByTimes = 1.0F
      }

      this.field_70544_f = this.getSmokeParticleScale()
         * scaleByTimes
         * 3.0F
         * 1.5F
         var minU: Float = 0.0F
      var maxU: Float = 0.0F + 0.015609375F
      var minV: Float = 0.0F
      var maxV: Float = 0.0F + 0.015609375F
      val vertexScale: Float = 0.1F * this.field_70544_f
      if (this.field_70550_a != null) {
         minU = this.field_70550_a.func_94214_a((double)0)
         maxU = this.field_70550_a.func_94214_a((double)16)
         minV = this.field_70550_a.func_94207_b((double)0)
         maxV = this.field_70550_a.func_94207_b((double)16.0F)
      }

      GL11.glBlendFunc(770, 1)
      val x: Float = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * partialTickTime - EntityFX.field_70556_an)
      val y: Float = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * partialTickTime - EntityFX.field_70554_ao)
      val z: Float = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * partialTickTime - EntityFX.field_70555_ap)
      tessellator.func_78369_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as)
      tessellator.func_78374_a((double)(x - rotationX * vertexScale - rotationYZ * vertexScale), (double)(y - rotationXZ * vertexScale), (double)(z - rotationZ * vertexScale - rotationXY * vertexScale), (double)minU, (double)maxV)
      tessellator.func_78374_a((double)(x - rotationX * vertexScale + rotationYZ * vertexScale), (double)(y + rotationXZ * vertexScale), (double)(z - rotationZ * vertexScale + rotationXY * vertexScale), (double)minU, (double)minV)
      tessellator.func_78374_a((double)(x + rotationX * vertexScale + rotationYZ * vertexScale), (double)(y + rotationXZ * vertexScale), (double)(z + rotationZ * vertexScale + rotationXY * vertexScale), (double)maxU, (double)minV)
      tessellator.func_78374_a((double)(x + rotationX * vertexScale - rotationYZ * vertexScale), (double)(y - rotationXZ * vertexScale), (double)(z + rotationZ * vertexScale - rotationXY * vertexScale), (double)maxU, (double)maxV)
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
      this.field_70551_j = this.field_70146_Z.nextFloat() * 0.3F + 0.25F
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
