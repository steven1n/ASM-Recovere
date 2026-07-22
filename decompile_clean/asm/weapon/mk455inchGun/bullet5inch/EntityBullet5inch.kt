package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.toolStruct.IChunkLoadHandler
import com.gitlab.minecraft_defense_force.asm.weapon.base.EntityWeaponBase
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.ArrayList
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

public class EntityBullet5inch : EntityWeaponBase, IChunkLoadHandler {
   private final val loadedChunks: ArrayList<ChunkCoordIntPair>
   private final var shooting5inch: TileMk455inchGunBase?
   private final var power: Double
   private final var age: Int
   private final var chunkTicket: Ticket?
   private final var loadChunkX: Int
   private final var loadChunkZ: Int
   private final val limit: Int

   override fun func_70088_a() {
      super.func_70088_a()
      if (!this.field_70170_p.field_72995_K) {
         this.chunkLoaderInit(ForgeChunkManager.requestTicket(ModAegisSystem.Companion.getInstance(), this.field_70170_p, Type.ENTITY))
      }
   }

   private fun explode() {
      if (!this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 4.0F, true)
         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 8.0F, true)
         this.field_70170_p.func_72876_a(this, this.field_70165_t, this.field_70163_u, this.field_70161_v, 8.0F, true)
      }
   }

   fun func_70106_y() {
      if (this.chunkTicket != null) {
         ForgeChunkManager.releaseTicket(this.chunkTicket)
      }

      super.func_70106_y()
   }

   override fun func_70014_b(p_70014_1_: NBTTagCompound) {
      super.func_70014_b(p_70014_1_)
      p_70014_1_.func_74780_a("power", this.power)
   }

   override fun func_70037_a(p_70037_1_: NBTTagCompound) {
      super.func_70037_a(p_70037_1_)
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

   public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {
      super(world)
      this.loadedChunks = ArrayList<>()
      this.power = 2.0
      this.field_70155_l = 10.0
      this.func_70105_a(0.127F, 0.127F)
      this.field_70145_X = true
      this.limit = 40
   }

   public constructor(world: World, tileMk45: TileMk455inchGunBase, pitch: Double, yaw: Double, spd: Double, Limit: Int) : Intrinsics.checkParameterIsNotNull(
         world, "world"
      ) {
      Intrinsics.checkParameterIsNotNull(tileMk45, "tileMk45")
      super(world)
      this.loadedChunks = ArrayList<>()
      this.power = 2.0
      val pitchRad: Double = Math.toRadians(pitch)
      val yawRad: Double = Math.toRadians(yaw)
      this.field_70155_l = 4.0
      this.shooting5inch = tileMk45
      this.func_70105_a(0.127F, 0.127F)
      this.func_70012_b(
         (double)tileMk45.field_145851_c + 0.5,
         (double)tileMk45.field_145848_d + tileMk45.getGunHeight(),
         (double)tileMk45.field_145849_e + 0.5,
         (float)yawRad,
         (float)pitchRad
      )
      this.field_70129_M = 0.0F
      val xz: Double = Math.cos(pitchRad)
      this.field_70159_w = xz * Math.cos(yawRad)
      this.field_70181_x = Math.sin(pitchRad)
      this.field_70179_y = xz * Math.sin(yawRad)
      val f: Double = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y)
      this.field_70159_w /= f
      this.field_70181_x /= f
      this.field_70179_y /= f
      this.field_70159_w *= spd
      this.field_70181_x *= spd
      this.field_70179_y *= spd
      val f3: Double = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y)
      this.field_70177_z = (float)(Math.atan2(this.field_70179_y, this.field_70159_w) * 180.0 / Math.PI)
      this.field_70126_B = this.field_70177_z
      this.field_70125_A = (float)(Math.atan2(this.field_70181_x, f3) * 180.0 / Math.PI)
      this.field_70127_C = this.field_70125_A
      this.limit = Limit
      this.field_70145_X = true
   }
}
