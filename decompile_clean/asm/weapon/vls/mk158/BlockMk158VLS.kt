package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158

import com.gitlab.minecraft_defense_force.asm.weapon.vls.BlockVLS
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World

public object BlockMk158VLS : BlockVLS {
   @JvmStatic
   public BlockMk158VLS INSTANCE;

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileMk158VLS() as TileEntity
   }

   @JvmStatic
   fun {
      val var0: BlockMk158VLS = BlockMk158VLS()
      INSTANCE = var0
      var0.func_149663_c("Mk.158VLS")
      var0.func_149658_d("aegissystemmod:mk158")
   }
}
