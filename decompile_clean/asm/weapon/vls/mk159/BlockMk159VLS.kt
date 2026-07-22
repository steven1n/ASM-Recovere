package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159

import com.gitlab.minecraft_defense_force.asm.weapon.vls.BlockVLS
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public object BlockMk159VLS : BlockVLS {
   @JvmStatic
   public BlockMk159VLS INSTANCE;

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileMk159VLS() as TileEntity
   }

   @JvmStatic
   fun {
      val var0: BlockMk159VLS = BlockMk159VLS()
      INSTANCE = var0
      var0.func_149663_c("Mk.159VLS")
   }
}
