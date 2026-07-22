package com.gitlab.minecraft_defense_force.asm.gui.newGui

public abstract class GuiController {
   public abstract val element: GuiElement

   public open fun tick() {
   }
}
