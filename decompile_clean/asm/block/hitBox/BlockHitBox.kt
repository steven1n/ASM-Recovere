package com.gitlab.minecraft_defense_force.asm.block.hitBox

import com.gitlab.minecraft_defense_force.asm.matrix.Mat3x3D
import com.gitlab.minecraft_defense_force.asm.toolStruct.IDataReceiveWithADS
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.CastKt
import com.gitlab.minecraft_defense_force.asm.vector.RangeKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import net.minecraft.block.Block
import net.minecraft.block.BlockContainer
import net.minecraft.block.material.Material
import net.minecraft.client.renderer.texture.IIconRegister
import net.minecraft.entity.Entity
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.Item
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.IIcon
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockHitBox : BlockContainer(Material.field_151576_e), IDataReceiveWithADS {
   @SideOnly(Side.CLIENT)
   private final var textureIcon: IIcon?

   private final var inventoryIcon: IIcon?
   @JvmStatic
   public BlockHitBox INSTANCE;

   fun func_149749_a(world: World, x: Int, y: Int, z: Int, block: Block?, metadata: Int) {
      val te: TileEntity = world.func_147438_o(x, y, z)
      if (te is TileHitBox) {
         world.func_147468_f(te as TileHitBox.getCoreBlockPos()
               .x, te as TileHitBox.getCoreBlockPos()
               .y, te as TileHitBox.getCoreBlockPos()
               .z)
      }
   }

   fun func_149727_a(world: World?, x: Int, y: Int, z: Int, player: EntityPlayer?, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: TileHitBox = world.func_147438_o(x, y, z)
      if (var10000 !is TileHitBox) {
         var10000 = null
      }

      var10000 = var10000
      if (var10000 != null) {
         val var17: TileEntity = KotlinUtil.getTileEntity(world as IBlockAccess, var10000.getCoreBlockPos())
         if (var17 != null) {
            val vec05005: Vec3D = Vec3D(0.5, 0.0, 0.5)
            val var15: Vec3D = Mat3x3D.Companion.rotateMatrix(Math.toRadians((double)Tool.INSTANCE.getAngFromMeta_Render(var17.field_145847_g)), 0.0, 1.0, 0.0).times(Vec3D(
                        (double)(var10000.field_145851_c - var17.field_145851_c) + (double)hitX,
                        (double)(var10000.field_145848_d - var17.field_145848_d) + (double)hitY,
                        (double)(var10000.field_145849_e - var17.field_145849_e) + (double)hitZ
                     ).minus(vec05005)).plus(vec05005)
            var10000.getCenterBlock().func_149727_a(world, var17.field_145851_c, var17.field_145848_d, var17.field_145849_e, player, side, (float)var15.x, (float)var15.y, (float)var15.z)
         } else {
            false
         }
      } else {
         false
      }
   }

   @SideOnly(Side.CLIENT)
   fun func_149651_a(par1IconRegister: IIconRegister) {
      textureIcon = par1IconRegister.func_94245_a("aegissystemmod:non")
      inventoryIcon = par1IconRegister.func_94245_a("aegissystemmod:hitbox")
   }

   @SideOnly(Side.CLIENT)
   fun func_149691_a(par1: Int, par2: Int): IIcon {
      inventoryIcon
   }

   @SideOnly(Side.CLIENT)
   fun func_149673_e(world: IBlockAccess, x: Int, y: Int, z: Int, side: Int): IIcon {
      var var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 !is TileHitBox) {
         var10000 = null
      }

      if ((
               if (var10000 as TileHitBox != null)
                  var10000 as TileHitBox.getCenterTile()
                  else
                  null
            )
            != null)
         textureIcon
         else
         inventoryIcon
      }

   fun func_149743_a(world: World, x: Int, y: Int, z: Int, searchBox: AxisAlignedBB, hitBoxes: MutableList<*>, hitEntity: Entity?) {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
      } else {
         var10000 as TileHitBox.addCollisionBoxesToList(world, x, y, z, searchBox, TypeIntrinsics.asMutableList(hitBoxes), hitEntity)
      }
   }

   fun func_149668_a(world: World, x: Int, y: Int, z: Int): AxisAlignedBB? {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
      } else {
         var10000 as TileHitBox.getCollisionBoundingBoxFromPool(world, x, y, z)
      }
   }

   fun func_149633_g(world: World, x: Int, y: Int, z: Int): AxisAlignedBB {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
      } else {
         var10000 as TileHitBox.getSelectedBoundingBoxFromPool(world, x, y, z)
      }
   }

   fun func_149719_a(world: IBlockAccess, x: Int, y: Int, z: Int) {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
      } else {
         var10000 as TileHitBox.setBlockBoundsBasedOnState(world)
      }
   }

   fun func_149683_g() {
      this.func_149676_a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F)
   }

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileHitBox() as TileEntity
   }

   fun func_149662_c(): Boolean {
      false
   }

   fun func_149721_r(): Boolean {
      false
   }

   public fun getHitBoxesPositions(corePos: Vec3I?, boxes: Sequence<AxisAlignedBB>): Set<Vec3I> {
      val hitBoxes: java.util.Set = LinkedHashSet()
      val var5: java.util.Iterator = boxes.iterator()

      while (var5.hasNext()) {
         val var9: AxisAlignedBB = var5.next() as AxisAlignedBB
         CollectionsKt.addAll(hitBoxes, RangeKt.rangeTo(CastKt.toVec3I(CastKt.floor(KotlinUtil.getMin(var9))), CastKt.toVec3I(CastKt.ceil(KotlinUtil.getMax(var9))).minus(Vec3I(1, 1, 1))))
      }

      if (corePos != null) {
         hitBoxes.remove(corePos)
      }

      return hitBoxes
   }

   fun func_149694_d(world: World, x: Int, y: Int, z: Int): Item? {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox")
      } else {
         var10000 as TileHitBox.getItem(world)
      }
   }

   @JvmStatic
   fun {
      val var0: BlockHitBox = BlockHitBox()
      INSTANCE = var0
      var0.func_149663_c("HitBoxBlock")
   }
}
