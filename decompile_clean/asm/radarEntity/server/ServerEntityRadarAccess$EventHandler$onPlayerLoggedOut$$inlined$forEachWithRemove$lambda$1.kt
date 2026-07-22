package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP

{ it: EntityPlayerMP ->
   return Intrinsics.areEqual(it, this.$event$inlined.player)
}