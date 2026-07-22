package com.gitlab.minecraft_defense_force.asm.gui

import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

{ it: Int ->
   GL11.glDisable(3553)
   GL11.glColor3ub((byte)243, (byte)0, (byte)18)
   GL11.glBegin(6)
   GL11.glVertex2d(10.0, 10.0)
   GL11.glVertex2d(10.0, 5.0)
   GL11.glVertex2d(7.5, 5.66)
   GL11.glVertex2d(5.66, 7.5)
   GL11.glVertex2d(5.0, 10.0)
   GL11.glVertex2d(5.66, 12.5)
   GL11.glVertex2d(7.5, 14.33)
   GL11.glVertex2d(10.0, 15.0)
   GL11.glVertex2d(12.5, 14.33)
   GL11.glVertex2d(14.33, 12.5)
   GL11.glVertex2d(15.0, 10.0)
   GL11.glVertex2d(14.33, 7.5)
   GL11.glVertex2d(12.5, 5.66)
   GL11.glVertex2d(10.0, 5.0)
   GL11.glEnd()
   GL11.glEnable(3553)
}