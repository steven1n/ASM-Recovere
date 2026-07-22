package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.BlockUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.li.LancingItemDataUpdateToServerMessage
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.StatCollector
import net.minecraft.world.World

public class LauncherItem : Item {
   private fun launch(world: World, x: Int, y: Int, z: Int) {
      val tileEntity: TileEntity = world.func_147438_o(x, y, z)
      if (tileEntity is TileUYK43_CD) {
         PacketHandlerASM.sendPacketServer(LancingItemDataUpdateToServerMessage.Companion.fire(tileEntity as TileUYK43_CD))
      }
   }

   fun func_77648_a(itemstack: ItemStack, entityplayer: EntityPlayer?, world: World?, x: Int, y: Int, z: Int, side: Int, p: Float, q: Float, r: Float): Boolean {
      var nbt: NBTTagCompound = itemstack.func_77978_p()
      if (nbt == null) {
         nbt = NBTTagCompound()
         itemstack.func_77982_d(nbt)
      }

      if (world == null) {
         Intrinsics.throwNpe()
      }

      if (world.func_147439_a(x, y, z) is BlockUYK43
         )
       {
         nbt.func_74768_a("PosX", x)
         nbt.func_74768_a("PosY", y)
         nbt.func_74768_a("PosZ", z)
      } else if (world.field_72995_K) {
         this.launch(
            world,
            nbt.func_74762_e("PosX"),
            nbt.func_74762_e("PosY"),
            nbt.func_74762_e("PosZ")
         )
      }

      true
   }

   public open fun onBlockStartBreak(itemstack: ItemStack?, X: Int, Y: Int, Z: Int, player: EntityPlayer?): Boolean {
      return true
   }

   fun func_77659_a(itemstack: ItemStack, world: World?, entityplayer: EntityPlayer?): ItemStack {
      val nbt: NBTTagCompound = itemstack.func_77978_p()
      if (nbt != null) {
         val py: Int = nbt.func_74762_e("PosY")
         val px: Int = nbt.func_74762_e("PosX")
         val pz: Int = nbt.func_74762_e("PosZ")
         if (world == null) {
            Intrinsics.throwNpe()
         }

         this.launch(world, px, py, pz)
      }

      itemstack
   }

   fun func_77653_i(itemStack: ItemStack): java.lang.String {
      val nbt: NBTTagCompound = itemStack.func_77978_p()
      val var17: java.lang.CharSequence = StringBuilder().append("").append(StatCollector.func_74838_a(StringBuilder().append(this.func_77657_g(itemStack)).append(".name").toString())).append(if (nbt != null)
               (
                  if (ModAegisSystem.Companion.getProxy().getTheWorld().func_147438_o(nbt.func_74762_e("PosX"), nbt.func_74762_e("PosY"), nbt.func_74762_e("PosZ")) is TileUYK43_CD)
                     "  (Set UYK43 C&D!)"
                     else
                     "  (Set Pos isn't UYK43 C&D!)"
               )
               else
               "  (Not Set UYK43 C&D!)").toString()
      var `startIndex$iv$iv`: Int = 0
      var `endIndex$iv$iv`: Int = var17.length() - 1
      var `startFound$iv$iv`: Boolean = false

      while (`startIndex$iv$iv` <= `endIndex$iv$iv`) {
         val var19: Boolean = var17.charAt(if (!`startFound$iv$iv`) `startIndex$iv$iv` else `endIndex$iv$iv`)
            <= ' '
            if (!`startFound$iv$iv`) {
            if (!var19) {
               `startFound$iv$iv` = true
            } else {
               `startIndex$iv$iv`++
            }
         } else {
            if (!var19) {
               break
            }

            `endIndex$iv$iv`--
         }
      }

      var17.subSequence(`startIndex$iv$iv`, `endIndex$iv$iv` + 1).toString()
   }
}
