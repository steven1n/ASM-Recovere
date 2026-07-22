package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk158

import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk41.TileMk41VLSBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileMk158VLS : TileMk41VLSBase {
   public open val launcherType: LauncherType = LauncherType.Mk158

   public override fun getCellFlueGasNam(cell: Int): Int {
      return if (0 <= cell && 3 >= cell)
         0
         else
         (
            if (8 <= cell && 11 >= cell)
               0
               else
               (
                  if (3 <= cell && 7 >= cell)
                     1
                     else
                     (
                        if (12 <= cell && 15 >= cell)
                           1
                           else
                           (
                              if (16 <= cell && 19 >= cell)
                                 2
                                 else
                                 (
                                    if (24 <= cell && 27 >= cell)
                                       2
                                       else
                                       (
                                          if (20 <= cell && 23 >= cell)
                                             3
                                             else
                                             (
                                                if (28 <= cell && 31 >= cell)
                                                   3
                                                   else
                                                   (
                                                      if (32 <= cell && 35 >= cell)
                                                         4
                                                         else
                                                         (
                                                            if (40 <= cell && 43 >= cell)
                                                               4
                                                               else
                                                               (
                                                                  if (36 <= cell && 39 >= cell)
                                                                     5
                                                                     else
                                                                     (
                                                                        if (44 <= cell && 47 >= cell)
                                                                           5
                                                                           else
                                                                           (
                                                                              if (48 <= cell && 51 >= cell)
                                                                                 6
                                                                                 else
                                                                                 (
                                                                                    if (56 <= cell && 59 >= cell)
                                                                                       6
                                                                                       else
                                                                                       (
                                                                                          if (52 <= cell && 55 >= cell)
                                                                                             7
                                                                                             else
                                                                                             (if (60 <= cell && 63 >= cell) 7 else -1)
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
                     )
               )
         )
      }

   protected override fun getXZFromAngAndCellForAngZero(hCell: Int): Vec3D {
      if (0 <= hCell && hCell < 8) {
         var x: Double = 0.0
var z: Double = 0.0
         when (hCell) {
            0 -> {
               x = -1.85
               z = -3.6
            }
            1 -> {
               x = 1.85
               z = -3.6
            }
            2 -> {
               x = -1.85
               z = -1.2
            }
            3 -> {
               x = 1.85
               z = -1.2
            }
            4 -> {
               x = -1.85
               z = 1.2
            }
            5 -> {
               x = 1.85
               z = 1.2
            }
            6 -> {
               x = -1.85
               z = 3.6
            }
            7 -> {
               x = 1.85
               z = 3.6
            }
            else -> {}
         }

         return Vec3D(x, 0.0, z)
      } else {
         throw IllegalArgumentException("hCell") as java.lang.Throwable
      }
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 3.45, (double)this.field_145848_d, (double)this.field_145849_e - 4.75, (double)this.field_145851_c + 4.45, (double)this.field_145848_d + 7.5, (double)this.field_145849_e + 5.75)
      return var10000
   }
}
