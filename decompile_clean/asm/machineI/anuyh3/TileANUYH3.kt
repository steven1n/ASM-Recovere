package com.gitlab.minecraft_defense_force.asm.machineI.anuyh3

import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileANUYH3 : CustomTileEntity {
   override fun func_145845_h() {
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, (double)this.field_145851_c + 1.0, (double)this.field_145848_d + 2.0, (double)this.field_145849_e + 1.0)
      return var10000
   }
}
