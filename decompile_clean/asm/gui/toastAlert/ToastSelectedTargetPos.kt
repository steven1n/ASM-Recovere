package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import kotlin.jvm.internal.Intrinsics

public class ToastSelectedTargetPos(posString: String) : ToastItem {
   init {
      Intrinsics.checkParameterIsNotNull(posString, "posString")
      super(GuiId.TargetPos, 100, false, "Set Target Pos to $posString")
   }
}
