package com.gitlab.minecraft_defense_force.asm.gui

import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

{ it: Int ->
   GL11.glDisable(3553)
   GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
   GL11.glBegin(6)
   GL11.glVertex2i(5, 5)
   GL11.glVertex2i(5, 15)
   GL11.glVertex2i(15, 10)
   GL11.glEnd()
   GL11.glEnable(3553)
}