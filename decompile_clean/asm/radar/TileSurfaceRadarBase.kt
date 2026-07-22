package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.enums.RadarType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44SurfaceRadar
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RPowerMessage
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import kotlin.jvm.internal.Intrinsics
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.EnumFacing

public abstract class TileSurfaceRadarBase : RotateModelTile, ICableUpdateTile, IPowerControlledByUser, IRadarAntenna {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val uykPort: MasterPort<TileSurfaceRadarBase, TileUYK44SurfaceRadar> =
      MasterPort(this, TileUYK44SurfaceRadar::class.java, SignalKind.White, TileSurfaceRadarBase$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   public abstract val radarType: RadarType

   public override fun doSomethingPhase() {
      var var3: TileUYK43_CD
      run label21@{
         val var10000: TileUYK44SurfaceRadar = this.uykPort.getOtherPeer() as TileUYK44SurfaceRadar
         if (var10000 != null) {
            val var2: MasterPort = var10000.getCdPort()
            if (var2 != null) {
               var3 = var2.getOtherPeer() as TileUYK43_CD
               return@label21
            }
         }

         var3 = null
      }

      if (var3 == null) {
         this.setRotateONOFFSer(false)
      }
   }

   open fun func_145843_s() {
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

   public open var power: Boolean
      public open get() {
         return this.getRotateONOFF()
      }

      public open set(value) {
         this.setRotateONOFF(value)
      }


   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.Radar
      }


   override fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      val p: Boolean = compound.func_74767_n("power")
      if (this.getRotateONOFF() != p) {
         this.setRotateONOFF(p)
         PacketHandlerASM.sendPacketAll(PowerMessage(this, p))
      }
   }

   override fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74757_a("power", this.getRotateONOFF())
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
}
