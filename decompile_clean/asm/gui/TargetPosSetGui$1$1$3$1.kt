package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.gui.TargetPosSetGui.AxisOrNone
import kotlin.jvm.internal.Intrinsics

{ p1: AxisOrNone ->
   TargetPosSetGui.access$onXYZChanged(this.receiver as TargetPosSetGui, p1)
}