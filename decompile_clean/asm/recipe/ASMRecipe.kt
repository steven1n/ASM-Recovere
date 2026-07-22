package com.gitlab.minecraft_defense_force.asm.recipe

import com.gitlab.minecraft_defense_force.asm.block.cable.BlockCable
import cpw.mods.fml.common.registry.GameRegistry
import net.minecraft.block.Block
import net.minecraft.init.Items
import net.minecraft.item.ItemStack

public class ASMRecipe {
   @JvmStatic
   public ASMRecipe.Companion Companion = ASMRecipe.Companion(null);

   public companion object {
      public fun registerRecipe() {
         GameRegistry.addRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(
               "  #",
               " # ",
               "#  ",
               Character.valueOf('#'),
               Items.field_151042_j
            ))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 1), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 0), ItemStack(Items.field_151100_aR, 1, 8)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 2), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 0), ItemStack(Items.field_151100_aR, 1, 0)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 1), ItemStack(Items.field_151100_aR, 1, 15)))
         GameRegistry.addShapelessRecipe(ItemStack(BlockCable.INSTANCE as Block, 1, 0), arrayOf(ItemStack(BlockCable.INSTANCE as Block, 1, 2), ItemStack(Items.field_151100_aR, 1, 15)))
      }
   }
}
