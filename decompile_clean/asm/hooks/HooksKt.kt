@file:JvmName(name = "HooksKt")

package com.gitlab.minecraft_defense_force.asm.hooks

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.server.management.PlayerManager

private fun PlayerManager._getLoadingPlayersAt(chunkX: Int, chunkZ: Int): List<EntityPlayerMP>? {
   throw IllegalStateException(
      "implement by core mod".toString()
   ) as java.lang.Throwable
}

public fun PlayerManager.getLoadingPlayersAt(chunkX: Int, chunkZ: Int): List<EntityPlayerMP> {
   val var3: java.util.List = HooksKt._getLoadingPlayersAt(`$this$getLoadingPlayersAt`, chunkX, chunkZ)
   var var10000: java.util.List = var3
   if (var3 == null) {
      var10000 = CollectionsKt.emptyList()
   }

   return var10000
}
