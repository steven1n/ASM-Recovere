package com.gitlab.minecraft_defense_force.asm.cable

import kotlin.jvm.internal.Intrinsics

{ it: SlavePort<Master, Slave> ->
   return !it.getHasConnection()
}