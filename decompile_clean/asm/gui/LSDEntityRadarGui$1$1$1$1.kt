package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import kotlin.jvm.internal.Intrinsics

{ p1: Ally ->
   LSDEntityRadarGui.access$onAllyChanged(this.receiver as LSDEntityRadarGui, p1)
}