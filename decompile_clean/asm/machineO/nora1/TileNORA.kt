package com.gitlab.minecraft_defense_force.asm.machineO.nora1

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SatelliteTR
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.Packet
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing

public class TileNORA : CustomTileEntity, ICableUpdateTile {
   private final var enabled: Boolean = true
   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileNORA, TileUYK44SatelliteTR> =
      MasterPort(this, TileUYK44SatelliteTR::class.java, SignalKind.White, TileNORA$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockNORA.INSTANCE, this)
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.5, (double)this.field_145848_d, (double)this.field_145849_e - 0.5, (double)this.field_145851_c + 1.5, (double)this.field_145848_d + 2.1, (double)this.field_145849_e + 1.5)
      return var10000
   }

   fun func_145844_m(): Packet {
      val compound: NBTTagCompound = NBTTagCompound()
      this.func_145841_b(compound)
      S35PacketUpdateTileEntity(this.field_145851_c, this.field_145848_d, this.field_145849_e, 1, compound) as Packet
   }

   public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {
      if (pkt == null) {
         Intrinsics.throwNpe()
      }

      this.func_145839_a(pkt.func_148857_g())
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
