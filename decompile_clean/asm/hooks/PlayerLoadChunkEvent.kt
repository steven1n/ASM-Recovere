package com.gitlab.minecraft_defense_force.asm.hooks

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.world.ChunkCoordIntPair
import net.minecraftforge.event.entity.player.PlayerEvent

public class PlayerLoadChunkEvent(playerMP: EntityPlayerMP, chunk: ChunkCoordIntPair) : PlayerEvent {
   public final val playerMP: EntityPlayerMP
   public final val chunk: ChunkCoordIntPair

   init {
      Intrinsics.checkParameterIsNotNull(playerMP, "playerMP")
      Intrinsics.checkParameterIsNotNull(chunk, "chunk")
      super(playerMP as EntityPlayer)
      this.playerMP = playerMP
      this.chunk = chunk
   }
}
