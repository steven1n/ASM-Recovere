package com.gitlab.minecraft_defense_force.asm.weapon.mk137CHLauncher

import com.gitlab.minecraft_defense_force.asm.modelLoader.DirectionModelParallelLoad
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
public class CHLauncherModel : DirectionModelParallelLoad<TileCHLauncher> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var Mk137b: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk137_launcher_srboc.mqo"))
         this.Mk137b = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      this.Mk137b.renderOnly(arrayOf("base"))
   }

   private fun renderCani1() {
      this.Mk137b.renderOnly(arrayOf("cani1"))
   }

   private fun renderCani2() {
      this.Mk137b.renderOnly(arrayOf("cani2"))
   }

   private fun renderCani3() {
      this.Mk137b.renderOnly(arrayOf("cani3"))
   }

   private fun renderCani4() {
      this.Mk137b.renderOnly(arrayOf("cani4"))
   }

   private fun renderCani5() {
      this.Mk137b.renderOnly(arrayOf("cani5"))
   }

   private fun renderCani6() {
      this.Mk137b.renderOnly(arrayOf("cani6"))
   }

   protected open fun render(tileCHLauncher: TileCHLauncher) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      GL11.glScaled(0.5, 0.5, 0.5)
      GL11.glRotated(45.0, 0.0, 1.0, 0.0)
      this.renderB()
      this.renderCani1()
      this.renderCani2()
      this.renderCani3()
      this.renderCani4()
      this.renderCani5()
      this.renderCani6()
   }
}
