package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.Block.SoundType
import net.minecraft.block.material.Material
import net.minecraft.command.ICommandSender
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.init.Blocks
import net.minecraft.item.ItemBlock
import net.minecraft.item.ItemStack
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.ChatComponentText
import net.minecraft.util.EnumFacing
import net.minecraft.util.IChatComponent
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class ItemBigBlock<T extends Block & IBigBlock>(block: Any) : ItemBlock {
   public final val block: Any
      public final get() {
         if (this.field_150939_a == null) {
            throw TypeCastException("null cannot be cast to non-null type T")
         } else {
            return (T)this.field_150939_a
         }
      }


   fun func_77648_a(stack: ItemStack, player: EntityPlayer, world: World, x: Int, y: Int, z: Int, inSide: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      val hitBlock: Array<EnumFacing> = EnumFacing.values()
      if (inSide >= 0 && inSide <= ArraysKt.getLastIndex(hitBlock)) {
         var side: EnumFacing = hitBlock[inSide]
         val var24: Block = world.func_147439_a(x, y, z)
         if (stack.field_77994_a == 0) {
            false
         } else if (!player.func_82247_a(x, y, z, side.ordinal(), stack)) {
            false
         } else {
            if (y == 255) {
               val var10000: Material = this.getBlock().func_149688_o()
               if (var10000.func_76220_a()) {
                  false
               }
            }

            var var26: Vec3I
            if (var24 === Blocks.field_150431_aC
               && (world.func_72805_g(x, y, z) and 7) < 1) {
               side = EnumFacing.UP
               var26 = Vec3I(x, y, z)
            } else if (var24 != Blocks.field_150395_bd
               && var24 != Blocks.field_150329_H
               && var24 != Blocks.field_150330_I
               && !var24.isReplaceable(world as IBlockAccess, x, y, z)) {
               when (ItemBigBlock$WhenMappings.$EnumSwitchMapping$0[side.ordinal()]) {
                  1 -> var26 = Vec3I(x, y - 1, z)
                  2 -> var26 = Vec3I(x, y + 1, z)
                  3 -> var26 = Vec3I(x, y, z - 1)
                  4 -> var26 = Vec3I(x, y, z + 1)
                  5 -> var26 = Vec3I(x - 1, y, z)
                  6 -> var26 = Vec3I(x + 1, y, z)
                  else -> throw NoWhenBranchMatchedException()
               }
            } else {
               var26 = Vec3I(x, y, z)
            }

            val setPos: Pair = this.getBlock() as IBigBlock.getHitBoxes(stack, player as EntityLivingBase)
            val inHitBoxes: Sequence = setPos.component1() as Sequence
            val var28: Vec3I = var26.plus(setPos.component2() as Vec3I)
            val hitBoxes: Sequence = SequencesKt.map(inHitBoxes, { it: AxisAlignedBB ->
                  UtilKt.plus(it, setPos)
               } as Function1)
            var setY: java.util.Iterator = BlockHitBox.INSTANCE.getHitBoxesPositions(null, hitBoxes).iterator()

            while (setY.hasNext()) {
               val setX: Vec3I = setY.next() as Vec3I
               if (!world.func_147472_a(this.getBlock(), setX.x, setX.y, setX.z, false, side.ordinal(), player as Entity, stack)) {
                  if (world.field_72995_K) {
                     var var35: EntityPlayer = player
                     if (player !is ICommandSender) {
                        var35 = null
                     }

                     val var36: ICommandSender = var35 as ICommandSender
                     if (var35 as ICommandSender != null) {
                        var36.func_145747_a(ChatComponentText("there is block not be air") as IChatComponent)
                     }
                  }

                  true
               }

               if (256 <= setX.y) {
                  if (world.field_72995_K) {
                     var var33: EntityPlayer = player
                     if (player !is ICommandSender) {
                        var33 = null
                     }

                     val var34: ICommandSender = var33 as ICommandSender
                     if (var33 as ICommandSender != null) {
                        var34.func_145747_a(ChatComponentText("too high") as IChatComponent)
                     }
                  }

                  true
               }
            }

            setY = hitBoxes.iterator()

            while (setY.hasNext()) {
               if (!world.func_72855_b(setY.next() as AxisAlignedBB)) {
                  if (world.field_72995_K) {
                     var var37: EntityPlayer = player
                     if (player !is ICommandSender) {
                        var37 = null
                     }

                     val var38: ICommandSender = var37 as ICommandSender
                     if (var37 as ICommandSender != null) {
                        var38.func_145747_a(ChatComponentText("there is entity") as IChatComponent)
                     }
                  }

                  true
               }
            }

            val var30: Int = var28.x
            val var32: Int = var28.y
            val setZ: Int = var28.z
            val j1: Int = this.getBlock().func_149660_a(world, var30, var32, setZ, side.ordinal(), hitX, hitY, hitZ, this.func_77647_b(stack.func_77960_j()))
            if (!world.func_147465_d(var30, var32, setZ, this.getBlock(), j1, 3)) {
               true
            } else {
               if (world.func_147439_a(var30, var32, setZ) === this.getBlock()) {
                  this.getBlock().func_149689_a(world, var30, var32, setZ, player as EntityLivingBase, stack)
                  this.getBlock().func_149714_e(world, var30, var32, setZ, j1)
               }

               val var10001: Double = var30 + 0.5F
               val var10002: Double = var32 + 0.5F
               val var10003: Double = setZ + 0.5F
               val var10004: java.lang.String = this.getBlock().field_149762_H.func_150496_b()
               val var10005: Float = (
                     this.getBlock().field_149762_H.func_150497_c()
                        + 1.0F
                  )
                  / 2.0F
                  val var10006: SoundType = this.getBlock()
                  .field_149762_H
               world.func_72908_a(var10001, var10002, var10003, var10004, var10005, var10006.func_150494_d() * 0.8F)
               stack.field_77994_a += -1
               true
            }
         }
      } else {
         throw IllegalArgumentException("side is invalid.") as java.lang.Throwable
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(block, "block")
      super(block)
   }
}
