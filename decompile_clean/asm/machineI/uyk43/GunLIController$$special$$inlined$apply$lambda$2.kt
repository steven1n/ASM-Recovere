package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import kotlin.jvm.internal.Intrinsics

{ it: GunLaunchingItem ->
   GunLIController.access$getRemove$p(this.this$0).add(GunLIId.box-impl(it.getGunLIId()))
}