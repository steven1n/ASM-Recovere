package com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6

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
public class SPY1DV6Model : DirectionModelParallelLoad<TileSPY1DV6> {
   private final lateinit var res: ResourceLocation
   private final lateinit var SPY1D: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/spy_1d_v_6block.mqo"))
         this.SPY1D = var10001
         this.res = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileSPY1DV6) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.res)
      this.renderS()
   }

   private fun renderS() {
      this.SPY1D.renderAll()
   }
}
