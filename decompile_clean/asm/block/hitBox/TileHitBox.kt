package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.material.Material
import net.minecraft.entity.Entity
import net.minecraft.item.Item
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.Packet
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class TileHitBox : CustomTileEntity, ICableConnectableTile {
   private final var _centerBlock: Block?

   public final var coreBlockPosNullable: Vec3I?
      internal set

   private final var _centerTile: TileEntity?

   public open val info: CableConnectableInfo
      public open get() {
         var var10000: TileEntity = this.getCenterTile()
         if (var10000 !is ICableConnectableTile) {
            var10000 = null
         }

         val var1: ICableConnectableTile = var10000 as ICableConnectableTile
         if (var10000 as ICableConnectableTile != null) {
            val var2: CableConnectableInfo = var1.getInfo()
            if (var2 != null) {
               return var2
            }
         }

         return CableConnectableInfo(SetsKt.emptySet())
      }


   public override fun getCableExtendedLong(side: EnumFacing): Double {
      var var10000: TileEntity = this.getCenterTile()
      if (var10000 !is ICableConnectableTile) {
         var10000 = null
      }

      return if (var10000 as ICableConnectableTile != null)
         var10000 as ICableConnectableTile.getCableExtendedLong(side)
         else
         0.0
      }

   public final var coreBlockPos: Vec3I
      public final get() {
         if (this.coreBlockPosNullable != null) {
            return this.coreBlockPosNullable
         } else {
            throw IllegalStateException(
               StringBuilder().append("late init property coreBlockPos in ").append(KotlinUtil.getVec(this)).append(" is not initialized").toString()
            ) as java.lang.Throwable
         }
      }

      public final set(value) {
         this.coreBlockPosNullable = value
      }


   internal fun _setHitBoxSetting(coreBlockPos: Vec3I, block: Block) {
      this.setCoreBlockPos(coreBlockPos)
      this._centerBlock = block
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: TileEntity = this.getCenterTile()
      if (var10000 != null) {
         val var1: AxisAlignedBB = var10000.getRenderBoundingBox()
         if (var1 != null) {
            return var1
         }
      }

      val var2: AxisAlignedBB = this.getCenterBlock().func_149633_g(this.field_145850_b, this.getCoreBlockPos()
            .x, this.getCoreBlockPos()
            .y, this.getCoreBlockPos()
            .z)
      return var2
   }

   public final val centerTile: TileEntity?
      public final get() {
         if (this._centerTile != null) {
            if (this._centerTile == null) {
               Intrinsics.throwNpe()
            }

            if (!this._centerTile.func_145837_r()) {
               return this._centerTile
            }
         }

         val var10001: World = this.field_145850_b
         val var1: IBlockAccess = var10001 as IBlockAccess
         if (this.coreBlockPosNullable == null) {
            return null
         } else {
            this._centerTile = KotlinUtil.getTileEntity(var1, this.coreBlockPosNullable)
            if (this._centerTile is TileHitBox) {
               this._centerTile = null as TileEntity
            }

            return this._centerTile
         }
      }


   public final val centerBlock: Block
      public final get() {
         run label26@{
            if (this._centerBlock != null) {
               if (this._centerBlock == null) {
                  Intrinsics.throwNpe()
               }

               if (this._centerBlock.func_149688_o()
                  != Material.field_151579_a) {
                  return@label26
               }
            }

            val var10001: World = this.field_145850_b
            this._centerBlock = KotlinUtil.getBlock(var10001 as IBlockAccess, this.getCoreBlockPos())
         }

         if (this._centerBlock == null) {
            Intrinsics.throwNpe()
         }

         return this._centerBlock
      }


   private final val centerBlockNullable: Block?
      private final get() {
         if (this.coreBlockPosNullable == null) {
            return null
         } else {
            if (this._centerBlock != null) {
               if (this._centerBlock == null) {
                  Intrinsics.throwNpe()
               }

               if (this._centerBlock.func_149688_o()
                  != Material.field_151579_a) {
                  return this._centerBlock
               }
            }

            val var10001: World = this.field_145850_b
            this._centerBlock = KotlinUtil.getBlock(var10001 as IBlockAccess, this.getCoreBlockPos())
            return this._centerBlock
         }
      }


   public open fun shouldRenderInPass(pass: Int): Boolean {
      return pass == 0
   }

   fun func_145839_a(par1NBTTagCompound: NBTTagCompound) {
      super.func_145839_a(par1NBTTagCompound)
      this.setCoreBlockPos(Vec3I(
            par1NBTTagCompound.func_74762_e("cx"),
            par1NBTTagCompound.func_74762_e("cy"),
            par1NBTTagCompound.func_74762_e("cz")
         ))
   }

   fun func_145841_b(par1NBTTagCompound: NBTTagCompound) {
      super.func_145841_b(par1NBTTagCompound)
      par1NBTTagCompound.func_74768_a("cx", this.getCoreBlockPos()
            .x)
      par1NBTTagCompound.func_74768_a("cy", this.getCoreBlockPos()
            .y)
      par1NBTTagCompound.func_74768_a("cz", this.getCoreBlockPos()
            .z)
   }

   fun func_145844_m(): Packet {
      val nbtTagCompound: NBTTagCompound = NBTTagCompound()
      this.func_145841_b(nbtTagCompound)
      S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, nbtTagCompound) as Packet
   }

   public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {
      if (pkt == null) {
         Intrinsics.throwNpe()
      }

      val var10001: NBTTagCompound = pkt.func_148857_g()
      this.func_145839_a(var10001)
   }

   public fun addCollisionBoxesToList(
      inWorld: World,
      x: Int,
      y: Int,
      z: Int,
      searchBox: AxisAlignedBB,
      hitBoxes: MutableList<AxisAlignedBB>,
      hitEntity: Entity?
   ) {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         if (var10000 != null) {
            var10000.func_149743_a(this.field_145850_b, this.getCoreBlockPos()
                  .x, this.getCoreBlockPos()
                  .y, this.getCoreBlockPos()
                  .z, searchBox, hitBoxes, hitEntity)
         }
      }
   }

   public fun getCollisionBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB? {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         return if (var10000 != null)
            var10000.func_149668_a(this.field_145850_b, this.getCoreBlockPos()
                  .x, this.getCoreBlockPos()
                  .y, this.getCoreBlockPos()
                  .z)
            else
            null
         }
   }

   @SideOnly(Side.CLIENT)
   public fun getSelectedBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         if (var10000 != null) {
            val var10: AxisAlignedBB = var10000.func_149633_g(this.field_145850_b, this.getCoreBlockPos()
                  .x, this.getCoreBlockPos()
                  .y, this.getCoreBlockPos()
                  .z)
            if (var10 != null) {
               return var10
            }
         }

         val var11: AxisAlignedBB = AxisAlignedBB.func_72330_a(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)
         return var11
      }
   }

   public fun setBlockBoundsBasedOnState(world: IBlockAccess) {
      val var10000: Block = this.centerBlockNullable
      if (var10000 != null) {
         var10000.func_149719_a(world, this.getCoreBlockPos()
               .x, this.getCoreBlockPos()
               .y, this.getCoreBlockPos()
               .z)
      }
   }

   @SideOnly(Side.CLIENT)
   public fun getItem(inWorld: World): Item? {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         return if (var10000 != null)
            Item.func_150898_a(var10000)
            else
            null
         }
   }
}
