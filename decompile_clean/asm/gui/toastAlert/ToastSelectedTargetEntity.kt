package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import kotlin.jvm.internal.Intrinsics

public class ToastSelectedTargetEntity(targetInfoSting: String) : ToastItem {
   init {
      Intrinsics.checkParameterIsNotNull(targetInfoSting, "targetInfoSting")
      super(GuiId.TargetEntity, 100, false, "Set Target Entity to $targetInfoSting")
   }
}
