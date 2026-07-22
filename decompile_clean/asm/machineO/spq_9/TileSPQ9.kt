package com.gitlab.minecraft_defense_force.asm.machineO.spq_9

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import com.gitlab.minecraft_defense_force.asm.machineO.TileGunFCSBase
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB

public class TileSPQ9 : TileGunFCSBase {
   public final val uykPort: SlavePort<TileUYK44GunFCS, TileSPQ9>

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.3, (double)this.field_145848_d, (double)this.field_145849_e - 0.3, (double)this.field_145851_c + 1.3, (double)this.field_145848_d + 2.1, (double)this.field_145849_e + 1.3)
      return var10000
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockSPQ9.INSTANCE, this)
      }

}
