package com.gitlab.minecraft_defense_force.asm.machineO.strAntena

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
public class STRModel : DirectionModelParallelLoad<TileSTR> {
   private final lateinit var res: ResourceLocation
   private final lateinit var NORA1: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/str_antenna.mqo"))
         this.NORA1 = var10001
         this.res = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileSTR) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.res)
      this.NORA1.renderAll()
   }
}
