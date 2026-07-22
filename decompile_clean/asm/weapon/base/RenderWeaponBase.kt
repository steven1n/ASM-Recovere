package com.gitlab.minecraft_defense_force.asm.weapon.base

import com.gitlab.minecraft_defense_force.asm.modelLoader.RenderEntityParallelLoad
import cpw.mods.fml.client.FMLClientHandler
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.entity.Entity
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public abstract class RenderWeaponBase : RenderEntityParallelLoad {
   private final val renderEngine: TextureManager

   protected abstract val texture: ResourceLocation

   protected abstract fun renderB() {
   }

   open fun func_76986_a(p_76986_1_: Entity, x: Double, y: Double, z: Double, p_76986_8_: Float, p_76986_9_: Float) {
      GL11.glPushMatrix()
      this.renderEngine.func_110577_a(this.getTexture())
      GL11.glTranslatef((float)x, (float)y, (float)z)
      GL11.glRotatef(p_76986_1_.field_70126_B + (p_76986_1_.field_70177_z - p_76986_1_.field_70126_B) * p_76986_9_ - 90.0F, 0.0F, 1.0F, 0.0F)
      GL11.glRotatef(p_76986_1_.field_70127_C + (p_76986_1_.field_70125_A - p_76986_1_.field_70127_C) * p_76986_9_ + 90.0F, 0.0F, 0.0F, 1.0F)
      this.renderB()
      GL11.glPopMatrix()
   }

   open fun func_110775_a(p_110775_1_: Entity?): ResourceLocation {
      this.getTexture()
   }

   open fun RenderWeaponBase() {
      val var10001: FMLClientHandler = FMLClientHandler.instance()
      Intrinsics.checkExpressionValueIsNotNull(var10001, "FMLClientHandler.instance()")
      val var1: TextureManager = var10001.getClient().field_71446_o
      Intrinsics.checkExpressionValueIsNotNull(var1, "FMLClientHandler.instance().client.renderEngine")
      this.renderEngine = var1
   }
}
