package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget

public interface ILaunchingItemGuiInfo<LIId> {
   public val liId: Any

   public val target: MissileTarget

   public val weaponName: IColoredText?

   public val statusName: IColoredText
}
