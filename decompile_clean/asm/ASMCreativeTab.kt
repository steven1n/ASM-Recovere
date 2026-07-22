package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.radar.lsd.BlockLSD
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.creativetab.CreativeTabs
import net.minecraft.item.Item

public class ASMCreativeTab(label: String) : CreativeTabs {
   @SideOnly(Side.CLIENT)
   fun func_78016_d(): Item {
      val var10000: Item = Item.func_150898_a(BlockLSD.INSTANCE as Block)
      var10000
   }

   @SideOnly(Side.CLIENT)
   fun func_78024_c(): java.lang.String {
      "AegisSystemMod"
   }

   init {
      Intrinsics.checkParameterIsNotNull(label, "label")
      super(label)
   }
}
