package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS

import com.gitlab.minecraft_defense_force.asm.weapon.base.RenderWeaponBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom
import org.lwjgl.opengl.GL11

@SideOnly(Side.CLIENT)
public class RenderBulletCIWS : RenderWeaponBase {
   protected open val texture: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/bullet.png")
   private final lateinit var bullet: IModelCustom

   public override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/ciws_20_102mmap.mqo"))
         this.bullet = var10001
         this.flagLoadedModel = true
      }
   }

   public override fun renderB() {
      GL11.glRotatef(-90.0F, 0.0F, 0.0F, 1.0F)
      this.bullet.renderOnly(arrayOf("obj1"))
   }
}
