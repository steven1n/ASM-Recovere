package com.gitlab.minecraft_defense_force.asm.machineO.spg62

import com.gitlab.minecraft_defense_force.asm.modelLoader.ModelBaseParallelLoad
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
public class SPG62Model : ModelBaseParallelLoad<TileSPG62> {
   private final lateinit var res: ResourceLocation
   private final lateinit var SPG62: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/spg_62.mqo"))
         this.SPG62 = var10001
         this.res = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      this.SPG62.renderPart("obj2")
   }

   private fun renderM() {
      this.SPG62.renderPart("obj1")
   }

   private fun renderU() {
      this.SPG62.renderPart("obj0")
   }

   protected open fun render(TER: TileSPG62) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.res)
      GL11.glRotatef(TER.getBaseAng(), 0.0F, 1.0F, 0.0F)
      this.renderB()
      GL11.glRotatef(-TER.getBaseAng(), 0.0F, 1.0F, 0.0F)
      GL11.glRotated(-TER.getAngYaw() + (double)90, 0.0, 1.0, 0.0)
      this.renderM()
      GL11.glTranslated(0.0, 2.5862, 0.0751)
      GL11.glRotated(TER.getAngPitch(), 1.0, 0.0, 0.0)
      this.renderU()
   }
}
