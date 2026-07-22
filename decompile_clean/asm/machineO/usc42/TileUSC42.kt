package com.gitlab.minecraft_defense_force.asm.machineO.usc42

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44DataLINK11
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile2
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing

public class TileUSC42 : RotateModelTile2, ICableUpdateTile, IPowerControlledByUser {
   public open var power: Boolean
      internal final set

   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileUSC42, TileUYK44DataLINK11> =
      MasterPort(this, TileUYK44DataLINK11::class.java, SignalKind.White, TileUSC42$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RPowerMessage(this))
      }

      super.func_145829_t()
   }

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockUSC42.INSTANCE, this)
      }


   @SideOnly(Side.CLIENT)
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a((double)this.field_145851_c - 0.5, (double)this.field_145848_d, (double)this.field_145849_e - 0.5, (double)this.field_145851_c + 1.5, (double)this.field_145848_d + 2.0, (double)this.field_145849_e + 1.5)
      return var10000
   }

   override fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      this.setPower(compound.func_74767_n("power"))
      this.func_70296_d()
   }

   override fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74757_a("power", this.getPower())
   }

   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.Network
      }


   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }

   override fun canChangePower(): Boolean {
      DefaultImpls.canChangePower(this)
   }

   override fun getPowerName(): java.lang.String {
      DefaultImpls.getPowerName(this)
   }

   public companion object {
      public const val communicationMaxRange: Double = 2.209E9
   }
}
