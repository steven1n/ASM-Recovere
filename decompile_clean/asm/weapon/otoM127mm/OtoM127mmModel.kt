package com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm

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
public class OtoM127mmModel : ModelBaseParallelLoad<TileOtoM127mm> {
   private final lateinit var texture: ResourceLocation
   private final lateinit var Oto127: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/oto_melara127mm_gun.mqo"))
         this.Oto127 = var10001
         this.texture = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
         this.flagLoadedModel = true
      }
   }

   private fun renderBase() {
      this.Oto127.renderOnly(arrayOf("obj2a", "obj2b", "obj2c"))
   }

   private fun renderYaw() {
      this.Oto127.renderPart("obj1")
   }

   private fun renderPitch() {
      this.Oto127.renderPart("obj3a")
   }

   private fun renderGun() {
      this.Oto127.renderPart("obj3b")
   }

   protected open fun render(tile: TileOtoM127mm) {
      GL11.glScaled(2.0, 2.0, 2.0)
      val var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.texture)
      this.renderBase()
      GL11.glRotated(-tile.getAngYaw() + (double)90, 0.0, 1.0, 0.0)
      this.renderYaw()
      GL11.glTranslated(0.0, 1.4104, -0.1163)
      GL11.glRotated(-tile.getAngPitch(), 1.0, 0.0, 0.0)
      this.renderPitch()
      GL11.glTranslated(0.0, 0.0, -tile.getGunLong())
      this.renderGun()
   }
}
