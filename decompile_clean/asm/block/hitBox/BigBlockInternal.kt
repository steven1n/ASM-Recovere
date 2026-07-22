package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

private object BigBlockInternal {
   @JvmStatic
   public BigBlockInternal INSTANCE = BigBlockInternal();

   public fun <T> T.onBlockPlacedBy1(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) where T : Block, T : IBigBlock {
      val corePos: Vec3I = Vec3I(x, y, z)
      val hitBoxes: Sequence = `$this$onBlockPlacedBy1` as IBigBlock.getHitBoxes(stack, corePos, player)
      val coreBlockTickRate: Int = `$this$onBlockPlacedBy1`.func_149738_a(world)
      val var12: java.util.Iterator = BlockHitBox.INSTANCE.getHitBoxesPositions(corePos, hitBoxes).iterator()

      while (var12.hasNext()) {
         val hitBox: Vec3I = var12.next() as Vec3I
         world.func_147449_b(hitBox.x, hitBox.y, hitBox.z, BlockHitBox.INSTANCE as Block)
         val var10000: TileEntity = world.func_147438_o(hitBox.x, hitBox.y, hitBox.z)
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
         }

         var10000 as TileHitBox._setHitBoxSetting$ASM__1_7_10_(corePos, `$this$onBlockPlacedBy1`)
         world.func_147464_a(hitBox.x, hitBox.y, hitBox.z, `$this$onBlockPlacedBy1`, coreBlockTickRate)
      }
   }

   public fun <T> T.breakBlock1(world: World, x: Int, y: Int, z: Int, meta: Int) where T : Block, T : IBigBlock {
      val thisPos: Vec3I = Vec3I(x, y, z)
      val var10: java.util.Iterator = BlockHitBox.INSTANCE.getHitBoxesPositions(thisPos, `$this$breakBlock1` as IBigBlock.getHitBoxes(world, thisPos, meta)).iterator()

      while (var10.hasNext()) {
         val pos: Vec3I = var10.next() as Vec3I
         if (Intrinsics.areEqual(KotlinUtil.getBlock(world as IBlockAccess, pos), BlockHitBox.INSTANCE)) {
            var var10000: TileEntity = KotlinUtil.getTileEntity(world as IBlockAccess, pos)
            if (var10000 !is TileHitBox) {
               var10000 = null
            }

            if (Intrinsics.areEqual(if (var10000 as TileHitBox != null)
                  var10000 as TileHitBox.getCoreBlockPos()
                  else
                  null, thisPos)) {
               world.func_147468_f(pos.x, pos.y, pos.z)
            }
         }
      }
   }
}
