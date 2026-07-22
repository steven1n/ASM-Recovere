package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
import java.math.BigDecimal
import kotlin.jvm.internal.Intrinsics
import net.minecraft.block.Block
import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.entity.EntityLivingBase
import net.minecraft.item.ItemStack
import net.minecraft.server.MinecraftServer
import net.minecraft.util.EnumFacing
import net.minecraft.util.MathHelper
import net.minecraft.world.World

public object Tool {
   @JvmStatic
   public Tool INSTANCE = Tool();

   public final val clientMinecraft: Minecraft
      public final get() {
         val var10000: Minecraft = Minecraft.func_71410_x()
         return var10000
      }


   public final val serverMinecraft: MinecraftServer
      public final get() {
         val var10000: MinecraftServer = MinecraftServer.func_71276_C()
         return var10000
      }


   public final val clientWorld: World
      public final get() {
         val var10000: WorldClient = Minecraft.func_71410_x()
            .field_71441_e
         return var10000 as World
      }


   public final val serverWorld: World
      public final get() {
         val var10000: MinecraftServer = MinecraftServer.func_71276_C()
         val var1: World = var10000.func_130014_f_()
         return var1
      }


   public fun setBlockAngMetaData(world: World, entitylivingbase: EntityLivingBase, i: Int, j: Int, k: Int, block: Block) {
      world.func_72921_c(i, j, k, MathHelper.func_76128_c((double)(entitylivingbase.field_70177_z * 4.0F / 360.0F) + 2.5) and 3, 2)
      world.func_147464_a(i, j, k, block, block.func_149738_a(world))
   }

   public fun setBlockAngMetaData(world: World, entitylivingbase: EntityLivingBase, i: Int, j: Int, k: Int, block: Block, offcetAng: Double) {
      world.func_72921_c(i, j, k, MathHelper.func_76128_c(((double)entitylivingbase.field_70177_z + offcetAng) * (double)4.0F / (double)360.0F + 2.5) and 3, 2)
      world.func_147464_a(i, j, k, block, block.func_149738_a(world))
   }

   public fun getAngFromMeta_Math(meta: Int): Double {
      var var10000: Double
      when (meta % 4) {
         0 -> var10000 = 90.0
         1 -> var10000 = 180.0
         2 -> var10000 = -90.0
         3 -> var10000 = 0.0
         else -> throw IllegalArgumentException(
               StringBuilder().append("Tool.getAngFromMeta_Math meta: ").append(meta).append(" isn't Supported!").toString()
            ) as java.lang.Throwable
      }

      return var10000
   }

   public fun getAngFromMeta_Render(meta: Int): Float {
      var var10000: Float
      when (meta % 4) {
         0 -> var10000 = 0.0F
         1 -> var10000 = -90.0F
         2 -> var10000 = 180.0F
         3 -> var10000 = 90.0F
         else -> throw IllegalArgumentException(
               StringBuilder().append("Tool.getAngFromMeta_Render meta: ").append(meta).append(" isn't Supported!").toString()
            ) as java.lang.Throwable
      }

      return var10000
   }

   public fun getFacingFromMeta(meta: Int): EnumFacing {
      var var10000: EnumFacing
      when (meta % 4) {
         0 -> var10000 = EnumFacing.SOUTH
         1 -> var10000 = EnumFacing.EAST
         2 -> var10000 = EnumFacing.NORTH
         3 -> var10000 = EnumFacing.WEST
         else -> throw ArithmeticException("Blockmetadata is irregular") as java.lang.Throwable
      }

      return var10000
   }

   public fun round(var0: Int, var1: Double): Double {
      return BigDecimal(String.valueOf(var1)).setScale(var0 - 1, 4).doubleValue()
   }

   public fun intCollar(red: Int, green: Int, blue: Int, alpha: Int): Int {
      return (red shl 16) + (green shl 8) + (blue shl 0) + (alpha shl 24)
   }

   public fun sendChatMessage(st: String) {
      ModAegisSystem.Companion.getProxy().sendChatMessage(st)
   }

