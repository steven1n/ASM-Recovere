package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import kotlin.jvm.internal.Intrinsics

public open class ContainerLSDRecordingRadar : ContainerRadar, ContainerLSD {
   public open val tileLSD: TileLSD? = null as TileLSD

   public constructor(ERA: ServerEntityRadarAccess, lsd: TileLSD) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {
      Intrinsics.checkParameterIsNotNull(lsd, "lsd")
      super(ERA)
      this.tileLSD = lsd
   }

}
