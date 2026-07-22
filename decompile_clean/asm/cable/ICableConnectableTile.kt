package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.EnumFacing

public interface ICableConnectableTile {
   public val info: CableConnectableInfo

   public open fun getCableExtendedLong(side: EnumFacing): Double {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getCableExtendedLong(`$this`: ICableConnectableTile, side: EnumFacing): Double {
         0.0
      }
   }
}
