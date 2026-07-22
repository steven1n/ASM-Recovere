package com.gitlab.minecraft_defense_force.asm.gui

import cpw.mods.fml.client.IModGuiFactory
import cpw.mods.fml.client.IModGuiFactory.RuntimeOptionCategoryElement
import cpw.mods.fml.client.IModGuiFactory.RuntimeOptionGuiHandler
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiScreen

public class ASMModGuiFactory : IModGuiFactory {
   public open fun initialize(minecraftInstance: Minecraft?) {
   }

   public open fun mainConfigGuiClass(): Class<out GuiScreen> {
      return ASMMainConfigGui::class.java
   }

   public open fun runtimeGuiCategories(): MutableSet<RuntimeOptionCategoryElement>? {
      return null
   }

   public open fun getHandlerFor(element: RuntimeOptionCategoryElement?): RuntimeOptionGuiHandler? {
      return null
   }
}
