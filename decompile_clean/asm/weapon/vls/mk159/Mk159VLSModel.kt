package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159

import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import com.gitlab.minecraft_defense_force.asm.weapon.vls.VLSModelBase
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
public class Mk159VLSModel : VLSModelBase {
   private final val CELL_HATCH_TEX: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/cell_hatch.png")
   private final val VLS_TEX: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/mk159.png")
   private final val UPTAKE_HATCH_TEX: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/uptake_hatch.png")
   private final lateinit var main: IModelCustom

   @Synchronized
   protected override fun loadModels() {
      if (!this.flagLoadedModel) {
         super.loadModels()
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/mk159_vls.mqo"))
         this.main = var10001
      }
   }

   private fun renderMain() {
      this.main.renderAll()
   }

   private fun renderUptake() {
      this.getUptake().renderAll()
   }

   protected open fun render(TEV: TileVLS) {
      var var10000: FMLClientHandler = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.VLS_TEX)
      this.renderMain()
      GL11.glPushMatrix()
      var10000 = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.CELL_HATCH_TEX)
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 7.53, -2.3)
      this.renderCells(TEV, 0)
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 7.53, 0.1)
      this.renderCells(TEV, 16)
      GL11.glPopMatrix()
      GL11.glRotated(180.0, 0.0, 1.0, 0.0)
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 7.53, -2.3)
      this.renderCells2(TEV, 24)
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 7.53, 0.1)
      this.renderCells2(TEV, 8)
      GL11.glPopMatrix()
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      var10000 = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.VLS_TEX)
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 0.7, -1.8)
      this.renderCanistersIfNotNone(TEV, 0)
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 0.7, 0.6)
      this.renderCanistersIfNotNone(TEV, 16)
      GL11.glPopMatrix()
      GL11.glRotated(180.0, 0.0, 1.0, 0.0)
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 0.7, -1.8)
      this.renderCanistersIfNotNone2(TEV, 24)
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(0.0, 0.7, 0.6)
      this.renderCanistersIfNotNone2(TEV, 8)
      GL11.glPopMatrix()
      GL11.glPopMatrix()
      var10000 = FMLClientHandler.instance()
      var10000.getClient().field_71446_o.func_110577_a(this.UPTAKE_HATCH_TEX)
      GL11.glPushMatrix()
      GL11.glTranslated(1.85, 7.52, -1.346)
      GL11.glRotatef(TEV.getAngle(33), 1.0F, 0.0F, 0.0F)
      this.renderUptake()
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(1.85, 7.52, 1.053)
      GL11.glRotatef(TEV.getAngle(35), 1.0F, 0.0F, 0.0F)
      this.renderUptake()
      GL11.glPopMatrix()
      GL11.glRotated(180.0, 0.0, 1.0, 0.0)
      GL11.glPushMatrix()
      GL11.glTranslated(1.85, 7.52, 1.053)
      GL11.glRotatef(TEV.getAngle(32), 1.0F, 0.0F, 0.0F)
      this.renderUptake()
      GL11.glPopMatrix()
      GL11.glPushMatrix()
      GL11.glTranslated(1.85, 7.52, -1.346)
      GL11.glRotatef(TEV.getAngle(34), 1.0F, 0.0F, 0.0F)
      this.renderUptake()
      GL11.glPopMatrix()
   }
}
