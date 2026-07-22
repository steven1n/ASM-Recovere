package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity

public abstract class TileMissileLauncher : CustomTileEntity {
   public abstract fun canLaunch(MT: MissileType?): Boolean {
   }

   public abstract fun canLaunchTime(): Boolean {
   }
}
