package com.gitlab.minecraft_defense_force.asm.block.seat

import com.gitlab.minecraft_defense_force.asm.toolStruct.ISeat
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.DamageSource
import net.minecraft.world.World

public class EntitySeat : Entity {
   private final var bSeat: ISeat?
   private final var boundingBoxRet: AxisAlignedBB?
   private final var init: Int

   fun func_70088_a() {
   }

   fun func_70107_b(p_70107_1_: Double, p_70107_3_: Double, p_70107_5_: Double) {
      super.func_70107_b(p_70107_1_, p_70107_3_, p_70107_5_)
      this.boundingBoxRet = this.field_70121_D.func_72314_b(0.0, -0.25, 0.0).func_72317_d(0.0, -0.25, 0.0)
   }

   fun func_70046_E(): AxisAlignedBB {
      if (this.boundingBoxRet == null) {
         this.boundingBoxRet = this.field_70121_D.func_72314_b(0.0, -0.25, 0.0).func_72317_d(0.0, -0.3, 0.0)
      }

      if (this.boundingBoxRet == null) {
         Intrinsics.throwNpe()
      }

      this.boundingBoxRet
   }

   @SideOnly(Side.CLIENT)
   fun func_70056_a(p_70056_1_: Double, p_70056_3_: Double, p_70056_5_: Double, p_70056_7_: Float, p_70056_8_: Float, p_70056_9_: Int) {
      this.func_70107_b(p_70056_1_, p_70056_3_, p_70056_5_)
      this.func_70101_b(p_70056_7_, p_70056_8_)
   }

   fun func_70067_L(): Boolean {
      !this.field_70128_L
   }

   fun func_70071_h_() {
      if (!this.field_70170_p.field_72995_K && this.init++ > 20) {
         if (this.bSeat is TileEntity) {
            val var10000: TileEntity = this.bSeat as TileEntity
            if (this.bSeat as TileEntity == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.func_145837_r()) {
               this.func_70106_y()
            }
         } else {
            this.func_70106_y()
         }

         this.init = 0
      }
   }

   fun func_70043_V() {
      if (this.field_70153_n != null) {
         this.field_70153_n.func_70107_b(this.field_70165_t, this.field_70163_u + this.field_70153_n.func_70033_W(), this.field_70161_v)
      }
   }

   fun func_130002_c(p_130002_1_: EntityPlayer): Boolean {
      val var10000: Boolean
      if (this.field_70153_n is EntityPlayer && this.field_70153_n != p_130002_1_) {
         var10000 = true
      } else {
         if (!this.field_70170_p.field_72995_K) {
            p_130002_1_.func_70078_a(this)
         }

         var10000 = true
      }

      var10000
   }

   fun func_70097_a(p_70097_1_: DamageSource, p_70097_2_: Float): Boolean {
      false
   }

   fun func_70037_a(p_70037_1_: NBTTagCompound) {
   }

   fun func_70014_b(p_70014_1_: NBTTagCompound) {
      if (this.bSeat != null) {
         if (this.bSeat == null) {
            Intrinsics.throwNpe()
         }

         val TE: TileEntity = this.bSeat.getTileEntity()
         p_70014_1_.func_74768_a("blockX", TE.field_145851_c)
         p_70014_1_.func_74768_a("blockX", TE.field_145848_d)
         p_70014_1_.func_74768_a("blockX", TE.field_145849_e)
      }
   }

   public constructor(p_i1582_1_: World) : Intrinsics.checkParameterIsNotNull(p_i1582_1_, "p_i1582_1_") {
      super(p_i1582_1_)
      this.func_70105_a(0.5F, 0.75F)
      this.func_82142_c(true)
      this.field_70155_l = 0.0
      this.field_70145_X = true
   }

   public constructor(p_i1582_1_: World, iseat: ISeat) : Intrinsics.checkParameterIsNotNull(p_i1582_1_, "p_i1582_1_") {
      Intrinsics.checkParameterIsNotNull(iseat, "iseat")
      super(p_i1582_1_)
      this.func_70105_a(0.5F, 0.75F)
      this.func_82142_c(true)
      this.field_70155_l = 0.0
      this.field_70145_X = true
      this.bSeat = iseat
   }
}
