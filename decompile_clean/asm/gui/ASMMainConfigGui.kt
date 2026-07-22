package com.gitlab.minecraft_defense_force.asm.gui

import com.gitlab.minecraft_defense_force.asm.ASMConfigCore
import cpw.mods.fml.client.config.GuiConfig
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.gui.GuiScreen
import net.minecraftforge.common.config.ConfigElement

public class ASMMainConfigGui(parent: GuiScreen) : GuiConfig {
   init {
      Intrinsics.checkParameterIsNotNull(parent, "parent")
      super(parent, ConfigElement(ASMConfigCore.INSTANCE.config.getCategory("general")).getChildElements(), "AegisSystemMod", false, false, "Aegis System Mod")
   }
}
