package com.gitlab.minecraft_defense_force.asm.gui.radarGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D

public interface IRadarElement {
   public val position: Vec3D?

   public abstract fun render(on: NRadarGuiElement) {
   }
}
