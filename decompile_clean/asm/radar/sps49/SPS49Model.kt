package com.gitlab.minecraft_defense_force.asm.radar.sps49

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
public class SPS49Model : DirectionModelParallelLoad<TileSPS49> {
   private final var res: ResourceLocation?
   private final var SPS49: IModelCustom?

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         this.SPS49 = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/an_sps_49.mqo"))
         this.res = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      if (this.SPS49 == null) {
         Intrinsics.throwNpe()
      }

      this.SPS49.renderOnly(arrayOf("obj1"))
   }

   private fun renderU() {
      if (this.SPS49 == null) {
         Intrinsics.throwNpe()
      }

      this.SPS49.renderOnly(arrayOf("obj2"))
      if (this.SPS49 == null) {
         Intrinsics.throwNpe()
      }

      this.SPS49.renderOnly(arrayOf("obj3"))
   }

   protected open fun render(TER: TileSPS49) {
      GL11.glPushMatrix()
      GL11.glScaled(0.42, 0.42, 0.42)
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.res)
      this.renderB()
      GL11.glRotatef(TER.getAngle(), 0.0F, 1.0F, 0.0F)
      this.renderU()
      GL11.glPopMatrix()
   }
}
