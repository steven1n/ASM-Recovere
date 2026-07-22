package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import kotlin.jvm.internal.Intrinsics

public open class ContainerLSDRecordedRadar : ContainerASM, ContainerLSD {
   public open val tileLSD: TileLSD? = null as TileLSD

   public constructor(lsd: TileLSD) : Intrinsics.checkParameterIsNotNull(lsd, "lsd") {
      super()
      this.tileLSD = lsd
   }

}
