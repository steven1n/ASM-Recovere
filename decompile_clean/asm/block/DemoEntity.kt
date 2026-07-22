package com.gitlab.minecraft_defense_force.asm.block

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import java.util.HashMap
import java.util.LinkedList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.DamageSource
import net.minecraft.util.MathHelper
import net.minecraft.world.ChunkCoordIntPair
import net.minecraft.world.World
import net.minecraft.world.chunk.IChunkProvider
import net.minecraftforge.common.ForgeChunkManager
import net.minecraftforge.common.ForgeChunkManager.Ticket
import net.minecraftforge.common.ForgeChunkManager.Type

public class DemoEntity : Entity, IChunkLoadHandler {
   private final var chunkTicket: Ticket?
   private final var loadChunkX: Int
   private final var loadChunkZ: Int

   fun func_70088_a() {
   }

   fun func_70071_h_() {
      this.field_70159_w = -5.0
      this.field_70179_y = -2.0
      this.func_70091_d(this.field_70159_w, 0.0, this.field_70179_y)
      super.func_70071_h_()
      if (this.field_70165_t < 0 || this.field_70161_v < 0) {
         this.func_70107_b(10000.0, 1000.0, 10000.0)
      }

      val nX: Int = MathHelper.func_76128_c(this.field_70165_t)
      val nZ: Int = MathHelper.func_76128_c(this.field_70161_v)
      val newX: Int = nX shr 4
      val newZ: Int = nZ shr 4
      if (this.loadChunkX != newX || this.loadChunkZ != nZ shr 4) {
         if (!this.field_70170_p.func_72873_a(nX, 0, nZ, 0)) {
            val var10000: World = this.field_70170_p
            var10000.func_72863_F().func_73158_c(newX, newZ)
         }

         if (this.chunkTicket != null) {
            ForgeChunkManager.unforceChunk(this.chunkTicket, ChunkCoordIntPair(this.loadChunkX, this.loadChunkZ))
            ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(newX, newZ))
         }

         this.loadChunkX = newX
         this.loadChunkZ = newZ
      }
   }

   fun func_70106_y() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.chunkTicket != null) {
            ForgeChunkManager.releaseTicket(this.chunkTicket)
         }

         val var10000: DemoEntity.Companion = Companion
         val var10001: World = this.field_70170_p
         var10000.removeDemoEntity(var10001, this)
      }

      super.func_70106_y()
   }

   public fun setDead_WithOutRemoveList() {
      if (this.chunkTicket != null) {
         ForgeChunkManager.releaseTicket(this.chunkTicket)
      }

      super.func_70106_y()
   }

   fun func_70067_L(): Boolean {
      true
   }

   public override fun chunkLoaderInit(ticket: Ticket?) {
      if (!this.field_70170_p.field_72995_K && ticket != null) {
         if (this.chunkTicket == null) {
            this.chunkTicket = ticket
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.bindEntity(this)
            if (this.chunkTicket == null) {
               Intrinsics.throwNpe()
            }

            this.chunkTicket.getModData()
         }

         ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(this.loadChunkX, this.loadChunkZ))
         if (!this.field_70170_p.func_72873_a(this.loadChunkX, 0, this.loadChunkZ, 0)) {
            val var10000: World = this.field_70170_p
            var10000.func_72863_F().func_73158_c(this.loadChunkX, this.loadChunkZ)
         }
      }
   }

   fun func_70097_a(p_70097_1_: DamageSource, p_70097_2_: Float): Boolean {
      Tool.INSTANCE.sendChatMessage(StringBuilder().append("DemoEntity ReceiveDamage! From:").append(p_70097_1_.field_76373_n).append(" Strong:").append(p_70097_2_).toString())
      super.func_70097_a(p_70097_1_, p_70097_2_)
   }

   fun func_70037_a(p_70037_1_: NBTTagCompound) {
   }

   fun func_70014_b(p_70014_1_: NBTTagCompound) {
   }

   public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {
      super(world)
      Companion.addDemoEntity(world, this)
   }

   public constructor(world: World, x: Double, y: Double, z: Double) : Intrinsics.checkParameterIsNotNull(world, "world") {
      super(world)
      this.func_70107_b(x, y, z)
      this.func_70105_a(2.0F, 2.0F)
      this.loadChunkX = (int)x shr 4
      this.loadChunkZ = (int)z shr 4
      if (!this.field_70170_p.field_72995_K) {
         this.chunkLoaderInit(ForgeChunkManager.requestTicket(ModAegisSystem.Companion.instance, this.field_70170_p, Type.ENTITY))
      }

      Companion.addDemoEntity(world, this)
   }

   public companion object {
      private final val listDemoEntity: HashMap<Vec3I, LinkedList<DemoEntity>>

      public fun addDemoEntity(world: World, entity: DemoEntity) {
         val actsPos: Vec3I = KotlinUtil.getVec(world as ActsWorld.getTileACTS())
         val `$this$getOrPut$iv`: java.util.Map = DemoEntity.access$getListDemoEntity$cp()
         val `value$iv`: Any = `$this$getOrPut$iv`.get(actsPos)
         val var10000: Any
         if (`value$iv` == null) {
            val var8: Any = LinkedList()
            `$this$getOrPut$iv`.put(actsPos, var8)
            var10000 = var8
         } else {
            var10000 = `value$iv`
         }

         var10000 as LinkedList.add(entity)
      }

      public fun removeDemoEntity(world: World, entity: DemoEntity) {
         val actsPos: Vec3I = KotlinUtil.getVec(world as ActsWorld.getTileACTS())
         val list: LinkedList = DemoEntity.access$getListDemoEntity$cp().get(actsPos) as LinkedList
         if (list != null) {
            list.remove(entity)
            if (list.isEmpty()) {
               DemoEntity.access$getListDemoEntity$cp().remove(actsPos)
            }
         }
      }

      public fun removeAllDemoEntities(actsPos: Vec3I) {
         val list: LinkedList = DemoEntity.access$getListDemoEntity$cp().get(actsPos) as LinkedList
         if (list != null) {
            val var4: java.util.Iterator = list.iterator()

            while (var4.hasNext()) {
               var4.next() as DemoEntity.setDead_WithOutRemoveList()
            }

            DemoEntity.access$getListDemoEntity$cp().remove(actsPos)
         }
      }

      public fun getDemoEntityCount(actsPos: Vec3I): Int {
         val var10000: LinkedList = DemoEntity.access$getListDemoEntity$cp().get(actsPos) as LinkedList
         return if (var10000 != null) var10000.size() else 0
      }

      public fun resetList() {
         DemoEntity.access$getListDemoEntity$cp().clear()
      }
   }
}
