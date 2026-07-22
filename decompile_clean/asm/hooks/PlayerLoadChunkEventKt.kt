@file:JvmName(name = "PlayerLoadChunkEventKt")

package com.gitlab.minecraft_defense_force.asm.hooks

import cpw.mods.fml.common.eventhandler.Event
import cpw.mods.fml.common.eventhandler.EventBus
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.world.ChunkCoordIntPair
import net.minecraftforge.common.MinecraftForge

public fun playerInstanceAddPlayer(chunk: ChunkCoordIntPair, player: EntityPlayerMP) {
   MinecraftForge.EVENT_BUS.post(PlayerLoadChunkEvent(player, chunk) as Event)
}
