package com.gitlab.minecraft_defense_force.asm.missile.item

import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import kotlin.jvm.internal.Intrinsics

public abstract class MissileCanisterItem : MissileItem {
   open fun MissileCanisterItem(type: MissileType) {
      Intrinsics.checkParameterIsNotNull(type, "type")
      super(type)
      this.func_111206_d("aegissystemmod:used_canister")
   }
}
