package com.gitlab.minecraft_defense_force.asm.block.hitBox

import net.minecraft.block.Block
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemBlock
import net.minecraft.item.ItemStack
import net.minecraft.world.World

public object ItemBlockHitBox : ItemBlock(BlockHitBox.INSTANCE as Block) {
   @JvmStatic
   public ItemBlockHitBox INSTANCE = ItemBlockHitBox();

   fun func_77648_a(
      p_77648_1_: ItemStack?,
      p_77648_2_: EntityPlayer?,
      p_77648_3_: World?,
      p_77648_4_: Int,
      p_77648_5_: Int,
      p_77648_6_: Int,
      p_77648_7_: Int,
      p_77648_8_: Float,
      p_77648_9_: Float,
      p_77648_10_: Float
   ): Boolean {
      false
   }

   public open fun func_150936_a(
      p_150936_1_: World?,
      p_150936_2_: Int,
      p_150936_3_: Int,
      p_150936_4_: Int,
      p_150936_5_: Int,
      p_150936_6_: EntityPlayer?,
      p_150936_7_: ItemStack?
   ): Boolean {
      return false
   }

   public open fun placeBlockAt(
      stack: ItemStack?,
      player: EntityPlayer?,
      world: World?,
      x: Int,
      y: Int,
      z: Int,
      side: Int,
      hitX: Float,
      hitY: Float,
      hitZ: Float,
      metadata: Int
   ): Boolean {
      return false
   }
}
