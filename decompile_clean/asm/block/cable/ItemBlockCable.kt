package com.gitlab.minecraft_defense_force.asm.block.cable

import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.item.ItemBlock
import net.minecraft.item.ItemStack

public class ItemBlockCable(block: Block) : ItemBlock {
   fun func_77647_b(par1: Int): Int {
      par1
   }

   fun func_77667_c(par1ItemStack: ItemStack): java.lang.String {
      StringBuilder().append(super.func_77658_a()).append(".").append(par1ItemStack.func_77960_j()).toString()
   }

   init {
      Intrinsics.checkParameterIsNotNull(block, "block")
      super(block)
      this.func_77627_a(true)
   }
}
