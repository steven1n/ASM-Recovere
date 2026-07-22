package com.gitlab.minecraft_defense_force.asm.machineI.anuyh3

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
public class ANUYH3Model : DirectionModelParallelLoad<TileANUYH3> {
   private final var texture: ResourceLocation?
   private final var anuyh3: IModelCustom?

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.anuyh3 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/anuyh3.mqo"))
         this.texture = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   public open fun render(tile: TileANUYH3) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      if (this.anuyh3 == null) {
         Intrinsics.throwNpe()
      }

      this.anuyh3.renderAll()
   }
}