   public fun getMSItemStack(ms: MissileType?): ItemStack? {
      return if (Intrinsics.areEqual(ms, MissileType.SM2))
         ItemStack(
            ModAegisSystem.Companion.getItemSM2()
         )
         else
         (
            if (Intrinsics.areEqual(ms, MissileType.VLA))
               ItemStack(
                  ModAegisSystem.Companion.getItemVLA()
               )
               else
               (
                  if (Intrinsics.areEqual(ms, MissileType.TcTM))
                     ItemStack(
                        ModAegisSystem.Companion.getItemTcTM()
                     )
                     else
                     (
                        if (Intrinsics.areEqual(ms, MissileType.ESSM))
                           ItemStack(
                              ModAegisSystem.Companion.getItemESSM()
                           )
                           else
                           (
                              if (Intrinsics.areEqual(ms, MissileType.SRBOC))
                                 ItemStack(
                                    ModAegisSystem.Companion.getItemSRBOC()
                                 )
                                 else
                                 (
                                    if (Intrinsics.areEqual(ms, MissileType.SM3))
                                       ItemStack(
                                          ModAegisSystem.Companion.getItemSM3()
                                       )
                                       else
                                       (
                                          if (Intrinsics.areEqual(ms, MissileType.CANI13))
                                             ItemStack(
                                                ModAegisSystem.Companion.getItemCan13()
                                             )
                                             else
                                             (
                                                if (Intrinsics.areEqual(ms, MissileType.CANI14))
                                                   ItemStack(
                                                      ModAegisSystem.Companion.getItemCan14()
                                                   )
                                                   else
                                                   (
                                                      if (Intrinsics.areEqual(ms, MissileType.CANI15))
                                                         ItemStack(
                                                            ModAegisSystem.Companion.getItemCan15()
                                                         )
                                                         else
                                                         (
                                                            if (Intrinsics.areEqual(ms, MissileType.CANI25))
                                                               ItemStack(
                                                                  ModAegisSystem.Companion.getItemCan25()
                                                               )
                                                               else
                                                               (
                                                                  if (Intrinsics.areEqual(ms, MissileType.CANI214))
                                                                     ItemStack(
                                                                        ModAegisSystem.Companion.getItemCan214()
                                                                     )
                                                                     else
                                                                     (
                                                                        if (Intrinsics.areEqual(ms, MissileType.CANI21))
                                                                           ItemStack(
                                                                              ModAegisSystem.Companion.getItemCan21()
                                                                           )
                                                                           else
                                                                           null
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         )
      }

   public fun getCMSTArrayFromByteArray(byteArray: ByteArray): Array<CellMissileStatus> {
      val var2: Int = byteArray.length
      val var3: Array<CellMissileStatus> = arrayOfNulls(byteArray.length)

      repeat(var2) { var4 ->
         var var10000: CellMissileStatus
         when (byteArray[var4]) {
            0 -> var10000 = CellMissileStatus.NONE
            1 -> var10000 = CellMissileStatus.STARE
            2 -> var10000 = CellMissileStatus.Lunch
            3 -> var10000 = CellMissileStatus.Lunched
            4 -> var10000 = CellMissileStatus.Explode
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Input date : ").append(byteArray[var4]).append(" is not Support").toString()
               ) as java.lang.Throwable
         }

         var3[var4] = var10000
      }

      return var3
   }

   public fun getByteArrayFromCMSTArray(statuses: Array<CellMissileStatus>): ByteArray {
      val var2: Int = statuses.length
      val var3: ByteArray = ByteArray(statuses.length)

      repeat(var2) { var4 ->
         var var10000: Byte
         when (Tool$WhenMappings.$EnumSwitchMapping$0[statuses[var4].ordinal()]) {
            1 -> var10000 = 0
            2 -> var10000 = 1
            3 -> var10000 = 2
            4 -> var10000 = 3
            5 -> var10000 = 4
            else -> throw NoWhenBranchMatchedException()
         }

         var3[var4] = var10000
      }

      return var3
   }
}
