package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import kotlin.jvm.internal.Intrinsics

public class ToastPowerCantChange(powerName: String, reason: String) : ToastItem {
   public final val powerName: String
   public final val reason: String

   init {
      Intrinsics.checkParameterIsNotNull(powerName, "powerName")
      Intrinsics.checkParameterIsNotNull(reason, "reason")
      super(
         GuiId.Power,
         120,
         true,
         if (reason.length() == 0) CollectionsKt.listOf("$powerName can't Change Power!") else CollectionsKt.listOf("$powerName can't Change Power!", reason)
      )
      this.powerName = powerName
      this.reason = reason
   }
}
