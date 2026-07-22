package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.block.hitBox.BigBlockContainer
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableBlock
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.toolStruct.IDataReceiveWithADS
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.block.material.Material
import net.minecraft.entity.EntityLivingBase
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.item.ItemStack
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.util.MathHelper
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public object BlockLSD : BigBlockContainer, ICableConnectableBlock, IDataReceiveWithADS {
   public final val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   @JvmStatic
   public BlockLSD INSTANCE;

   public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {
      return info
   }

   fun func_149742_c(world: World, x: Int, y: Int, z: Int): Boolean {
      y < world.func_72800_K() - 1 && super.func_149742_c(world, x, y + 1, z)
   }

   public fun calculateMetaFromPlayer(player: EntityLivingBase): Int {
      return MathHelper.func_76128_c((double)(player.field_70177_z * 4.0F / 360.0F) + 2.5) and 3
   }

   public override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {
      return SequencesKt.sequenceOf(arrayOf(
            this.getCollisionBoundingBox(
               base.x,
               base.y,
               base.z,
               this.calculateMetaFromPlayer(player)
            )
         ))
   }

   public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {
      return TuplesKt.to(SequencesKt.sequenceOf(arrayOf(
               this.getCollisionBoundingBox(
                  0,
                  0,
                  0,
                  this.calculateMetaFromPlayer(player)
               )
            )), UtilKt.getOrgin(Vec3I.Companion))
   }

   public override fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {
      return SequencesKt.sequenceOf(arrayOf(this.getCollisionBoundingBox(base.x, base.y, base.z, meta)))
   }

   override fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {
      super.func_149689_a(world, x, y, z, player, stack)
      world.func_72921_c(x, y, z, this.calculateMetaFromPlayer(player), 2)
      world.func_147464_a(x, y, z, this as Block, this.func_149738_a(world))
      TickEventManager.INSTANCE.setUpdate()
   }

   override fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {
      val var10000: TileEntity = world.func_147438_o(x, y, z)
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD")
      } else {
         val tileR: TileLSD = var10000 as TileLSD
         if (var10000 as TileLSD.getSeats()
            != null) {
            val var12: Array<EntitySeat> = tileR.getSeats()
            if (var12 == null) {
               Intrinsics.throwNpe()
            }

            val var10: Array<EntitySeat> = var12
            val var11: Int = var12.length

            repeat(var11) { var9 ->
               var10[var9].func_70106_y()
            }
         }

         super.func_149749_a(world, x, y, z, p_149749_5_, meta)
      }
   }

   private fun getCollisionBoundingBox(x: Int, y: Int, z: Int, meta: Int): AxisAlignedBB {
      var var10000: AxisAlignedBB
      when (meta and 3) {
         0 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 3.0, (double)y, (double)z - 1.0, (double)x + 4.0, (double)y + 2.0, (double)z)
         1 -> var10000 = AxisAlignedBB.func_72330_a((double)x + 1.0, (double)y, (double)z - 3.0, (double)x + 2.0, (double)y + 2.0, (double)z + 4.0)
         2 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 3.0, (double)y, (double)z + 1.0, (double)x + 4.0, (double)y + 2.0, (double)z + 2.0)
         3 -> var10000 = AxisAlignedBB.func_72330_a((double)x - 1.0, (double)y, (double)z - 3.0, (double)x, (double)y + 2.0, (double)z + 4.0)
         else -> throw NotImplementedError("there is and 3") as java.lang.Throwable
      }

      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      return var10000
   }

   fun func_149727_a(world: World, x: Int, y: Int, z: Int, player: EntityPlayer, side: Int, hitX: Float, hitY: Float, hitZ: Float): Boolean {
      if (world.field_72995_K) {
         true
      } else {
         var var10000: TileEntity = world.func_147438_o(x, y, z)
         if (var10000 !is TileLSD) {
            var10000 = null
         }

         val tile: TileLSD = var10000 as TileLSD
         val yaw: Byte = (byte)world.func_72805_g(x, y, z)
         if (tile != null) {
            var canOpenGui: Boolean = false
            if (side == 2 && yaw == 2) {
               canOpenGui = true
            } else if (side == 3 && yaw == 0) {
               canOpenGui = true
            } else if (side == 4 && yaw == 1) {
               canOpenGui = true
            } else if (side == 5 && yaw == 3) {
               canOpenGui = true
            }

            if (canOpenGui) {
               if ((hitX < -2.35 || hitX > 2.75) && hitY < 0.4) {
                  KotlinUtil.openGui(player, GuiId.RadarCommand, world, x, y, z)
               } else {
                  val seats: Array<EntitySeat> = tile.getSeats()
                  if (seats != null) {
                     var flag: Boolean = false
                     val var17: Array<EntitySeat> = seats
                     val var18: Int = seats.length

                     repeat(var18) { var16 ->
                        if (var17[var16].field_70153_n === player) {
                           KotlinUtil.openGui(player, tile.getMode().getGuiId(), world, x, y, z)
                           flag = true
                           break
                        }
                     }

                     if (!flag && !world.field_72995_K) {
                        if (seats[2].field_70153_n == null) {
                           player.func_70078_a(seats[2])
                        } else if (seats[1].field_70153_n == null) {
                           player.func_70078_a(seats[1])
                        } else if (seats[3].field_70153_n == null) {
                           player.func_70078_a(seats[3])
                        } else if (seats[0].field_70153_n == null) {
                           player.func_70078_a(seats[0])
                        } else if (seats[4].field_70153_n == null) {
                           player.func_70078_a(seats[4])
                        }
                     }
                  }
               }
            } else if (world.field_72995_K) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append("Channel:").append(tile.getNetChannelNum()).append("  OPSEnabled:").append(tile.getRadarEnabled()).append(" NORAEnabled:").append(tile.getNoraEnabled()).toString()
                  ) as IChatComponent)
            }
         }

         true
      }
   }

   fun func_149668_a(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      this.getCollisionBoundingBox(x, y, z, world.func_72805_g(x, y, z))
   }

   fun func_149633_g(world: World?, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (world == null) {
         Intrinsics.throwNpe()
      }

      var var10000: AxisAlignedBB
      when (world.func_72805_g(x, y, z)) {
         0 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 3), (double)y, (double)(z - 1), (double)(x + 4), (double)y + 2.5, (double)z)
         }
         1 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x + 1), (double)y, (double)(z - 3), (double)(x + 2), (double)y + 2.5, (double)(z + 4))
         }
         2 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 3), (double)y, (double)(z + 1), (double)(x + 4), (double)y + 2.5, (double)(z + 2))
         }
         3 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)(x - 1), (double)y, (double)(z - 3), (double)x, (double)y + 2.5, (double)(z + 4))
         }
         else -> {
            var10000 = AxisAlignedBB.func_72330_a((double)x, (double)y, (double)z, (double)x + 1.0, (double)y + 1.0, (double)z + 1.0)
         }
      }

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

   fun func_149915_a(world: World, a: Int): TileEntity {
      TileLSD() as TileEntity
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
      val var0: BlockLSD = BlockLSD()
      INSTANCE = var0
      var0.func_149647_a(ModAegisSystem.Companion.ASMTabs)
      var0.func_149663_c("RadarGui")
      var0.func_149658_d("aegissystemmod:radar_gui")
   }
}
