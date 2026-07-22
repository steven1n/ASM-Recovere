package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.EntityBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.EntityBullet127mm
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import kotlin.jvm.internal.Intrinsics
import net.minecraftforge.event.entity.EntityEvent.CanUpdate

public object ForceEntityEventHandler {
   @JvmStatic
   public ForceEntityEventHandler INSTANCE = ForceEntityEventHandler();

   @SubscribeEvent
   public fun onCanUpdate(event: CanUpdate) {
      if (event.entity is EntityBullet127mm) {
         event.canUpdate = true
      }

      if (event.entity is EntityBulletCIWS) {
         event.canUpdate = true
      }
   }
}
