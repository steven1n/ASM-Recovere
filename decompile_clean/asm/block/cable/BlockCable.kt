package com.gitlab.minecraft_defense_force.asm.block.cable

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.hitBox.BlockHitBox
import com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.CableKind
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.DoubleCompanionObject
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.client.renderer.texture.IIconRegister
import net.minecraft.creativetab.CreativeTabs
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing
import net.minecraft.util.IIcon
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.Vec3
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockCable : BlockContainer(Material.field_151573_f), ICableConnectableBlock {
   public final val cableFacingaabb: AxisAlignedBB
   public const val CableWhiteNumber: Int = 0
   public const val CableGrayNumber: Int = 1
   public const val CableBlackNumber: Int = 2
   private final lateinit var textures: Array<IIcon>

   private final val dummyBlocks: Array<com.gitlab.minecraft_defense_force.asm.block.cable.BlockCable.IconDummyBlock>
      private final get() {
         return dummyBlocks$delegate.getValue() as Array<BlockCable.IconDummyBlock>
      }


   @JvmStatic
   public BlockCable INSTANCE;

   fun func_149689_a(world: World?, x: Int, y: Int, z: Int, entitylivingbase: EntityLivingBase?, itemstack: ItemStack?) {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }

   fun func_149749_a(world: World, p_149749_2_: Int, p_149749_3_: Int, p_149749_4_: Int, p_149749_5_: Block?, p_149749_6_: Int) {
      super.func_149749_a(world, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_)
      TickEventManager.INSTANCE.setUpdateAuto(world.field_72995_K)
   }

   @SideOnly(Side.CLIENT)
   fun func_149666_a(p_149666_1_: Item, p_149666_2_: CreativeTabs?, p_149666_3_: MutableList<*>) {
      TypeIntrinsics.asMutableList(p_149666_3_)
      p_149666_3_.add(ItemStack(p_149666_1_, 1, 0))
      p_149666_3_.add(ItemStack(p_149666_1_, 1, 1))
      p_149666_3_.add(ItemStack(p_149666_1_, 1, 2))
   }

   fun func_149731_a(world: World, x: Int, y: Int, z: Int, vecFrom: Vec3, vecTo: Vec3): MovingObjectPosition? {
      val meta: Int = world.func_72805_g(x, y, z)
      var dist: Double = DoubleCompanionObject.INSTANCE.getPOSITIVE_INFINITY()
      var ret: Any = null as MovingObjectPosition
      this.func_149676_a(0.4F, 0.4F, 0.4F, 0.6F, 0.6F, 0.6F)
      var var10000: MovingObjectPosition = super.func_149731_a(world, x, y, z, vecFrom, vecTo)
      if (var10000 != null) {
         ret = var10000
         dist = vecFrom.func_72436_e(var10000.field_72307_f)
      }

      val var25: Vec3I = Vec3I(x, y, z)
      val var28: Array<EnumFacing> = EnumFacing.values()
      val var29: Int = var28.length

      repeat(var29) { var27 ->
         val var26: EnumFacing = var28[var27]
         val curPos: Vec3I = var25.plus(KotlinUtil.getFront(var28[var27]))
         if (this.canConnectCable(
            world as IBlockAccess,
            curPos.x,
            curPos.y,
            curPos.z,
            this.getKind(meta)
         )) {
            val aabb: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(cableFacingaabb, var26)
            KotlinUtil.setBlockBounds(this as Block, aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f)
            var10000 = super.func_149731_a(world, x, y, z, vecFrom, vecTo)
            if (var10000 != null) {
               val d0: Double = vecFrom.func_72436_e(var10000.field_72307_f)
               if (d0 < dist) {
                  ret = var10000
                  dist = d0
               }
            }
         }
      }

      this.func_149676_a(0.4F, 0.4F, 0.4F, 0.6F, 0.6F, 0.6F)
      ret
   }

   fun func_149743_a(world: World, x: Int, y: Int, z: Int, inAabb: AxisAlignedBB?, boxes: MutableList<Any>?, entity: Entity?) {
      val pos: Vec3I = Vec3I(x, y, z)
      val meta: Int = world.func_72805_g(x, y, z)
      val var12: Array<EnumFacing> = EnumFacing.values()
      val var13: Int = var12.length

      repeat(var13) { var11 ->
         val facing: EnumFacing = var12[var11]
         val curPos: Vec3I = pos.plus(KotlinUtil.getFront(var12[var11]))
         if (this.canConnectCable(
            world as IBlockAccess,
            curPos.x,
            curPos.y,
            curPos.z,
            this.getKind(meta)
         )) {
            val aabb: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(cableFacingaabb, facing)
            val tileEntity: TileEntity = world.func_147438_o(x + facing.func_82601_c(), y + facing.func_96559_d(), z + facing.func_82599_e())
            if (tileEntity is ICableConnectableTile) {
               when (BlockCable$WhenMappings.$EnumSwitchMapping$0[facing.ordinal()]) {
                  1 -> aabb.field_72338_b = aabb.field_72338_b
                        - tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     2 -> aabb.field_72337_e = aabb.field_72337_e
                        + tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     3 -> aabb.field_72339_c = aabb.field_72339_c
                        - tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     4 -> aabb.field_72334_f = aabb.field_72334_f
                        + tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     5 -> aabb.field_72340_a = aabb.field_72340_a
                        - tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     6 -> aabb.field_72336_d = aabb.field_72336_d
                        + tileEntity as ICableConnectableTile.getCableExtendedLong(facing)
                     else -> {}
               }
            }

            KotlinUtil.setBlockBounds(this as Block, aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f)
            super.func_149743_a(world, x, y, z, inAabb, boxes, entity)
         }
      }

      this.func_149676_a(0.4F, 0.4F, 0.4F, 0.6F, 0.6F, 0.6F)
      super.func_149743_a(world, x, y, z, inAabb, boxes, entity)
   }

   fun func_149633_g(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      var minX: Float = x + 0.4F
      var minY: Float = y + 0.4F
      var minZ: Float = z + 0.4F
      var maxX: Float = x + 0.6F
      var maxY: Float = y + 0.6F
      var maxZ: Float = z + 0.6F
      if (world == null) {
         Intrinsics.throwNpe()
      }

      val meta: Int = world.func_72805_g(x, y, z)
      if (this.canConnectCable(
         world as IBlockAccess,
         x + 1,
         y,
         z,
         this.getKind(meta)
      )) {
         maxX = x + 1.0F
      }

      if (this.canConnectCable(
         world as IBlockAccess,
         x - 1,
         y,
         z,
         this.getKind(meta)
      )) {
         minX = x
      }

      if (this.canConnectCable(
         world as IBlockAccess,
         x,
         y + 1,
         z,
         this.getKind(meta)
      )) {
         maxY = y + 1.0F
      }

      if (this.canConnectCable(
         world as IBlockAccess,
         x,
         y - 1,
         z,
         this.getKind(meta)
      )) {
         minY = y
      }

      if (this.canConnectCable(
         world as IBlockAccess,
         x,
         y,
         z + 1,
         this.getKind(meta)
      )) {
         maxZ = z + 1.0F
      }

      if (this.canConnectCable(
         world as IBlockAccess,
         x,
         y,
         z - 1,
         this.getKind(meta)
      )) {
         minZ = z
      }

      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ)
      var10000
   }

   fun func_149645_b(): Int {
      ModAegisSystem.Companion.getCableRenderId()
   }

   @SideOnly(Side.CLIENT)
   fun func_149646_a(p_149646_1_: IBlockAccess, p_149646_2_: Int, p_149646_3_: Int, p_149646_4_: Int, p_149646_5_: Int): Boolean {
      true
   }

   fun func_149686_d(): Boolean {
      false
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileCable() as TileEntity
   }

   fun func_149662_c(): Boolean {
      false
   }

   @SideOnly(Side.CLIENT)
   fun func_149651_a(par1IconRegister: IIconRegister) {
      val var10000: Array<IIcon> = arrayOfNulls(3)
      var var10003: IIcon = par1IconRegister.func_94245_a("aegissystemmod:cable_0")
      var10000[0] = var10003
      var10003 = par1IconRegister.func_94245_a("aegissystemmod:cable_1")
      var10000[1] = var10003
      var10003 = par1IconRegister.func_94245_a("aegissystemmod:cable_2")
      var10000[2] = var10003
      textures = var10000
   }

   @SideOnly(Side.CLIENT)
   fun func_149691_a(par1: Int, type: Int): IIcon {
      val var10000: IIcon
      if (type <= textures.length) {
         var10000 = textures[type]
      } else {
         var10000 = textures[0]
      }

      var10000
   }

   @SideOnly(Side.CLIENT)
   fun func_149673_e(block: IBlockAccess, x: Int, y: Int, z: Int, side: Int): IIcon {
      val type: Int = block.func_72805_g(x, y, z)
      val var10000: IIcon
      if (type <= textures.length) {
         var10000 = textures[type]
      } else {
         var10000 = textures[0]
      }

      var10000
   }

   public open fun getPickBlock(target: MovingObjectPosition, world: World, x: Int, y: Int, z: Int, player: EntityPlayer): ItemStack {
var var10000: ItemStack
      when (BlockCable$WhenMappings.$EnumSwitchMapping$1[this.getKind(world.func_72805_g(x, y, z)).ordinal()]) {
         1 -> var10000 = ItemStack(
               Item.func_150898_a(this as Block),
               1,
               0
            )
         2 -> var10000 = ItemStack(
               Item.func_150898_a(this as Block),
               1,
               1
            )
         3 -> var10000 = ItemStack(
               Item.func_150898_a(this as Block),
               1,
               2
            )
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return this.getKind(world.func_72805_g(x, y, z)).getInfo()
   }

   public fun getKind(metadata: Int): CableKind {
      return CableKind.values()[metadata]
   }

   private fun canConnectCable(world: IBlockAccess, x: Int, y: Int, z: Int, cableKind: CableKind): Boolean {
      return this.canConnectCable(cableKind, world, x, y, z)
   }

   private fun canConnectCableInternal(cableKind: CableKind, world: IBlockAccess, x: Int, y: Int, z: Int): Boolean {
      val block: Block = world.func_147439_a(x, y, z)
      if (block !is ICableConnectableBlock) {
         return false
      } else {
         val `$this$any$iv`: java.lang.Iterable = cableKind.getInfo().getConnectableSignals()
         var var10000: Boolean
         if (`$this$any$iv` is java.util.Collection
            && `$this$any$iv` as java.util.Collection.isEmpty()) {
            var10000 = false
         } else {
            val var9: java.util.Iterator = `$this$any$iv`.iterator()

            while (true) {
               if (!var9.hasNext()) {
                  var10000 = false
                  break
               }

               if (block as ICableConnectableBlock.getInfo(world, x, y, z).getConnectableSignals().contains(var9.next() as SignalKind)) {
                  var10000 = true
                  break
               }
            }
         }

         return var10000
      }
   }

   public fun canConnectCable(cableKind: CableKind, world: IBlockAccess, x: Int, y: Int, z: Int): Boolean {
      if (world.func_147439_a(x, y, z) is BlockHitBox
         )
       {
         val tileEntity: TileEntity = world.func_147438_o(x, y, z)
         return tileEntity is TileHitBox
            && tileEntity as TileHitBox.getCoreBlockPosNullable()
               != null
            && this.canConnectCableInternal(
               cableKind,
               world,
               tileEntity as TileHitBox.getCoreBlockPos()
                  .x,
               tileEntity as TileHitBox.getCoreBlockPos()
                  .y,
               tileEntity as TileHitBox.getCoreBlockPos()
                  .z
            )
         } else {
         return this.canConnectCableInternal(cableKind, world, x, y, z)
      }
   }

   public fun getDummyBlock(meta: Int): Block {
      return this.dummyBlocks[meta]
   }

   @JvmStatic
   fun {
      val var0: BlockCable = BlockCable()
      INSTANCE = var0
      var0.func_149663_c("Cable")
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149658_d("iron_block")
      var0.func_149676_a(0.35F, 0.35F, 0.35F, 0.65F, 0.65F, 0.65F)
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a(0.4, 0.4, 0.6, 0.6, 0.6, 1.0)
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      cableFacingaabb = var10000
      dummyBlocks$delegate = LazyKt.lazy(
         {
            val var1: Int = BlockCable.access$getTextures$p(INSTANCE).length
            val var2: Array<BlockCable.IconDummyBlock> = arrayOfNulls(var1)

            repeat(var1) { var3 ->
               var2[var3] = BlockCable.IconDummyBlock(INSTANCE as Block, var3)
            }

            var2
         }
      )
   }

   private class IconDummyBlock(baseBlock: Block, meta: Int) : Block {
      public final val baseBlock: Block
      public final val meta: Int

      fun func_149691_a(p_149691_1_: Int, p_149691_2_: Int): IIcon {
         val var10000: IIcon = this.baseBlock.func_149691_a(p_149691_1_, this.meta)
         var10000
      }

      init {
         Intrinsics.checkParameterIsNotNull(baseBlock, "baseBlock")
         super(Material.field_151579_a)
         this.baseBlock = baseBlock
         this.meta = meta
      }
   }
}
