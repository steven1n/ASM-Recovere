package com.gitlab.minecraft_defense_force.asm.missile.client.renderer

import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityTcTM
import com.gitlab.minecraft_defense_force.asm.modelLoader.RenderEntityParallelLoad
import cpw.mods.fml.client.FMLClientHandler
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.entity.DataWatcher
import net.minecraft.entity.Entity
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom
import org.lwjgl.opengl.GL11

public class RenderTcTM : RenderEntityParallelLoad {
   private final val texture: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
   private final lateinit var modelMissile: IModelCustom
   private final lateinit var renderEngine: TextureManager

   public override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/bgm-109 tomahawk.mqo"))
         this.modelMissile = var10001
         val var1: FMLClientHandler = FMLClientHandler.instance()
         val var2: TextureManager = var1.getClient()
            .field_71446_o
         this.renderEngine = var2
         this.flagLoadedModel = true
      }
   }

   private fun renderBoost() {
      this.modelMissile.renderOnly(arrayOf("obj1", "obj4"))
   }

   private fun renderSUSTAIN() {
      this.modelMissile.renderOnly(arrayOf("obj1", "obj2", "obj3"))
   }

   fun func_76986_a(entity: Entity, x: Double, y: Double, z: Double, p_76986_8_: Float, p_76986_9_: Float) {
      if (this.flagLoadedModel) {
         this.renderEngine.func_110577_a(this.texture)
         GL11.glPushMatrix()
         GL11.glTranslatef((float)x, (float)y, (float)z)
         GL11.glRotated((double)90 - (double)entity.field_70177_z, 0.0, 1.0, 0.0)
         GL11.glRotated(-((double)entity.field_70125_A), 1.0, 0.0, 0.0)
         if (entity as EntityTcTM.func_70096_w().func_75679_c(23)
            <= 240) {
            this.renderBoost()
         } else {
            this.renderSUSTAIN()
         }

         GL11.glPopMatrix()
      }
   }

   fun func_110775_a(p_110775_1_: Entity): ResourceLocation {
      this.texture
   }
}
