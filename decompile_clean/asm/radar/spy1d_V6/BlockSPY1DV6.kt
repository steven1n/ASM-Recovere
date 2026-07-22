package com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.block.hitBox.BigBlockContainer
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.material.Material
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.util.MathHelper
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockSPY1DV6 : BigBlockContainer, ICableConnectableBlock {
   public final val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   private final val boxes: List<AxisAlignedBB> =
      CollectionsKt.listOf(
         KotlinUtil.AxisAlignedBB(-2.0, -2.0, -2.0, 1.0, 3.0, 1.0),
         KotlinUtil.AxisAlignedBB(-2.0, -2.0, 1.0, 0.0, 3.0, 2.0),
         KotlinUtil.AxisAlignedBB(-2.0, -2.0, 2.0, -1.0, 3.0, 3.0),
         KotlinUtil.AxisAlignedBB(2.0, -2.0, -2.0, 3.0, 3.0, -1.0),
         KotlinUtil.AxisAlignedBB(1.0, -2.0, -2.0, 2.0, 3.0, 0.0),
         KotlinUtil.AxisAlignedBB(-2.0, 2.5, 3.0, -1.5, 4.0, 4.0),
         KotlinUtil.AxisAlignedBB(-1.5, 2.5, 3.0, -1.0, 4.0, 3.5),
         KotlinUtil.AxisAlignedBB(-1.0, 2.5, 2.0, -0.5, 4.0, 3.0),
         KotlinUtil.AxisAlignedBB(-0.5, 2.5, 2.0, -0.0, 4.0, 2.5),
         KotlinUtil.AxisAlignedBB(-0.0, 2.5, 1.0, 0.5, 4.0, 2.0),
         KotlinUtil.AxisAlignedBB(0.5, 2.5, 1.0, 1.0, 4.0, 1.5),
         KotlinUtil.AxisAlignedBB(1.0, 2.5, 0.5, 1.5, 4.0, 1.0),
         KotlinUtil.AxisAlignedBB(1.0, 2.5, -0.0, 2.0, 4.0, 0.5),
         KotlinUtil.AxisAlignedBB(2.0, 2.5, -0.5, 2.5, 4.0, -0.0),
         KotlinUtil.AxisAlignedBB(2.0, 2.5, -1.0, 3.0, 4.0, -0.5),
         KotlinUtil.AxisAlignedBB(3.0, 2.5, -1.5, 3.5, 4.0, -1.0),
         KotlinUtil.AxisAlignedBB(3.0, 2.5, -2.0, 4.0, 4.0, -1.5),
         KotlinUtil.AxisAlignedBB(-2.0, 1.0, 3.0, -1.0, 2.5, 4.0),
         KotlinUtil.AxisAlignedBB(-1.0, 1.0, 2.0, 0.0, 2.5, 3.0),
         KotlinUtil.AxisAlignedBB(0.0, 1.0, 1.0, 1.0, 2.5, 2.0),
         KotlinUtil.AxisAlignedBB(1.0, 1.0, 0.0, 2.0, 2.5, 1.0),
         KotlinUtil.AxisAlignedBB(2.0, 1.0, -1.0, 3.0, 2.5, 0.0),
         KotlinUtil.AxisAlignedBB(3.0, 1.0, -2.0, 4.0, 2.5, -1.0),
         KotlinUtil.AxisAlignedBB(-1.0, 1.0, 3.0, -0.5, 2.5, 3.5),
         KotlinUtil.AxisAlignedBB(0.0, 1.0, 2.0, 0.5, 2.5, 2.5),
         KotlinUtil.AxisAlignedBB(1.0, 1.0, 1.0, 1.5, 2.5, 1.5),
         KotlinUtil.AxisAlignedBB(2.0, 1.0, 0.0, 2.5, 2.5, 0.5),
         KotlinUtil.AxisAlignedBB(3.0, 1.0, -1.0, 3.5, 2.5, -0.5),
         KotlinUtil.AxisAlignedBB(-2.0, -0.5, 3.0, -0.5, 1.0, 4.0),
         KotlinUtil.AxisAlignedBB(-1.0, -0.5, 2.0, 0.5, 1.0, 3.0),
         KotlinUtil.AxisAlignedBB(0.0, -0.5, 1.0, 1.5, 1.0, 2.0),
         KotlinUtil.AxisAlignedBB(1.0, -0.5, 0.0, 2.0, 1.0, 1.5),
         KotlinUtil.AxisAlignedBB(2.0, -0.5, -1.0, 3.0, 1.0, 0.5),
         KotlinUtil.AxisAlignedBB(3.0, -0.5, -2.0, 4.0, 1.0, -0.5),
         KotlinUtil.AxisAlignedBB(-0.5, -0.5, 3.0, 0.0, 1.0, 3.5),
         KotlinUtil.AxisAlignedBB(0.5, -0.5, 2.0, 1.0, 1.0, 2.5),
         KotlinUtil.AxisAlignedBB(2.0, -0.5, 0.5, 2.5, 1.0, 1.0),
         KotlinUtil.AxisAlignedBB(3.0, -0.5, -0.5, 3.5, 1.0, 0.0),
         KotlinUtil.AxisAlignedBB(-2.0, -2.0, 3.0, 0.0, -0.5, 4.0),
         KotlinUtil.AxisAlignedBB(-1.0, -2.0, 2.0, 1.0, -0.5, 3.0),
         KotlinUtil.AxisAlignedBB(0.0, -2.0, 1.0, 2.0, -0.5, 2.0),
         KotlinUtil.AxisAlignedBB(2.0, -2.0, -1.0, 3.0, -0.5, 1.0),
         KotlinUtil.AxisAlignedBB(3.0, -2.0, -2.0, 4.0, -0.5, 0.0),
         KotlinUtil.AxisAlignedBB(1.0, -2.0, 0.0, 2.0, -0.5, 1.0),
         KotlinUtil.AxisAlignedBB(0.0, -1.0, 3.0, 0.5, -0.5, 3.5),
         KotlinUtil.AxisAlignedBB(1.0, -1.0, 2.0, 1.5, -0.5, 2.5),
         KotlinUtil.AxisAlignedBB(2.0, -1.0, 1.0, 2.5, -0.5, 1.5),
         KotlinUtil.AxisAlignedBB(3.0, -1.0, 0.0, 3.5, -0.5, 0.5)
      )
      @JvmStatic
   public BlockSPY1DV6 INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return info
   }

   public fun calculateMetaFromPlayer(player: EntityLivingBase): Int {
      return MathHelper.func_76128_c((double)((player.field_70177_z + (float)225) * 4.0F / 360.0F) + 2.5) and 3
   }

   public override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {
      return this.getBoxes(base.x, base.y, base.z, Tool.INSTANCE.getFacingFromMeta(this.calculateMetaFromPlayer(player)))
   }

   public override fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {
      return this.getBoxes(base.x, base.y, base.z, Tool.INSTANCE.getFacingFromMeta(meta))
   }

   public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {
val facing: EnumFacing = Tool.INSTANCE.getFacingFromMeta(this.calculateMetaFromPlayer(player))
var var10000: Vec3I
      when (BlockSPY1DV6$WhenMappings.$EnumSwitchMapping$0[facing.ordinal()]) {
         1 -> var10000 = Vec3I(-2, 2, -2)
         2 -> var10000 = Vec3I(2, 2, 2)
         3 -> var10000 = Vec3I(-2, 2, 2)
         4 -> var10000 = Vec3I(2, 2, -2)
         else -> throw IllegalStateException(
               "invalid facing".toString()
            ) as java.lang.Throwable
      }

      return TuplesKt.to(this.getBoxes(0, 0, 0, facing), var10000)
   }

   override fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {
      super.func_149689_a(world, x, y, z, player, stack)
      world.func_72921_c(x, y, z, this.calculateMetaFromPlayer(player), 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
   }

   public fun getBoxes(x: Int, y: Int, z: Int, facing: EnumFacing): Sequence<AxisAlignedBB> {
      return SequencesKt.map(CollectionsKt.asSequence(boxes), { it: AxisAlignedBB ->
            val var10000: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(it, facing).func_72329_c().func_72317_d((double)x, (double)y, (double)z)
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            return var10000
         } as Function1)
   }

   fun func_149743_a(world: World, x: Int, y: Int, z: Int, p_149743_5_: AxisAlignedBB?, p_149743_6_: MutableList<Any>, p_149743_7_: Entity?) {
      val var9: java.util.Iterator = this.getBoxes(0, 0, 0, Tool.INSTANCE.getFacingFromMeta(world.func_72805_g(x, y, z))).iterator()

      while (var9.hasNext()) {
         KotlinUtil.setBlockBounds(this, var9.next() as AxisAlignedBB)
         super.func_149743_a(world, x, y, z, p_149743_5_, p_149743_6_, p_149743_7_)
      }
   }

   fun func_149633_g(world: World, x: Int, y: Int, z: Int): AxisAlignedBB {
      val var10000: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(KotlinUtil.AxisAlignedBB(-2.0, -2.0, -2.0, 4.0, 4.0, 4.0), Tool.INSTANCE.getFacingFromMeta(world.func_72805_g(x, y, z))).func_72317_d((double)x, (double)y, (double)z)
      var10000
   }

   public open fun hasTileEntity(metadata: Int): Boolean {
      return true
   }

   fun func_149686_d(): Boolean {
      false
   }

   fun func_149662_c(): Boolean {
      false
   }

   fun func_149915_a(world: World, metadata: Int): TileEntity {
      TileSPY1DV6() as TileEntity
   }

   fun func_149645_b(): Int {
      -1
   }

   init {
      val var10001: Material = Material.field_151576_e
      Intrinsics.checkExpressionValueIsNotNull(Material.field_151576_e, "Material.rock")
      super(var10001)
   }

   @JvmStatic
   fun {
      val var0: BlockSPY1DV6 = BlockSPY1DV6()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("SPY-1D(V)6")
      var0.func_149658_d("aegissystemmod:spy")
   }
}
