package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP

public open class ContainerRadar : ContainerASM {
   private final var era: ServerEntityRadarAccess?

   open fun func_75134_a(player: EntityPlayer) {
      if (this.era != null && player is EntityPlayerMP) {
         if (this.era == null) {
            Intrinsics.throwNpe()
         }

         this.era.radarDataUnRequest(player as EntityPlayerMP)
      }

      super.func_75134_a(player)
   }


   public constructor(ERA: ServerEntityRadarAccess) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {
      super()
      this.era = ERA
   }

   public constructor(player: EntityPlayer, vararg objects: Any?) : Intrinsics.checkParameterIsNotNull(player, "player") {
      Intrinsics.checkParameterIsNotNull(objects, "objects")
      super(player, Arrays.copyOf(objects, objects.length))
   }
}
