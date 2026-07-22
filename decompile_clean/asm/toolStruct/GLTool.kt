package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.nio.IntBuffer
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import net.minecraft.client.gui.ScaledResolution
import net.minecraft.client.renderer.OpenGlHelper
import net.minecraft.client.renderer.Tessellator
import org.lwjgl.BufferUtils
import org.lwjgl.opengl.GL11

public object GLTool {
   private final var mc: Minecraft?
   @JvmStatic
   public GLTool INSTANCE = GLTool();

   public fun glColorARGB(color: Int) {
      GL11.glColor4ub((byte)(color shr 16 and 255), (byte)(color shr 8 and 255), (byte)(color and 255), (byte)(color shr 24 and 255))
   }

   public fun glColorARGBWithAutoAlpha(color: Int) {
      var a: Byte = (byte)(color shr 24 and 255)
      val r: Byte = (byte)(color shr 16 and 255)
      val g: Byte = (byte)(color shr 8 and 255)
      val b: Byte = (byte)(color and 255)
      if (a == (byte)0) {
         a = (byte)255
      }

      GL11.glColor4ub(r, g, b, a)
   }

   public fun drawCircle(x: Double, y: Double, r: Double, red: Float, green: Float, blue: Float, alpha: Float, filled: Boolean) {
      val var25: Float = red / 255.0F
      val var26: Float = green / 255.0F
      val var27: Float = blue / 255.0F
      val var28: Float = alpha / 255.0F
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glColor4f(var25, var26, var27, var28)
      GL11.glBegin(if (filled) 6 else 2)
      val x2: Double = 0.0
      val y2: Double = 0.0
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var21: Short = 360
      while (true) {
         if (i <= var21) break
         GL11.glVertex2d(x + Math.sin((double)i * Math.PI / 180.0) * r, y + Math.cos((double)i * Math.PI / 180.0) * r)

         i++
      }

      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }

   public fun drawCircle(x: Double, y: Double, r: Double, filled: Boolean) {
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(if (filled) 6 else 2)
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var9: Short = 360
      while (true) {
         if (i <= var9) break
         GL11.glVertex2d(x + Math.sin((double)i * Math.PI / 180.0) * r, y + Math.cos((double)i * Math.PI / 180.0) * r)

         i++
      }

      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }

   public fun setOverlayBlending() {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glEnable(3042)
      OpenGlHelper.func_148821_a(770, 771, 1, 0)
      GL11.glBlendFunc(770, 771)
   }

   public fun line(x1: Int, y1: Int, x2: Int, y2: Int, lineWidth: Float) {
      GL11.glLineWidth(lineWidth)
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(2)
      GL11.glVertex2i(x1, y1)
      GL11.glVertex2i(x2, y2)
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }

   public fun square2D(x1: Int, y1: Int, x2: Int, y2: Int, size: Float) {
      GL11.glLineWidth(size)
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(2)
      GL11.glVertex2i(x1, y1)
      GL11.glVertex2i(x2, y1)
      GL11.glVertex2i(x2, y2)
      GL11.glVertex2i(x1, y2)
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }

   public fun squareFill2D(x1: Int, y1: Int, x2: Int, y2: Int) {
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(6)
      GL11.glVertex2d((double)x1, (double)y2)
      GL11.glVertex2d((double)x2, (double)y2)
      GL11.glVertex2d((double)x2, (double)y1)
      GL11.glVertex2d((double)x1, (double)y1)
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }

   public fun squareVertex(a: Vec2D, b: Vec2D) {
      GL11.glVertex2d(a.x, a.y)
      GL11.glVertex2d(a.x, b.y)
      GL11.glVertex2d(b.x, b.y)
      GL11.glVertex2d(b.x, a.y)
   }

   public fun drawCenteredString(fontRenderer: FontRenderer, string: String, x: Int, y: Int, color: Int, shadow: Boolean = true, isUnicode: Boolean = true) {
      if (shadow) {
         fontRenderer.func_78261_a(string, x - fontRenderer.func_78256_a(string) / 2, y, color)
      } else {
         fontRenderer.func_78276_b(string, x - fontRenderer.func_78256_a(string) / 2, y, color)
      }
   }

   private fun magnificationRateWidth(): Double {
      mc = Minecraft.func_71410_x()
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      val var10000: Double = mc.field_71443_c
      val var10001: ScaledResolution = ScaledResolution
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      var10001./* $VF: Unable to resugar constructor */<init>(mc, mc.field_71443_c, mc.field_71440_d)
      return var10000 / var10001.func_78326_a()
   }

   private fun magnificationRateHeight(): Double {
      mc = Minecraft.func_71410_x()
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      val var10000: Double = mc.field_71440_d
      val var10001: ScaledResolution = ScaledResolution
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      var10001./* $VF: Unable to resugar constructor */<init>(mc, mc.field_71443_c, mc.field_71440_d)
      return var10000 / var10001.func_78328_b()
   }

   public fun glViewport(x: Int, y: Int, width: Int, height: Int) {
      val mrW: Double = this.magnificationRateWidth()
      val mrH: Double = this.magnificationRateHeight()
      val afterWidth: Int = (int)(mrW * width)
      val afterHeight: Int = (int)(mrH * height)
      val viewport: IntBuffer = BufferUtils.createIntBuffer(16)
      GL11.glGetInteger(2978, viewport)
      GL11.glViewport((int)(mrW * (double)x), (int)(mrH * (double)y), afterWidth, afterHeight)
      GL11.glScalef((float)viewport.get(2) / (float)afterWidth, (float)viewport.get(3) / (float)afterHeight, 1.0F)
   }

   public fun drawTexturedModalRect(x: Double, y: Double, u: Double, v: Double, w: Double, h: Double) {
      val tessellator: Tessellator = Tessellator.field_78398_a
      Tessellator.field_78398_a.func_78382_b()
      tessellator.func_78374_a(x + (double)0, y + h, 0.0, (u + (double)0) * (double)0.00390625F, (v + h) * (double)0.00390625F)
      tessellator.func_78374_a(x + w, y + h, 0.0, (u + w) * (double)0.00390625F, (v + h) * (double)0.00390625F)
      tessellator.func_78374_a(x + w, y + (double)0, 0.0, (u + w) * (double)0.00390625F, (v + (double)0) * (double)0.00390625F)
      tessellator.func_78374_a(x + (double)0, y + (double)0, 0.0, (u + (double)0) * (double)0.00390625F, (v + (double)0) * (double)0.00390625F)
      tessellator.func_78381_a()
   }

   public fun drawTexturedModalRect(x: Int, y: Int, u: Int, v: Int, w: Int, h: Int) {
      this.drawTexturedModalRect((double)x, (double)y, (double)u, (double)v, (double)w, (double)h)
   }
}
