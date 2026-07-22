package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK
import com.gitlab.minecraft_defense_force.asm.machineO.usc42.TileUSC42

public class TileUYK44DataLINK11 : TileUYK44(UYK44Type.DataLINK11), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val usc42Port: SlavePort<TileUSC42, TileUYK44DataLINK11> = ConnectionKt.SlavePort(this)
   public final val uyk43Port: MasterPort<TileUYK44DataLINK11, TileUYK43_LINK> =
      MasterPort(this, TileUYK43_LINK::class.java, SignalKind.Gray, TileUYK44DataLINK11$uyk43Port$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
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
