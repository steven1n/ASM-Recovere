package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.cable.OnChangeConnection
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import kotlin.jvm.internal.Intrinsics

{ it: OnChangeConnection<TileSPY1D> ->
   if (!TileUYK43_SPY1D.access$getWorldObj$p(this.this$0)
      .field_72995_K) {
      this.this$0.setPower(false)
   }
}