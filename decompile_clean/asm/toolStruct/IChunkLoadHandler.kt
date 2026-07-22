package com.gitlab.minecraft_defense_force.asm.toolStruct

import net.minecraftforge.common.ForgeChunkManager.Ticket

public interface IChunkLoadHandler {
   public abstract fun chunkLoaderInit(ticket: Ticket?) {
   }
}
