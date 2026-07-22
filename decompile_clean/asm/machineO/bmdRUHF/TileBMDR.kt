package com.gitlab.minecraft_defense_force.asm.machineO.bmdRUHF

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.machineO.bmd.TileBMD
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileBMDR : TileBMD, ICableConnectableTile {
   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockBMDR.INSTANCE, this)
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.setUpdate()
      super.func_145829_t()
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.3, (double)this.field_145848_d, (double)this.field_145849_e - 0.3, (double)this.field_145851_c + 1.3, (double)this.field_145848_d + 2.75, (double)this.field_145849_e + 1.3)
      return var10000
   }
}
