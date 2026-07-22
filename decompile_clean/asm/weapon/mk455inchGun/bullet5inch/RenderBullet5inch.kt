package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch

import com.gitlab.minecraft_defense_force.asm.weapon.base.RenderWeaponBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.ResourceLocation
import net.minecraftforge.client.model.AdvancedModelLoader
import net.minecraftforge.client.model.IModelCustom

@SideOnly(Side.CLIENT)
public class RenderBullet5inch : RenderWeaponBase {
   protected open val texture: ResourceLocation = ResourceLocation("aegissystemmod", "textures/models/wgb.png")
   private final lateinit var bullet: IModelCustom

   public override fun loadModels() {
      if (!this.flagLoadedModel) {
         val var10001: IModelCustom = AdvancedModelLoader.loadModel(ResourceLocation("aegissystemmod", "models/oto127mm_ballet.mqo"))
         this.bullet = var10001
         this.flagLoadedModel = true
      }
   }

   public override fun renderB() {
      this.bullet.renderOnly(arrayOf("obj1"))
   }
}
