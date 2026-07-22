package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public class NCustomGuiButtonPower(size: Vec2D,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      displayText: String = "",
      onClick: () -> Unit = NGuiButtonBase.Companion.nop
   )
   : NGuiButtonBase {
   public open val size: Vec2D

   public final var displayText: String
      internal set

   protected override fun drawInternal() {
      val k: Int = this.getHoverState()
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glBlendFunc(770, 771)
      GLTool.INSTANCE.glColorARGB(colors[k].intValue())
      GL11.glBegin(7)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glLineWidth(1.0F * (float)GuiElement.Companion.getGuiScale())
      GLTool.INSTANCE.glColorARGB(edgeColors[k].intValue())
      GL11.glBegin(2)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glDisable(3042)
      KotlinUtil.drawCenteredString(this.getFontRenderer(), this.displayText, this.getSize()
               .x
            / (double)2, this.getSize()
                  .y
               / (double)2
            - (double)4, textColor, false)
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
      private final val edgeColors: Array<Int>
      private final val textColor: Int
   }
}
