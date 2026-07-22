package com.gitlab.minecraft_defense_force.asm.toolStruct

import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.util.ResourceLocation

@SideOnly(Side.CLIENT)
public class UnicodeFontRenderer(mc: Minecraft) : FontRenderer {
   init {
      Intrinsics.checkParameterIsNotNull(mc, "mc")
      super(mc.field_71474_y, ResourceLocation("textures/font/ascii.png"), mc.field_71446_o, true)
   }
}
