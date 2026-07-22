package com.gitlab.minecraft_defense_force.asm

import cpw.mods.fml.common.registry.GameRegistry
import net.minecraft.init.Blocks
import net.minecraft.init.Items
import net.minecraft.item.ItemStack

public object ASMRecipe {
   @JvmStatic
   public ASMRecipe INSTANCE = ASMRecipe();

   public fun addRecipe() {
      GameRegistry.addRecipe(ItemStack(Blocks.field_150325_L, 5), arrayOf(
            "SRS",
            Character.valueOf('S'),
            Blocks.field_150348_b,
            Character.valueOf('R'),
            Items.field_151137_ax
         ))
      GameRegistry.addShapelessRecipe(ItemStack(Items.field_151045_i), arrayOf(ItemStack(Blocks.field_150325_L, 5, 0), Items.field_151008_G, Blocks.field_150321_G))
   }
}
