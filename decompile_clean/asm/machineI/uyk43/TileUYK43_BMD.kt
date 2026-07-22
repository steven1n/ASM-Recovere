package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort

public class TileUYK43_BMD : TileUYK43(UYK43Type.BMD), ICableUpdateTile {
   public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_BMD> = ConnectionKt.SlavePort(this)

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      super.initEntity()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      super.func_145843_s()
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }
}
