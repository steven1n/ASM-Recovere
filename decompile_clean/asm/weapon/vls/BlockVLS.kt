package com.gitlab.minecraft_defense_force.asm.weapon.vls

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.cable.ItemBlockCable
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.item.EntityItem
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.util.MathHelper
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public abstract class BlockVLS : BlockContainer, ICableConnectableBlock {
   private final val random: Random = Random()
   @JvmStatic
   private CableConnectableInfo info = CableConnectableInfo(SignalKind.White);
   @JvmStatic
   public BlockVLS.Companion Companion = BlockVLS.Companion(null);

   private fun canLaunch(`is`: ItemStack?): Boolean {
      return `is` == null
         || `is`.func_77973_b() !is ItemBlockCable
      }

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return Companion.getInfo(world, x, y, z)
   }

   open fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(x, y, z, l, 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
   }

   open fun func_149749_a(world: World, x: Int, y: Int, z: Int, block: Block?, p_149749_6_: Int) {
      val f: Float = 0.0F
      val f1: Float = 0.0F
      val f2: Float = 0.0F
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileVLS) {
         var10000 = null
      }

      val vls: TileVLS = var10000 as TileVLS
      if (var10000 as TileVLS != null) {
         val var15: Array<Array<ItemStack>> = vls.getItemStack()
         val var16: Int = var15.length

         repeat(var16) { var14 ->
            val var19: Array<ItemStack> = var15[var14]
            val var20: Int = var15[var14].length

            repeat(var20) { var18 ->
               val item: ItemStack = var19[var18]
               if (var19[var18] != null) {
                  val var21: EntityItem = EntityItem(
                     world,
                     x + (this.random.nextFloat() * 0.8F + 0.1F),
                     y + (this.random.nextFloat() * 0.8F + 0.1F),
                     z + (this.random.nextFloat() * 0.8F + 0.1F),
                     item
                  )
                  var21.field_70159_w = (float)this.random.nextGaussian() * 0.05F
                  var21.field_70181_x = (float)this.random.nextGaussian() * 0.05F
                     + 0.2F
                     var21.field_70179_y = (float)this.random.nextGaussian()
                     * 0.05F
                     world.func_72838_d(var21 as Entity)
               }
            }
         }

         world.func_147453_f(x, y, z, block)
      }

      super.func_149749_a(world, x, y, z, block, p_149749_6_)
      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }

   open fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileVLS) {
         var10000 = null
      }

      val vls: TileVLS = var10000 as TileVLS
      if (this.canLaunch(
         player.func_70694_bm()
      )) {
         if (vls != null) {
            if (vls.canChangePower()) {
               if (vls.getPower()) {
                  if (world.field_72995_K) {
                     player.func_145747_a(ChatComponentText("this vls is now ON! please turn off!") as IChatComponent)
                  }
               } else {
                  KotlinUtil.openGui(player, GuiId.VLSPage0, world, x, y, z)
               }
            } else if (vls.getPower()) {
               if (world.field_72995_K) {
                  player.func_145747_a(ChatComponentText(
                        StringBuilder().append("You are booting VLS now. ").append(vls.remainingTime() / 20).append(" seconds remaining.").toString()
                     ) as IChatComponent)
               }
            } else if (world.field_72995_K) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append("You are shutting VLS down now. ").append(vls.remainingTime() / 20).append(" seconds remaining.").toString()
                  ) as IChatComponent)
            }
         }

         true
      } else {
         false
      }
   }

   public open fun hasTileEntity(metadata: Int): Boolean {
      return true
   }

   open fun func_149686_d(): Boolean {
      false
   }

   open fun func_149662_c(): Boolean {
      false
   }

   open fun func_149645_b(): Int {
      -1
   }

   open fun BlockVLS() {
      super(Material.field_151576_e)
      this.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      this.func_149663_c("VLS")
      this.func_149658_d("aegissystemmod:vls")
   }

   public companion object : ICableConnectableBlock {
      public final val info: CableConnectableInfo

      public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
         return this.getInfo()
      }
   }
}
