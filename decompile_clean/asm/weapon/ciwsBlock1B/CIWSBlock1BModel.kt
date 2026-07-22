package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B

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
public class CIWSBlock1BModel : ModelBaseParallelLoad<TileCIWSBlock1B> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var CIWS: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/ciws_block1b.mqo"))
         this.CIWS = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderB() {
      this.CIWS.renderPart("obj0")
   }

   private fun renderY() {
      this.CIWS.renderPart("obj1")
   }

   private fun renderP() {
      this.CIWS.renderPart("obj2")
   }

   private fun renderG() {
      this.CIWS.renderPart("obj3")
   }

   protected open fun render(TCB: TileCIWSBlock1B) {
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.renderB()
      GL11.glRotated(-TCB.getAngYaw() + (double)90, 0.0, 1.0, 0.0)
      this.renderY()
      GL11.glTranslated(0.0, 1.5958, 0.0)
      GL11.glRotated(-TCB.getAngPitch(), 1.0, 0.0, 0.0)
      this.renderP()
      GL11.glRotated(TCB.getGunAng(), 0.0, 0.0, 1.0)
      this.renderG()
   }
}
