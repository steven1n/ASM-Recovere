package com.gitlab.minecraft_defense_force.asm.radar.ops28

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
public class OPS28Model : DirectionModelParallelLoad<TileOPS28> {
   private final var res: ResourceLocation?
   private final var OPS28: IModelCustom?

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.OPS28 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/ops_28d.mqo"))
         this.res = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      if (this.OPS28 == null) {
         Intrinsics.throwNpe()
      }

      this.OPS28.renderOnly(arrayOf("obj2"))
   }

   private fun renderU() {
      if (this.OPS28 == null) {
         Intrinsics.throwNpe()
      }

      this.OPS28.renderOnly(arrayOf("obj1"))
   }

   protected open fun render(TER: TileOPS28) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.res)
      this.renderB()
      GL11.glRotatef(TER.getAngle(), 0.0F, 1.0F, 0.0F)
      this.renderU()
   }
}
