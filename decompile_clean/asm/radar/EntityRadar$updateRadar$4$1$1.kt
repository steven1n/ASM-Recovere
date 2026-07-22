package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import kotlin.jvm.internal.Intrinsics

{ p1: Iterable<SingleServerRadarEntityData> ->
   return this.receiver as ServerEntityRadarAccess.createComplex(p1)
}