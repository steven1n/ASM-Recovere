package com.gitlab.minecraft_defense_force.asm.machineI.cicClearBoard

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.block.cable.ItemBlockCable
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.MathHelper
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockClearBoard : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   @JvmStatic
   public BlockClearBoard INSTANCE;

   private fun canLaunch(`is`: ItemStack?): Boolean {
      return `is` == null
         || `is`.func_77973_b() !is ItemBlockCable
      }

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return CableConnectableInfo(SignalKind.Gray)
   }

   fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, itemstack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val var8: Int = (
            MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
         )
         + (CMath.RANDOM.nextInt(3) shl 2)
         if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(x, y, z, var8, 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
   }

   fun func_149727_a(world: World?, x: Int, y: Int, z: Int, player: EntityPlayer?, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (player == null) {
         Intrinsics.throwNpe()
      }

      this.canLaunch(player.func_70694_bm())
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileClearBoard() as TileEntity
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
      val var0: BlockClearBoard = BlockClearBoard()
      INSTANCE = var0
      var0.func_149663_c("ClearBoard")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("aegissystemmod:cic_clearboard")
   }
}
