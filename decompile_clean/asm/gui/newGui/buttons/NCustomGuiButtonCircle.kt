package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.OnOffButtonBase
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public class NCustomGuiButtonCircle(radius: Double, center: Vec2D, displayText: String = "", onClick: () -> Unit = NGuiButtonBase.Companion.nop)
   : OnOffButtonBase {
   public open val size: Vec2D
   private final val radius: Double

   public final var displayText: String
      internal set

   protected override fun drawInternal() {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      val k: Int = this.getHoverState()
      GL11.glLineWidth(1.0F * (float)GuiElement.Companion.getGuiScale())
      GLTool.INSTANCE.glColorARGB(buttonFillColor)
      GLTool.INSTANCE.drawCircle(this.radius, this.radius, this.radius, true)
      GLTool.INSTANCE.glColorARGB(colors[k])
      GLTool.INSTANCE.drawCircle(this.radius, this.radius, this.radius, false)
      KotlinUtil.drawCenteredString$default(this.getFontRenderer(), this.displayText, this.radius, this.radius - 5.0, colors[k], false, 16, null)
   }

   init {
      Intrinsics.checkParameterIsNotNull(center, "center")
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      super(center.minus(Vec2D(radius, radius)), onClick)
      this.radius = radius
      this.displayText = displayText
      this.size = Vec2D(this.radius * 2, this.radius * 2)
   }

   public companion object {
      public final val buttonFillColor: Int
      public final val colors: IntArray
   }
}
