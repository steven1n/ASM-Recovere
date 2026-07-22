package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.EnumFacing

public interface ICableUpdateTile : ICableConnectableTile {
   public val portContainer: PortsContainer

   public open fun doSomethingPhase() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun doSomethingPhase(`$this`: ICableUpdateTile) {
      }

      @JvmStatic
      fun getCableExtendedLong(`$this`: ICableUpdateTile, side: EnumFacing): Double {
         DefaultImpls.getCableExtendedLong(`$this`, side)
      }
   }
}
