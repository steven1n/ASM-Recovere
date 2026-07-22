package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP

public class ContainerLaunchingItem : ContainerRadar {
   private final var tileCD: TileUYK43_CD?

   override fun func_75134_a(player: EntityPlayer) {
      if (this.tileCD != null && player is EntityPlayerMP) {
         if (this.tileCD == null) {
            Intrinsics.throwNpe()
         }

         this.tileCD.unRequestLIData(player as EntityPlayerMP)
      }

      super.func_75134_a(player)
   }

   public constructor(ERA: ServerEntityRadarAccess, tileSC: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {
      Intrinsics.checkParameterIsNotNull(tileSC, "tileSC")
      super(ERA)
      this.tileCD = tileSC
   }

   public constructor(player: EntityPlayer, vararg objects: Any?) : Intrinsics.checkParameterIsNotNull(player, "player") {
      Intrinsics.checkParameterIsNotNull(objects, "objects")
      super(player, Arrays.copyOf(objects, objects.length))
   }
}
