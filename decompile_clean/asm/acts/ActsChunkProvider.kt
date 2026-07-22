package com.gitlab.minecraft_defense_force.asm.acts

import com.gitlab.minecraft_defense_force.asm.Logger
import cpw.mods.fml.common.eventhandler.Event
import cpw.mods.fml.common.eventhandler.EventBus
import java.util.ArrayList
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.entity.Entity
import net.minecraft.entity.EnumCreatureType
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.IProgressUpdate
import net.minecraft.util.LongHashMap
import net.minecraft.util.MathHelper
import net.minecraft.world.ChunkCoordIntPair
import net.minecraft.world.ChunkPosition
import net.minecraft.world.World
import net.minecraft.world.chunk.Chunk
import net.minecraft.world.chunk.EmptyChunk
import net.minecraft.world.chunk.IChunkProvider
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.event.entity.EntityEvent.EnteringChunk

public class ActsChunkProvider(worldObj: ActsWorld) : IChunkProvider {
   public final var loadedChunkHashMap: LongHashMap
      internal set

   public final val blankChunk: Chunk
   public final val worldObj: ActsWorld

   public fun getChunkFrom10ChunkCoords(chunk10X: Int, chunk10Z: Int): com.gitlab.minecraft_defense_force.asm.acts.ActsChunkProvider.Acts10ChunkData? {
      return this.loadedChunkHashMap.func_76164_a(ChunkCoordIntPair.func_77272_a(chunk10X, chunk10Z)) as ActsChunkProvider.Acts10ChunkData
   }

   public fun getChunkFrom10ChunkCoords_WithCreate(chunk10X: Int, chunk10Z: Int): com.gitlab.minecraft_defense_force.asm.acts.ActsChunkProvider.Acts10ChunkData {
      var ret: ActsChunkProvider.Acts10ChunkData = this.getChunkFrom10ChunkCoords(chunk10X, chunk10Z)
      val var10000: ActsChunkProvider.Acts10ChunkData
      if (ret is ActsChunkProvider.Acts10ChunkData) {
         var10000 = ret
      } else {
         ret = ActsChunkProvider.Acts10ChunkData(chunk10X, chunk10Z)
         this.loadedChunkHashMap.func_76163_a(ChunkCoordIntPair.func_77272_a(chunk10X, chunk10Z), ret)
         var10000 = ret
      }

      return var10000
   }

   fun func_73149_a(p_73149_1_: Int, p_73149_2_: Int): Boolean {
      this.getChunkFrom10ChunkCoords(p_73149_1_ / 10, p_73149_2_ / 10)
         != null
      }

   public fun chunk10Exists(chunk10X: Int, chunk10Z: Int): Boolean {
      return this.getChunkFrom10ChunkCoords(chunk10X, chunk10Z)
         != null
      }

   fun func_73158_c(p_73158_1_: Int, p_73158_2_: Int): Chunk {
      val chunk10X: Int = p_73158_1_ / 10
      val chunk10Z: Int = p_73158_2_ / 10
      if (!this.func_73149_a(chunk10X, p_73158_2_ / 10)) {
         this.loadedChunkHashMap.func_76163_a(ChunkCoordIntPair.func_77272_a(chunk10X, chunk10Z), ActsChunkProvider.Acts10ChunkData(chunk10X, chunk10Z))
      }

      ActsConnectChunk(this.worldObj, this, p_73158_1_, p_73158_2_) as Chunk
   }

   fun func_73154_d(p_73154_1_: Int, p_73154_2_: Int): Chunk {
      if (this.func_73149_a(p_73154_1_ / 10, p_73154_2_ / 10))
         ActsConnectChunk(this.worldObj, this, p_73154_1_, p_73154_2_) as Chunk
         else
         this.blankChunk
      }

   fun func_73151_a(p_73151_1_: Boolean, p_73151_2_: IProgressUpdate?): Boolean {
      false
   }

   fun func_104112_b() {
   }

   fun func_73156_b(): Boolean {
      false
   }

   fun func_73157_c(): Boolean {
      false
   }

   fun func_73153_a(p_73153_1_: IChunkProvider?, p_73153_2_: Int, p_73153_3_: Int) {
   }

   fun func_73148_d(): java.lang.String {
      StringBuilder().append("ActsChunkProvider:::  loadedChunk:").append(this.loadedChunkHashMap.func_76162_a()).toString()
   }

   fun func_73155_a(p_73155_1_: EnumCreatureType?, p_73155_2_: Int, p_73155_3_: Int, p_73155_4_: Int): MutableList<Any>? {
      null
   }

   public open fun func_147416_a(p_147416_1_: World?, p_147416_2_: String?, p_147416_3_: Int, p_147416_4_: Int, p_147416_5_: Int): ChunkPosition? {
      return null
   }

   fun func_73152_e(): Int {
      this.loadedChunkHashMap.func_76162_a()
   }

   fun func_82695_e(p_82695_1_: Int, p_82695_2_: Int) {
   }

   init {
      Intrinsics.checkParameterIsNotNull(worldObj, "worldObj")
      super()
      this.worldObj = worldObj
      this.loadedChunkHashMap = LongHashMap()
      this.blankChunk = EmptyChunk(this.worldObj, 0, 0) as Chunk
   }

   public class Acts10ChunkData(chunk10X: Int, chunk10Z: Int) {
      public final val chunkLoadedEntityList: ArrayList<Entity>
      private final val chunkTileEntityMap: HashMap<ChunkPosition, TileEntity>
      public final val chunkBlockMap: HashMap<ChunkPosition, Block>
      public final val chunk10X: Int
      public final val chunk10Z: Int

      public fun addEntity(entity: Entity) {
         val i: Int = MathHelper.func_76128_c(entity.field_70165_t / 160.0)
         val j: Int = MathHelper.func_76128_c(entity.field_70161_v / 160.0)
         if (i != this.chunk10X || j != this.chunk10Z) {
            Logger.warn(StringBuilder().append("Wrong location! ").append(entity).append(" (at ").append(i).append(", ").append(j).append(" instead of ").append(this.chunk10X).append(", ").append(this.chunk10Z).append(")").toString())
            Thread.dumpStack()
         }

         MinecraftForge.EVENT_BUS.post(EnteringChunk(entity, this.chunk10X, this.chunk10Z, entity.field_70176_ah, entity.field_70164_aj) as Event)
         entity.field_70175_ag = true
         entity.field_70176_ah = this.chunk10X
         entity.field_70162_ai = 0
         entity.field_70164_aj = this.chunk10Z
         this.chunkLoadedEntityList.add(entity)
      }

      public fun removeEntity(entity: Entity) {
         this.chunkLoadedEntityList.remove(entity)
      }

      public fun setTileEntity(chunkposition: ChunkPosition, tileEntity: TileEntity) {
         this.chunkTileEntityMap.put(chunkposition, tileEntity)
      }

      public fun getTileEntity(chunkposition: ChunkPosition): TileEntity? {
         return this.chunkTileEntityMap.get(chunkposition) as TileEntity
      }

      public fun setBlock(chunkposition: ChunkPosition, block: Block) {
         this.chunkBlockMap.put(chunkposition, block)
      }

      public fun getBlock(chunkposition: ChunkPosition): Block? {
         return this.chunkBlockMap.get(chunkposition) as Block
      }

      init {
         this.chunk10X = chunk10X
         this.chunk10Z = chunk10Z
         this.chunkLoadedEntityList = ArrayList<>()
         this.chunkTileEntityMap = HashMap<>()
         this.chunkBlockMap = HashMap<>()
      }
   }
}
