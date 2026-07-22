package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineO.fcS2.TileFCS2
import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.TileSPQ9
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public class TileUYK44GunFCS : TileUYK44(UYK44Type.GunFCS), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val gunPort: SlavePort<TileNavalGun, TileUYK44GunFCS> = ConnectionKt.SlavePort(this)
   public final val fcsPort: MasterPort<TileUYK44GunFCS, TileFCS2> =
      MasterPort(this, TileFCS2::class.java, SignalKind.White, TileUYK44GunFCS$fcsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      public final val spqPort: MasterPort<TileUYK44GunFCS, TileSPQ9> =
      MasterPort(this, TileSPQ9::class.java, SignalKind.White, TileUYK44GunFCS$spqPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      public final val controllerPort: com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS.ControllerPort<*>

   public final val controller: IGunController<*>?
      public final get() {
         return this.controllerPort.getOtherPeer() as IGunController<*>
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      super.initEntity()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
      val var10000: TileNavalGun = this.gunPort.getOtherPeer() as TileNavalGun
      val var2: TileNavalGun.FCSType = if (var10000 != null)
         var10000.getFcsType()
         else
         null
         var var3: Boolean
      if (var2 == null) {
         var3 = this.setAccept(true, true)
      } else {
         when (TileUYK44GunFCS$WhenMappings.$EnumSwitchMapping$0[var2.ordinal()]) {
            1 -> var3 = this.setAccept(true, false)
            2 -> var3 = this.setAccept(false, true)
            else -> throw NoWhenBranchMatchedException()
         }
      }

      if (var3) {
         TickEventManager.INSTANCE.setUpdate()
      }
   }

   private fun setAccept(fcs: Boolean, spq: Boolean): Boolean {
      val result: Boolean = this.fcsPort.getAccept() != fcs
         || this.spqPort.getAccept() != spq
         this.fcsPort.setAccept(fcs)
      this.spqPort.setAccept(spq)
      return result
   }

   public class ControllerPort<Slave extends TileEntity & ICableUpdateTile & IGunController<Slave>>(me: TileUYK44GunFCS, slaveTypes: List<Class<out Any>>)
      : MasterPort<TileUYK44GunFCS, Slave> {
      init {
         Intrinsics.checkParameterIsNotNull(me, "me")
         Intrinsics.checkParameterIsNotNull(slaveTypes, "slaveTypes")
         super(me, slaveTypes, SignalKind.Gray, TileUYK44GunFCS$ControllerPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      }
   }
}
