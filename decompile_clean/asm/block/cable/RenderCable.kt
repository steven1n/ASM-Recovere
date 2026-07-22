package com.gitlab.minecraft_defense_force.asm.block.cable

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.client.renderer.RenderBlocks
import net.minecraft.client.renderer.Tessellator
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.world.IBlockAccess
import org.lwjgl.opengl.GL11

public class RenderCable : ISimpleBlockRenderingHandler {
   private final val normalArm: AxisAlignedBB = KotlinUtil.AxisAlignedBB(0.4, 0.4, 0.6, 0.6, 0.6, 1.0)

   private fun canConnectCable(world: IBlockAccess, x: Int, y: Int, z: Int, meta: Int): Boolean {
      return BlockCable.INSTANCE.canConnectCable(BlockCable.INSTANCE.getKind(meta), world, x, y, z)
   }

   private fun renderCable(block: Block, renderer: RenderBlocks, metadata: Int, sides1: Float, sides2: Float, sides3: Float, sides4: Float, flg: Boolean): Float {
      var sides2x: Float = sides2
      var sides4x: Float = sides4
      if (flg) {
         sides2x = sides4
         sides4x = sides2
      }

      renderer.func_147782_a((double)(0.5F - sides2x / 2.0F), (double)sides1, (double)(0.5F - sides4x / 2.0F), (double)(0.5F + sides2x / 2.0F), (double)(sides1 + sides3), (double)(0.5F + sides4x / 2.0F))
      val var14: Tessellator = Tessellator.field_78398_a
      GL11.glTranslatef(-0.5F, -0.5F, -0.5F)
      var14.func_78382_b()
      var14.func_78375_b(0.0F, -1.0F, 0.0F)
      renderer.func_147768_a(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 0, metadata))
      var14.func_78381_a()
      var14.func_78382_b()
      var14.func_78375_b(0.0F, 1.0F, 0.0F)
      renderer.func_147806_b(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 1, metadata))
      var14.func_78381_a()
      var14.func_78382_b()
      var14.func_78375_b(0.0F, 0.0F, -1.0F)
      renderer.func_147761_c(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 2, metadata))
      var14.func_78381_a()
      var14.func_78382_b()
      var14.func_78375_b(0.0F, 0.0F, 1.0F)
      renderer.func_147734_d(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 3, metadata))
      var14.func_78381_a()
      var14.func_78382_b()
      var14.func_78375_b(-1.0F, 0.0F, 0.0F)
      renderer.func_147798_e(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 4, metadata))
      var14.func_78381_a()
      var14.func_78382_b()
      var14.func_78375_b(1.0F, 0.0F, 0.0F)
      renderer.func_147764_f(block, 0.0, 0.0, 0.0, renderer.func_147787_a(block, 5, metadata))
      var14.func_78381_a()
      GL11.glTranslatef(0.5F, 0.5F, 0.5F)
      renderer.func_147782_a(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)
      return sides1 + sides3
   }

   public open fun renderInventoryBlock(block: Block, metadata: Int, modelId: Int, renderer: RenderBlocks) {
      if (modelId == this.getRenderId()) {
         this.renderCable(block, renderer, metadata, 0.4F, 1.0F, 0.25F, 0.25F, false)
      }
   }

   public open fun renderWorldBlock(world: IBlockAccess, x: Int, y: Int, z: Int, block: Block, modelId: Int, renderer: RenderBlocks): Boolean {
      val meta: Int = world.func_72805_g(x, y, z)
      if (modelId != this.getRenderId()) {
         return false
      } else {
         this.renderStandardBlockBounds(renderer, 0.4, 0.4, 0.4, 0.6, 0.6, 0.6, block, x, y, z)
         val var11: Array<EnumFacing> = EnumFacing.values()
         val var12: Int = var11.length

         repeat(var12) { var10 ->
            val facing: EnumFacing = var11[var10]
            if (this.canConnectCable(
               world,
               x + var11[var10].func_82601_c(),
               y + var11[var10].func_96559_d(),
               z + var11[var10].func_82599_e(),
               meta
            )) {
               val inBlock: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(this.normalArm, facing)
               when (RenderCable$WhenMappings.$EnumSwitchMapping$0[facing.ordinal()]) {
                  1, 2 -> {}
                  3, 4 -> {
                     renderer.field_147871_s = 1
                     renderer.field_147869_t = 1
                  }
                  5, 6 -> {
                     renderer.field_147875_q = 1
                     renderer.field_147873_r = 1
                     renderer.field_147865_v = 2
                     renderer.field_147867_u = 2
                  }
                  else -> {}
               }

               this.renderStandardBlockBounds(
                  renderer,
                  inBlock.field_72340_a,
                  inBlock.field_72338_b,
                  inBlock.field_72339_c,
                  inBlock.field_72336_d,
                  inBlock.field_72337_e,
                  inBlock.field_72334_f,
                  block,
                  x,
                  y,
                  z
               )
               val tileEntity: TileEntity = world.func_147438_o(x + facing.func_82601_c(), y + facing.func_96559_d(), z + facing.func_82599_e())
               if (tileEntity is ICableConnectableTile) {
                  val extendLong: Double = tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                  if (extendLong != 0.0) {
                     val sideBlock: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(KotlinUtil.AxisAlignedBB(0.4, 0.4, 0.0, 0.6, 0.6, extendLong), facing)
                     this.renderStandardBlockBounds(
                        renderer,
                        sideBlock.field_72340_a,
                        sideBlock.field_72338_b,
                        sideBlock.field_72339_c,
                        sideBlock.field_72336_d,
                        sideBlock.field_72337_e,
                        sideBlock.field_72334_f,
                        block as BlockCable.getDummyBlock(meta),
                        x + facing.func_82601_c(),
                        y + facing.func_96559_d(),
                        z + facing.func_82599_e()
                     )
                  }
               }

               this.resetUvRotate(renderer)
            }
         }

         return true
      }
   }

   private fun RenderBlocks.renderStandardBlockBounds(
      minX: Double,
      minY: Double,
      minZ: Double,
      maxX: Double,
      maxY: Double,
      maxZ: Double,
      block: Block,
      x: Int,
      y: Int,
      z: Int
   ) {
      `$this$renderStandardBlockBounds`.func_147782_a(minX, minY, minZ, maxX, maxY, maxZ)
      `$this$renderStandardBlockBounds`.func_147784_q(block, x, y, z)
   }

   private fun RenderBlocks.resetUvRotate() {
      `$this$resetUvRotate`.field_147871_s = 0
      `$this$resetUvRotate`.field_147869_t = 0
      `$this$resetUvRotate`.field_147875_q = 0
      `$this$resetUvRotate`.field_147873_r = 0
      `$this$resetUvRotate`.field_147865_v = 0
      `$this$resetUvRotate`.field_147867_u = 0
   }

   public open fun shouldRender3DInInventory(modelId: Int): Boolean {
      return true
   }

   public open fun getRenderId(): Int {
      return ModAegisSystem.Companion.getCableRenderId()
   }
}
