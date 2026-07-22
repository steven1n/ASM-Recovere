package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4

import com.gitlab.minecraft_defense_force.asm.modelLoader.ModelBaseParallelLoad
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase
import cpw.mods.fml.client.FMLClientHandler
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom
import org.lwjgl.opengl.GL11

@SideOnly(Side.CLIENT)
public class Mk455inchGunMod4Model : ModelBaseParallelLoad<TileMk455inchGunBase> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var mk45: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk45_5inch_gun_mod4.mqo"))
         this.mk45 = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderBase() {
      this.mk45.renderPart("objBase")
   }

   private fun renderYaw() {
      this.mk45.renderPart("objYaw")
   }

   private fun renderPitch() {
      this.mk45.renderPart("objPitch")
   }

   private fun renderGun() {
      this.mk45.renderPart("objGun")
   }

   protected open fun render(tile: TileMk455inchGunBase) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.renderBase()
      GL11.glRotated(-tile.getAngYaw() + (double)90, 0.0, 1.0, 0.0)
      this.renderYaw()
      GL11.glTranslated(0.0, 2.23, -0.19)
      GL11.glRotated(-tile.getAngPitch(), 1.0, 0.0, 0.0)
      this.renderPitch()
      GL11.glTranslated(0.0, 0.0, -tile.getGunLong())
      this.renderGun()
   }
}
