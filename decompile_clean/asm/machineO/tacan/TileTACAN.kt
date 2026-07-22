package com.gitlab.minecraft_defense_force.asm.machineO.tacan

import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileTACAN : CustomTileEntity {
   public final var netChannelNum: Int = 1
      public final set(num) {
         var numx: Int = num

         while (numx < 0) {
            numx += 40
         }

         while (numx >= 40) {
            numx -= 40
         }

         this.netChannelNum = numx
      }


   public final val enabled: Boolean = true

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.3, (double)this.field_145848_d, (double)this.field_145849_e - 0.3, (double)this.field_145851_c + 1.3, (double)this.field_145848_d + (double)4, (double)this.field_145849_e + 1.3)
      return var10000
   }
}
