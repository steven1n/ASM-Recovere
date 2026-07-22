package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import kotlin.jvm.internal.Intrinsics

{ it: SingleServerRadarEntityData ->
   return it.isLost()
      || !it.getStatus().isVisibleFromRadar()
   }