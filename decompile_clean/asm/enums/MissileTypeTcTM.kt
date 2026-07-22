package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import kotlin.jvm.internal.Intrinsics

public object MissileTypeTcTM : LaunchableMissileType(
      "TcTM", 3, 256.0, 0.0, 2740.0, 1600000.0, RangesKt.rangeTo(20000.0, 1600000.0), 700000.0, 0.0, 4.0, 200, 100, 264
   ) {
   @JvmStatic
   public MissileTypeTcTM INSTANCE = MissileTypeTcTM();

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return super.canUseFor(launchingItem)
         && launchingItem.getTarget() is MissileTargetPosition
      }

   public override fun toStringGUI(): String {
      return "TcTM"
   }
}
