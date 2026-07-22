package com.gitlab.minecraft_defense_force.asm.machineO.bmd

import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.EnumFacing

public abstract class TileBMD : RotateModelTile, ICableConnectableTile {
   override fun getCableExtendedLong(side: EnumFacing): Double {
      DefaultImpls.getCableExtendedLong(this, side)
   }
}
