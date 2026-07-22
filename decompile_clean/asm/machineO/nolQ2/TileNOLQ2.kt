package com.gitlab.minecraft_defense_force.asm.machineO.nolQ2

import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.Packet
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.util.AxisAlignedBB

public class TileNOLQ2 : CustomTileEntity {
   public final val enabled: Boolean = true

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.5, (double)this.field_145848_d, (double)this.field_145849_e - 0.5, (double)this.field_145851_c + 1.5, (double)this.field_145848_d + 2.3, (double)this.field_145849_e + 1.5)
      return var10000
   }

   fun func_145844_m(): Packet {
      val compound: NBTTagCompound = NBTTagCompound()
      this.func_145841_b(compound)
      S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, compound) as Packet
   }

   public open fun onDataPacket(net: NetworkManager, pkt: S35PacketUpdateTileEntity) {
      this.func_145839_a(pkt.func_148857_g())
   }
}
