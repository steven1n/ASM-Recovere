package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.util.AxisAlignedBB
import net.minecraft.world.World

public interface IBigBlock {
   public abstract fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {
   }

   public abstract fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {
   }

   public abstract fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {
   }
}
