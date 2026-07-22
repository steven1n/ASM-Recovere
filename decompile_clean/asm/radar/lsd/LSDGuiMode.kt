package com.gitlab.minecraft_defense_force.asm.radar.lsd

import com.gitlab.minecraft_defense_force.asm.gui.GuiId

public enum class LSDGuiMode(guiId: GuiId) {
   ShowRadarOnly,
   RecordingGui,
   RecordedRadar;

   public final val guiId: GuiId

   init {
      this.guiId = guiId
   }
}
