package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler
import com.gitlab.minecraft_defense_force.asm.weapon.base.EntityWeaponBase
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.MathHelper
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.Vec3
import net.minecraft.world.ChunkCoordIntPair
import net.minecraft.world.World
import net.minecraftforge.common.ForgeChunkManager
import net.minecraftforge.common.ForgeChunkManager.Ticket
import net.minecraftforge.common.ForgeChunkManager.Type

public class EntityBulletCIWS : EntityWeaponBase, IChunkLoadHandler {
   public final val loadedChunks: MutableList<ChunkCoordIntPair>

   public final var shootingCIWS: TileCIWSBlock1B?
      internal set

   private final var power: Double
   private final var age: Int
   private final var chunkTicket: Ticket?
   private final var loadChunkX: Int
   private final var loadChunkZ: Int
   private final var limit: Int

   override fun func_70088_a() {
      super.func_70088_a()
      if (!this.field_70170_p.field_72995_K) {
         this.chunkLoaderInit(ForgeChunkManager.requestTicket(ModAegisSystem.Companion.getInstance(), this.field_70170_p, Type.ENTITY))
      }
   }

   private fun explode() {
      this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.25F, true)
   }

   fun func_70106_y() {
      if (this.chunkTicket != null) {
         ForgeChunkManager.releaseTicket(this.chunkTicket)
      }

      super.func_70106_y()
   }

   override fun func_70014_b(p_70014_1_: NBTTagCompound) {
      p_70014_1_.func_74780_a("power", this.power)
   }

   override fun func_70037_a(p_70037_1_: NBTTagCompound) {
      if (p_70037_1_.func_150297_b("power", 2)) {
         this.power = p_70037_1_.func_74769_h("power")
      }
   }

   fun func_70041_e_(): Boolean {
      false
   }

   @SideOnly(Side.CLIENT)
   fun func_70053_R(): Float {
      0.0F
   }

   fun func_70075_an(): Boolean {
      false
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

         ForgeChunkManager.forceChunk(this.chunkTicket, ChunkCoordIntPair(this.field_70176_ah, this.field_70164_aj))
      }
   }


   public constructor(world: World?, shootingCIWS: TileCIWSBlock1B, pitch: Double, yaw: Double, spd: Double, Limit: Int) : Intrinsics.checkParameterIsNotNull(
         shootingCIWS, "shootingCIWS"
      )}
