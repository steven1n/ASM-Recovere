package com.gitlab.minecraft_defense_force.asm.machineO.fcS2_31

import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileFCS2_31 : RotateModelTile {
   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.4, (double)this.field_145848_d, (double)this.field_145849_e - 0.4, (double)this.field_145851_c + 1.4, (double)this.field_145848_d + 2.1, (double)this.field_145849_e + 1.4)
      return var10000
   }
}
