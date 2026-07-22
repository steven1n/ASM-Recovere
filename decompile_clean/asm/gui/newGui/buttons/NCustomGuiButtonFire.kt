package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public class NCustomGuiButtonFire(size: Vec2D,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      displayText: String = "",
      onClick: () -> Unit = NGuiButtonBase.Companion.nop
   )
   : NGuiButtonBase {
   public open val size: Vec2D

   public final var displayText: String
      internal set

   protected override fun drawInternal() {
      val color: Int = colors[this.getHoverState()].intValue()
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glBlendFunc(770, 771)
      GLTool.INSTANCE.glColorARGB(color)
      GL11.glBegin(7)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glLineWidth(1.0F * (float)GuiElement.Companion.getGuiScale())
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glBegin(2)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glDisable(3042)
      GL11.glPushMatrix()
      GL11.glTranslated(this.getSize()
               .x
            / (double)2, this.getSize()
               .y
            / (double)2, 0.0)
      GL11.glScaled(1.6, 1.6, 1.6)
      GL11.glTranslated(0.0, -4.0, 0.0)
      KotlinUtil.drawCenteredString(this.getFontRenderer(), this.displayText, 0.0, 0.0, textColor, false)
      GL11.glScaled(0.625, 0.625, 0.625)
      GL11.glPopMatrix()
   }

   private fun getHoverState(): Int {
      return if (!this.getEnabled())
         0
         else
         (if (this.getHovering()) 2 else 1)
      }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      super(offset, onClick, null, 4, null)
      this.size = size
      this.displayText = displayText
   }

   public companion object {
      private final val colors: Array<Int>
      private final val textColor: Int
   }
}
