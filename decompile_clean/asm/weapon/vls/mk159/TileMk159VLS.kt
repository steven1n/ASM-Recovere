package com.gitlab.minecraft_defense_force.asm.weapon.vls.mk159

import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.vls.IVLSData
import com.gitlab.minecraft_defense_force.asm.weapon.vls.mk41.TileMk41VLSBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileMk159VLS : TileMk41VLSBase, IVLSData {
   public open val launcherType: LauncherType = LauncherType.Mk159

   public override fun getCellFlueGasNam(cell: Int): Int {
      return if (0 <= cell && 3 >= cell)
         0
         else
         (
            if (4 <= cell && 7 >= cell)
               1
               else
               (
                  if (8 <= cell && 11 >= cell)
                     0
                     else
                     (
                        if (12 <= cell && 15 >= cell)
                           1
                           else
                           (
                              if (16 <= cell && 19 >= cell)
                                 2
                                 else
                                 (if (20 <= cell && 23 >= cell) 3 else (if (24 <= cell && 27 >= cell) 2 else (if (27 <= cell && 31 >= cell) 3 else -1)))
                           )
                     )
               )
         )
      }

   protected override fun getXZFromAngAndCellForAngZero(hCell: Int): Vec3D {
      if (0 <= hCell && hCell < 4) {
         var x: Double = 0.0
var z: Double = 0.0
         when (hCell) {
            0 -> {
               x = -1.85
               z = -1.2
            }
            1 -> {
               x = 1.85
               z = -1.2
            }
            2 -> {
               x = -1.85
               z = 1.2
            }
            3 -> {
               x = 1.85
               z = 1.2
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
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 3.45, (double)this.field_145848_d, (double)this.field_145849_e - 3.25, (double)this.field_145851_c + 4.45, (double)this.field_145848_d + 7.5, (double)this.field_145849_e + 4.25)
      return var10000
   }
}
