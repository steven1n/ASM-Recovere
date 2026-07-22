package com.gitlab.minecraft_defense_force.asm.missile.entity

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.world.World

public class EntityMissileExplosionEntity(world: World) : EntityLivingBase {
   fun func_70062_b(p_70062_1_: Int, p_70062_2_: ItemStack?) {
   }

   fun func_71124_b(p_71124_1_: Int): ItemStack? {
      null
   }

   fun func_70035_c(): Array<ItemStack> {
      arrayOfNulls(0)
   }

   fun func_70694_bm(): ItemStack? {
      null
   }

   init {
      Intrinsics.checkParameterIsNotNull(world, "world")
      super(world)
   }
}
