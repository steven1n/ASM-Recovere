package com.gitlab.minecraft_defense_force.asm.particle

import com.gitlab.minecraft_defense_force.asm.hooks.RegisterIconsEvent
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.IIcon

@SideOnly(Side.CLIENT)
public object FireParticleIIconManager {
   private final lateinit var textures: List<IIcon>
   @JvmStatic
   public FireParticleIIconManager INSTANCE = FireParticleIIconManager();

   @SubscribeEvent
   public fun onRegisterIconsEvent(event: RegisterIconsEvent) {
      if (event.getTextureType() == 0) {
         textures = CollectionsKt.listOf(arrayOf(
               event.registerIcon("aegissystemmod:fire0"),
               event.registerIcon("aegissystemmod:fire1"),
               event.registerIcon("aegissystemmod:fire2"),
               event.registerIcon("aegissystemmod:fire3")
            ))
      }
   }

   @SideOnly(Side.CLIENT)
   public fun getCustomIcon(type: Int): IIcon {
      return textures.get(type) as IIcon
   }
}
