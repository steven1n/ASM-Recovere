package com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher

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
public class HMLauncherModel : DirectionModelParallelLoad<TileHMLauncher> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var model: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk141_hml.mqo"))
         this.model = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/mk141.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      this.model.renderAll()
   }

   protected open fun render(tileHMLauncher: TileHMLauncher) {
      GL11.glScaled(2.0, 2.0, 2.0)
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.renderB()
   }
}
