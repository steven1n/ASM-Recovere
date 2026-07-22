package com.gitlab.minecraft_defense_force.asm.machineO.fcS2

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
public class FCS2Model : DirectionModelParallelLoad<TileFCS2> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var FCS2b: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/fcs_2.mqo"))
         this.FCS2b = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/fcs_2.png")
         this.flagLoadedModel = true
      }
   }

   protected open fun render(tile: TileFCS2) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      GL11.glPushMatrix()
      GL11.glRotated(tile.getAngYaw(), 0.0, -1.0, 0.0)
      this.renderB()
      GL11.glTranslated(0.0, 1.5679, 0.1863)
      GL11.glRotated(tile.getAngPitch(), 1.0, 0.0, 0.0)
      this.renderP()
      GL11.glPopMatrix()
   }

   private fun renderB() {
      this.FCS2b.renderOnly(arrayOf("$body", "$part0"))
   }

   private fun renderP() {
      this.FCS2b.renderOnly(arrayOf("$part0_0"))
   }
}
