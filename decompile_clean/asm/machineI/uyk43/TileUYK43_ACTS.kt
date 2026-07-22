package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.acts.ActsNetworkData
import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort

public class TileUYK43_ACTS : TileUYK43(UYK43Type.ACTS), ICableUpdateTile {
   public final var actsNetworkData: ActsNetworkData?
      public final get() {
         return if (this.getEnabled()) this.actsNetworkData else null
      }

      internal set

   public final var activeActsWorld: ActsWorld?
      public final get() {
         return if (this.getEnabled()) this.activeActsWorld else null
      }

      internal set

   public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_ACTS> = ConnectionKt.SlavePort(this)
   public final val wcsPort: SlavePort<TileUYK43_WCS, TileUYK43_ACTS> = ConnectionKt.SlavePort(this)

   override fun func_145845_h() {
      super.func_145845_h()
      var var10000: ActsWorld = this.getActiveActsWorld()
      if (var10000 != null) {
         var10000.func_72835_b()
      }

      var10000 = this.getActiveActsWorld()
      if (var10000 != null) {
         var10000.func_72939_s()
      }
   }

   public final val tileCD: TileUYK43_CD?
      public final get() {
         return this.cdPort.getOtherPeer() as TileUYK43_CD
      }


   public final val tileWCS: TileUYK43_WCS?
      public final get() {
         return this.wcsPort.getOtherPeer() as TileUYK43_WCS
      }


   public final val enabled: Boolean
      public final get() {
         return this.getTileCD()
               != null
            && this.getTileWCS()
               != null
            }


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
