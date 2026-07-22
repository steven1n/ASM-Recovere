package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_WCS
import com.gitlab.minecraft_defense_force.asm.weapon.mk141HMLauncher.TileHMLauncher

public class TileUYK44HarpoonMissile : TileUYK44(UYK44Type.HarpoonMissile), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val launcherPort: SlavePort<TileHMLauncher, TileUYK44HarpoonMissile> = ConnectionKt.SlavePort(this)
   public final val wcsPort: MasterPort<TileUYK44HarpoonMissile, TileUYK43_WCS>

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
