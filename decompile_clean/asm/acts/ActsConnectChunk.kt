package com.gitlab.minecraft_defense_force.asm.acts

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.chunk.Chunk

public class ActsConnectChunk(world: ActsWorld, chunkProvider: ActsChunkProvider, chunkX: Int, chunkZ: Int) : Chunk {
   private final val chunkProvider: ActsChunkProvider

   fun func_76622_b(entity: Entity) {
      val var10000: ActsChunkProvider.Acts10ChunkData = this.chunkProvider.getChunkFrom10ChunkCoords(entity.field_70176_ah, entity.field_70164_aj)
      if (var10000 != null) {
         var10000.removeEntity(entity)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      Intrinsics.checkParameterIsNotNull(chunkProvider, "chunkProvider")
      super(world, chunkX, chunkZ)
      this.chunkProvider = chunkProvider
   }
}
