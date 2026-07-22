package com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31

import com.gitlab.minecraft_defense_force.asm.modelLoader.DirectionModelParallelLoad
import cpw.mods.fml.client.FMLClientHandler
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom

@SideOnly(Side.CLIENT)
public class FCS2_31Model : DirectionModelParallelLoad<TileFCS2_31> {
   private final var texture: ResourceLocation?
   private final var CIWSb: IModelCustom?

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.CIWSb = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/fcs_2_31.mqo"))
         this.texture = ResourceLocation("aegissystemmod", "textures/models/fcs_2.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileFCS2_31) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.renderB()
   }

   private fun renderB() {
      if (this.CIWSb == null) {
         Intrinsics.throwNpe()
      }

      this.CIWSb.renderAll()
   }
}
