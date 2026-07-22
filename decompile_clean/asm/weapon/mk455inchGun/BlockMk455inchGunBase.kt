package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.util.MathHelper
import net.minecraft.util.StatCollector
import net.minecraft.world.World

public abstract class BlockMk455inchGunBase : BlockContainer, ICableConnectableBlock {
   open fun func_149689_a(world: World?, i: Int, j: Int, k: Int, entitylivingbase: EntityLivingBase?, par6ItemStack: ItemStack?) {
      if (entitylivingbase == null) {
         Intrinsics.throwNpe()
      }

      val l: Int = MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
      if (world == null) {
         Intrinsics.throwNpe()
      }

      world.func_72921_c(i, j, k, l, 2)
      world.func_147464_a(i, j, k, this as Block, this.func_149738_a(world))
   }

   open fun func_149727_a(
      world: World?, x: Int, y: Int, z: Int, player: EntityPlayer, p_149727_6_: Int, p_149727_7_: Float, p_149727_8_: Float, p_149727_9_: Float
   ): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: TileMk455inchGunBase = world.func_147438_o(x, y, z)
      if (var10000 !is TileMk455inchGunBase) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         var ret: Boolean = false
         if (player.func_70694_bm() != null) {
            val var10001: ItemStack = player.func_70694_bm()
            ret = var10000.addBullet(var10001)
         }

         if (!world.field_72995_K) {
            player.func_146105_b(ChatComponentText(
                  StringBuilder().append(StatCollector.func_74838_a("Mk45 5inch Gun remaining bullet")).append(" : ").append(var10000.getBulletStack()).append(" (").append(var10000.getBulletStack1()).append(" + ").append(var10000.getBulletStack2()).append(')').toString()
               ) as IChatComponent)
         }

         ret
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

   open fun BlockMk455inchGunBase() {
      super(Material.field_151576_e)
      this.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      this.func_149658_d("aegissystemmod:mk45_5inch_gun")
   }
}
