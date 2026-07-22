package com.gitlab.minecraft_defense_force.asm.machineI.uyq21

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.cable.ItemBlockCable
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.toolStruct.IDataReceiveWithADS
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.util.MathHelper
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockUYQ21 : BlockContainer(Material.field_151573_f), ICableConnectableBlock, IDataReceiveWithADS {
   public final val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   @JvmStatic
   public BlockUYQ21 INSTANCE;

   private fun canLaunch(`is`: ItemStack?): Boolean {
      return `is` == null
         || `is`.func_77973_b() !is ItemBlockCable
      }

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return info
   }

   fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, itemstack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(x, y, z, l, 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, p_149749_6_: Int) {
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileUYQ21) {
         var10000 = null
      }

      val tileF: TileUYQ21 = var10000 as TileUYQ21
      if (var10000 as TileUYQ21 != null
         && var10000 as TileUYQ21.getSeat()
            != null) {
         val var8: EntitySeat = tileF.getSeat()
         if (var8 == null) {
            Intrinsics.throwNpe()
         }

         var8.func_70106_y()
      }

      super.func_149749_a(world, x, y, z, p_149749_5_, p_149749_6_)
      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }

   fun func_149727_a(world: World?, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileUYQ21) {
         var10000 = null
      }

      val tileF: TileUYQ21 = var10000 as TileUYQ21
      if (this.canLaunch(
         player.func_70694_bm()
      )) {
         if (tileF != null) {
            if (tileF.getTileCD()
               != null) {
               if (tileF.getSeat()
                  == null) {
                  val var10003: World = tileF.func_145831_w()
                  tileF.setSeat(EntitySeat(var10003, tileF))
               }

               val seat: EntitySeat = tileF.getSeat()
               if (seat != null) {
                  if (seat.field_70153_n == null) {
                     if (!world.field_72995_K) {
                        player.func_70078_a(seat)
                     }
                  } else if (seat.field_70153_n === player) {
                     tileF.setModeWithConnecting()
                     KotlinUtil.openGui(player, GuiId.UYQ21EntryGui, world, x, y, z)
                  }
               }
            } else if (world.field_72995_K) {
               player.func_145747_a(ChatComponentText("Please Connect UYK43 C&D and ADS or WCS by Cable!!") as IChatComponent)
            }
         }

         true
      } else {
         false
      }
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileUYQ21() as TileEntity
   }

   fun func_149686_d(): Boolean {
      false
   }

   fun func_149662_c(): Boolean {
      false
   }

   fun func_149645_b(): Int {
      -1
   }

   @JvmStatic
   fun {
      val var0: BlockUYQ21 = BlockUYQ21()
      INSTANCE = var0
      var0.func_149663_c("fire")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("aegissystemmod:cic_fire_control")
   }
}
