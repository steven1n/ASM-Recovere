package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.util.AxisAlignedBB
import net.minecraft.world.World

public abstract class BigBlockContainer : BlockContainer, IBigBlock {
   public abstract override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {
   }

   open fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {
      BigBlockInternal.INSTANCE.onBlockPlacedBy1(this, world, x, y, z, player, stack)
      super.func_149689_a(world, x, y, z, player, stack)
   }

   open fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {
      BigBlockInternal.INSTANCE.breakBlock1(this, world, x, y, z, meta)
      super.func_149749_a(world, x, y, z, p_149749_5_, meta)
   }

   open fun BigBlockContainer(material: Material) {
      Intrinsics.checkParameterIsNotNull(material, "material")
      super(material)
   }
}
