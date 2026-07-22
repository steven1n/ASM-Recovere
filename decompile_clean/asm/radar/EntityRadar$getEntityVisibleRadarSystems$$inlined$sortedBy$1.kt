package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.datalink.RadarSystemInfo
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD

{ a: T, b: T ->
   return ComparisonsKt.compareValues(Double.valueOf((a as RadarSystemInfo).tileCD.func_145835_a(this.$entity$inlined.field_70165_t, this.$entity$inlined.field_70163_u, this.$entity$inlined.field_70161_v)), Double.valueOf((b as RadarSystemInfo).tileCD.func_145835_a(this.$entity$inlined.field_70165_t, this.$entity$inlined.field_70163_u, this.$entity$inlined.field_70161_v)))
}