package com.gitlab.minecraft_defense_force.asm.acts

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import java.util.ArrayList
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.material.Material
import net.minecraft.client.Minecraft
import net.minecraft.command.IEntitySelector
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.init.Blocks
import net.minecraft.profiler.Profiler
import net.minecraft.server.MinecraftServer
import net.minecraft.server.management.ServerConfigurationManager
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.IntHashMap
import net.minecraft.util.MathHelper
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.Vec3
import net.minecraft.world.ChunkPosition
import net.minecraft.world.Explosion
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World
import net.minecraft.world.WorldProvider
import net.minecraft.world.WorldSettings
import net.minecraft.world.chunk.IChunkProvider
import net.minecraft.world.storage.ISaveHandler
import net.minecraftforge.common.util.ForgeDirection
import net.minecraftforge.event.ForgeEventFactory

public class ActsWorld(isMCRemote: Boolean,
      tileACTS: TileUYK43_ACTS,
      p_i45368_1_: ISaveHandler?,
      p_i45368_2_: String?,
      p_i45368_3_: WorldProvider?,
      p_i45368_4_: WorldSettings?,
      p_i45368_5_: Profiler?
   )
   : World {
   public final val FloorHeight: Double = 64.0
   private final val entityIdMap: IntHashMap
   private final val metadataMap: HashMap<Vec3I, Int>
   private final lateinit var actsChunkProvider: ActsChunkProvider

   public final var worldTotalTime: Long
      private set

   private final val collidingBoundingBoxes: ArrayList<AxisAlignedBB>

   public final var soundEnabled: Boolean
      internal set

   public final val tileACTS: TileUYK43_ACTS

   fun func_72869_a(
      p_72869_1_: java.lang.String?, p_72869_2_: Double, p_72869_4_: Double, p_72869_6_: Double, p_72869_8_: Double, p_72869_10_: Double, p_72869_12_: Double
   ) {
   }

   fun func_72942_c(p_72942_1_: Entity?): Boolean {
      true
   }

   fun func_72838_d(newEntity: Entity): Boolean {
      val chunk10X: Int = MathHelper.func_76128_c(newEntity.field_70165_t / 160.0)
      val chunk10Z: Int = MathHelper.func_76128_c(newEntity.field_70161_v / 160.0)
      this.actsChunkProvider.getChunkFrom10ChunkCoords_WithCreate(chunk10X, chunk10Z).addEntity(newEntity)
      this.field_72996_f.add(newEntity)
      this.entityIdMap.func_76038_a(newEntity.func_145782_y(), newEntity)
      true
   }

   fun func_82737_E(): Long {
      this.worldTotalTime
   }

   fun func_72835_b() {
      val var1: Long = this.worldTotalTime++
   }

   fun func_72870_g(entity: Entity) {
      entity.field_70142_S = entity.field_70165_t
      entity.field_70137_T = entity.field_70163_u
      entity.field_70136_U = entity.field_70161_v
      entity.field_70126_B = entity.field_70177_z
      entity.field_70127_C = entity.field_70125_A
      if (entity.field_70175_ag) {
         entity.field_70173_aa++
         if (entity.field_70154_o != null) {
            entity.func_70098_U()
         } else {
            entity.func_70071_h_()
         }
      }

      this.field_72984_F.func_76320_a("chunkCheck")
      if (Double.isNaN(entity.field_70165_t)
         || Double.isInfinite(entity.field_70165_t)) {
         entity.field_70165_t = entity.field_70142_S
      }

      if (Double.isNaN(entity.field_70163_u)
         || Double.isInfinite(entity.field_70163_u)) {
         entity.field_70163_u = entity.field_70137_T
      }

      if (Double.isNaN(entity.field_70161_v)
         || Double.isInfinite(entity.field_70161_v)) {
         entity.field_70161_v = entity.field_70136_U
      }

      if (Double.isNaN((double)entity.field_70125_A)
         || Double.isInfinite((double)entity.field_70125_A)) {
         entity.field_70125_A = entity.field_70127_C
      }

      if (Double.isNaN((double)entity.field_70177_z)
         || Double.isInfinite((double)entity.field_70177_z)) {
         entity.field_70177_z = entity.field_70126_B
      }

      val chunk10X: Int = MathHelper.func_76128_c(entity.field_70165_t / 160.0)
      val chunk10Z: Int = MathHelper.func_76128_c(entity.field_70161_v / 160.0)
      if (!entity.field_70175_ag || entity.field_70176_ah != chunk10X || entity.field_70164_aj != chunk10Z) {
         if (entity.field_70175_ag
            && this.func_72916_c(entity.field_70176_ah, entity.field_70164_aj)) {
            val var10000: ActsChunkProvider.Acts10ChunkData = this.actsChunkProvider.getChunkFrom10ChunkCoords(entity.field_70176_ah, entity.field_70164_aj)
            if (var10000 != null) {
               var10000.removeEntity(entity)
            }
         }

         this.actsChunkProvider.getChunkFrom10ChunkCoords_WithCreate(chunk10X, chunk10Z).addEntity(entity)
      }

      this.field_72984_F.func_76319_b()
      if (entity.field_70175_ag && entity.field_70153_n != null) {
         if (!entity.field_70153_n.field_70128_L && entity.field_70153_n.field_70154_o === entity) {
            val var10001: Entity = entity.field_70153_n
            this.func_72870_g(var10001)
         } else {
            entity.field_70153_n.field_70154_o = null as Entity
            entity.field_70153_n = null as Entity
         }
      }
   }

   fun func_72876_a(p_72876_1_: Entity?, p_72876_2_: Double, p_72876_4_: Double, p_72876_6_: Double, p_72876_8_: Float, p_72876_9_: Boolean): Explosion {
      this.func_72885_a(p_72876_1_, p_72876_2_, p_72876_4_, p_72876_6_, p_72876_8_, false, p_72876_9_)
   }

   fun func_72885_a(
      p_72885_1_: Entity?, p_72885_2_: Double, p_72885_4_: Double, p_72885_6_: Double, p_72885_8_: Float, p_72885_9_: Boolean, p_72885_10_: Boolean
   ): Explosion {
      val explosion: ActsExplosion = ActsExplosion(this, p_72885_1_, p_72885_2_, p_72885_4_, p_72885_6_, p_72885_8_)
      explosion.field_77286_a = p_72885_9_
      explosion.field_82755_b = p_72885_10_
      if (ForgeEventFactory.onExplosionStart(this, explosion)) {
         explosion as Explosion
      } else {
         explosion.func_77278_a()
         explosion.func_77279_a(true)
         explosion as Explosion
      }
   }

   fun func_73045_a(p_73045_1_: Int): Entity {
      val var10000: Any = this.entityIdMap.func_76041_a(p_73045_1_)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type net.minecraft.entity.Entity")
      } else {
         var10000 as Entity
      }
   }

   fun func_72921_c(x: Int, y: Int, z: Int, meta: Int, p_72921_5_: Int): Boolean {
      this.metadataMap.put(Vec3I(x, y, z), Integer.valueOf(meta))
      true
   }

   fun func_72805_g(x: Int, y: Int, z: Int): Int {
      val var10000: Int = this.metadataMap.get(Vec3I(x, y, z)) as Int
      if (var10000 != null) var10000.intValue() else 0
   }

   fun func_147465_d(x: Int, y: Int, z: Int, block: Block, metadata: Int, flag: Int): Boolean {
      val chunk10X: Int = x / 160
      val chunk10Z: Int = z / 160
      this.actsChunkProvider.getChunkFrom10ChunkCoords_WithCreate(chunk10X, chunk10Z).setBlock(ChunkPosition(x, y, z), block)
      this.metadataMap.put(Vec3I(x, y, z), Integer.valueOf(metadata))
      true
   }

   fun func_147439_a(x: Int, y: Int, z: Int): Block {
      val chunk10X: Int = x / 160
      val chunk10Z: Int = z / 160
      val var10000: ActsChunkProvider.Acts10ChunkData = this.actsChunkProvider.getChunkFrom10ChunkCoords(chunk10X, chunk10Z)
      if (var10000 != null) {
         val var6: Block = var10000.getBlock(ChunkPosition(x, y, z))
         if (var6 != null) {
            var6
         }
      }

      val var7: Block = Blocks.field_150350_a
      var7
   }

   fun func_147455_a(x: Int, y: Int, z: Int, tileEntity: TileEntity) {
      this.field_147482_g.add(tileEntity)
      val chunk10X: Int = x / 160
      val chunk10Z: Int = z / 160
      this.actsChunkProvider.getChunkFrom10ChunkCoords_WithCreate(chunk10X, chunk10Z).setTileEntity(ChunkPosition(x, y, z), tileEntity)
   }

   fun func_147438_o(x: Int, y: Int, z: Int): TileEntity? {
      val chunk10X: Int = x / 160
      val chunk10Z: Int = z / 160
      val var10000: ActsChunkProvider.Acts10ChunkData = this.actsChunkProvider.getChunkFrom10ChunkCoords(chunk10X, chunk10Z)
      if (var10000 != null)
         var10000.getTileEntity(ChunkPosition(x, y, z))
         else
         null
      }

   protected open fun func_152379_p(): Int {
      if (this.field_72995_K) {
         return Minecraft.func_71410_x().field_71474_y.field_151451_c
      } else {
         val var10000: MinecraftServer = MinecraftServer.func_71276_C()
         val var1: ServerConfigurationManager = var10000.func_71203_ab()
         return var1.func_72395_o()
      }
   }

   fun func_72945_a(p_72945_1_: Entity, p_72945_2_: AxisAlignedBB): MutableList<*>? {
      this.collidingBoundingBoxes.clear()
      this.collidingBoundingBoxes.add(AxisAlignedBB.func_72330_a(p_72945_2_.field_72340_a, this.FloorHeight - (double)2, p_72945_2_.field_72336_d, p_72945_2_.field_72339_c, this.FloorHeight, p_72945_2_.field_72334_f))
      val var10002: AxisAlignedBB = p_72945_2_.func_72314_b(0.25, 0.25, 0.25)
      val list: java.util.List = this.func_72839_b(p_72945_1_, var10002)
      var j2: Int = 0
      if (list == null) {
         Intrinsics.throwNpe()
      }

      for (var7 in list.size()..j2) {
         val var10000: Any = list.get(j2)
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type net.minecraft.entity.Entity")
         }

         var axisalignedbb1: AxisAlignedBB = var10000 as Entity.func_70046_E()
         if (axisalignedbb1 != null
            && axisalignedbb1.func_72326_a(p_72945_2_)) {
            this.collidingBoundingBoxes.add(axisalignedbb1)
         }

         axisalignedbb1 = p_72945_1_.func_70114_g(list.get(j2) as Entity)
         if (axisalignedbb1 != null
            && axisalignedbb1.func_72326_a(p_72945_2_)) {
            this.collidingBoundingBoxes.add(axisalignedbb1)
         }
      }

      this.collidingBoundingBoxes as java.util.List
   }

   public open fun func_147453_f(p_147453_1_: Int, p_147453_2_: Int, p_147453_3_: Int, p_147453_4_: Block?) {
      val `arr$`: Array<ForgeDirection> = ForgeDirection.VALID_DIRECTIONS
      val `len$`: Int = ForgeDirection.VALID_DIRECTIONS.length
      var `i$`: Int = 0

      for (var8 in `len$`..`i$`) {
         val dir: ForgeDirection = `arr$`[`i$`]
         var i1: Int = p_147453_1_ + `arr$`[`i$`].offsetX
         var y: Int = p_147453_2_ + `arr$`[`i$`].offsetY
         val j1: Int = p_147453_3_ + dir.offsetZ
         val block1: Block = this.func_147439_a(i1, y, p_147453_3_ + dir.offsetZ)
         block1.onNeighborChange(this as IBlockAccess, i1, y, j1, p_147453_1_, p_147453_2_, p_147453_3_)
         if (block1.isNormalCube(this as IBlockAccess, i1, y, j1)) {
            i1 = i1 + dir.offsetX
            y = y + dir.offsetY
            val var17: Int = j1 + dir.offsetZ
            val block2: Block = this.func_147439_a(i1, y, j1 + dir.offsetZ)
            if (block2.getWeakChanges(this as IBlockAccess, i1, y, var17)) {
               block2.onNeighborChange(this as IBlockAccess, i1, y, var17, p_147453_1_, p_147453_2_, p_147453_3_)
            }
         }
      }
   }

   fun func_72933_a(from: Vec3, to: Vec3): MovingObjectPosition? {
      if (from.field_72448_b > this.FloorHeight && to.field_72448_b <= this.FloorHeight) {
         val fromY: Double = from.field_72448_b - this.FloorHeight
         val toY: Double = to.field_72448_b - this.FloorHeight
         val f: Double = fromY / (to.field_72448_b - this.FloorHeight - fromY)
         val x: Double = (to.field_72450_a - from.field_72450_a) * (fromY / (to.field_72448_b - this.FloorHeight - fromY)) + from.field_72450_a
         val y: Double = (toY - fromY) * (fromY / (to.field_72448_b - this.FloorHeight - fromY)) + from.field_72448_b
         val z: Double = (to.field_72449_c - from.field_72449_c) * f + from.field_72449_c
         val side: Int = if (from.field_72448_b < to.field_72448_b) 0 else 1
         MovingObjectPosition(
            MathHelper.func_76128_c(x),
            MathHelper.func_76128_c(y),
            MathHelper.func_76128_c(z),
            side,
            Vec3.func_72443_a(x, y, z)
         )
      } else {
         null
      }
   }

   fun func_72873_a(p_72873_1_: Int, p_72873_2_: Int, p_72873_3_: Int, p_72873_4_: Int): Boolean {
      this.func_72904_c(p_72873_1_ - p_72873_4_, p_72873_2_ - p_72873_4_, p_72873_3_ - p_72873_4_, p_72873_1_ + p_72873_4_, p_72873_2_ + p_72873_4_, p_72873_3_ + p_72873_4_)
   }

   fun func_72904_c(p_72904_1_: Int, p_72904_2_: Int, p_72904_3_: Int, p_72904_4_: Int, p_72904_5_: Int, p_72904_6_: Int): Boolean {
      val var10000: Boolean
      if (p_72904_5_ >= 0 && p_72904_2_ < 256) {
         val var15: Int = p_72904_1_ / 160
         val var16: Int = p_72904_3_ / 160
         val var17: Int = p_72904_4_ / 160
         val var18: Int = p_72904_6_ / 160
         var k1: Int = var15
         val var12: Int = var17
         if (var15 <= var17) {
            while (true) {
               var l1: Int = var16
               val var14: Int = var18
               if (var16 <= var18) {
                  while (true) {
                     if (!this.actsChunkProvider.chunk10Exists(k1, l1)) {
                        false
                     }

                     if (l1 == var14) {
                        break
                     }

                     l1++
                  }
               }

               if (k1 == var12) {
                  break
               }

               k1++
            }
         }

         var10000 = true
      } else {
         var10000 = false
      }

      var10000
   }

   fun func_72839_b(p_72839_1_: Entity?, p_72839_2_: AxisAlignedBB): MutableList<*>? {
      this.func_94576_a(p_72839_1_, p_72839_2_, null as IEntitySelector)
   }

   fun func_94576_a(p_94576_1_: Entity?, p_94576_2_: AxisAlignedBB, p_94576_3_: IEntitySelector?): MutableList<*>? {
      val arraylist: ArrayList = ArrayList()
      val minX: Int = MathHelper.func_76128_c((p_94576_2_.field_72340_a - World.MAX_ENTITY_RADIUS) / 160.0)
      val maxX: Int = MathHelper.func_76128_c((p_94576_2_.field_72336_d + World.MAX_ENTITY_RADIUS) / 160.0)
      val minZ: Int = MathHelper.func_76128_c((p_94576_2_.field_72339_c - World.MAX_ENTITY_RADIUS) / 160.0)
      val maxZ: Int = MathHelper.func_76128_c((p_94576_2_.field_72334_f + World.MAX_ENTITY_RADIUS) / 160.0)
      var i1: Int = minX
      val var10: Int = maxX
      if (minX <= maxX) {
         while (true) {
            var j1: Int = minZ
            val var12: Int = maxZ
            if (minZ <= maxZ) {
               while (true) {
                  val var10000: ActsChunkProvider.Acts10ChunkData = this.actsChunkProvider.getChunkFrom10ChunkCoords(i1, j1)
                  if (var10000 != null) {
                     val var18: java.util.Iterator = var10000.getChunkLoadedEntityList().iterator()

                     while (var18.hasNext()) {
                        val entity: Entity = var18.next() as Entity
                        if (Intrinsics.areEqual(entity, p_94576_1_) xor true) {
                           arraylist.add(entity)
                        }
                     }
                  }

                  if (j1 == var12) {
                     break
                  }

                  j1++
               }
            }

            if (i1 == var10) {
               break
            }

            i1++
         }
      }

      arraylist as java.util.List
   }

   fun func_72970_h(): IChunkProvider {
      this.actsChunkProvider = ActsChunkProvider(this)
      this.actsChunkProvider as IChunkProvider
   }

   fun func_72956_a(p_72956_1_: Entity?, p_72956_2_: java.lang.String?, p_72956_3_: Float, p_72956_4_: Float) {
      if (this.soundEnabled) {
         super.func_72956_a(p_72956_1_, p_72956_2_, p_72956_3_, p_72956_4_)
      }
   }

   fun func_85173_a(p_85173_1_: EntityPlayer?, p_85173_2_: java.lang.String?, p_85173_3_: Float, p_85173_4_: Float) {
      if (this.soundEnabled) {
         super.func_85173_a(p_85173_1_, p_85173_2_, p_85173_3_, p_85173_4_)
      }
   }

   fun func_72908_a(p_72908_1_: Double, p_72908_3_: Double, p_72908_5_: Double, p_72908_7_: java.lang.String?, p_72908_8_: Float, p_72908_9_: Float) {
      if (this.soundEnabled) {
         super.func_72908_a(p_72908_1_, p_72908_3_, p_72908_5_, p_72908_7_, p_72908_8_, p_72908_9_)
      }
   }

   fun func_72980_b(
      p_72980_1_: Double, p_72980_3_: Double, p_72980_5_: Double, p_72980_7_: java.lang.String?, p_72980_8_: Float, p_72980_9_: Float, p_72980_10_: Boolean
   ) {
      if (this.soundEnabled) {
         super.func_72980_b(p_72980_1_, p_72980_3_, p_72980_5_, p_72980_7_, p_72980_8_, p_72980_9_, p_72980_10_)
      }
   }

   fun func_72918_a(p_72918_1_: AxisAlignedBB, p_72918_2_: Material, p_72918_3_: Entity): Boolean {
      false
   }

   fun func_72875_a(p_72875_1_: AxisAlignedBB, p_72875_2_: Material): Boolean {
      false
   }

   init {
      Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS")
      super(p_i45368_1_, p_i45368_2_, p_i45368_3_, p_i45368_4_, p_i45368_5_)
      this.tileACTS = tileACTS
      this.field_72995_K = isMCRemote
      this.field_73020_y = this.func_72970_h()
      this.FloorHeight = 64.0
      this.entityIdMap = IntHashMap()
      this.metadataMap = HashMap<>()
      this.collidingBoundingBoxes = ArrayList<>()
   }
}
