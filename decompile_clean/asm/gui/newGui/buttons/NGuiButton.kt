package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.EdgeReactRenderer
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public open class NGuiButton @JvmOverloads  public constructor(width: Int,
      height: Int,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      displayText: String = "",
      onClick: () -> Unit = NGuiButtonBase.Companion.nop
   )
   : NGuiButtonBase {
   public final var textColour: Int
      internal set

   public final val renderer: EdgeReactRenderer
   public open val size: Vec2D

   public final var displayText: String
      internal set

   protected override fun drawInternal() {
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      this.renderer.setTexTop(46 + this.getHoverState() * 20)
      val var10000: EdgeReactRenderer = this.renderer
      val var10001: TextureManager = this.getMinecraft().func_110434_K()
      var10000.draw(var10001)
      var textColor: Int = 14737632
      if (this.textColour != 0) {
         textColor = this.textColour
      } else if (!this.getEnabled()) {
         textColor = 10526880
      } else if (this.getHovering()) {
         textColor = 16777120
      }

      KotlinUtil.drawCenteredString$default(this.getFontRenderer(), this.displayText, this.getSize().x
            / (double)2, this.getSize().y
               / (double)2
            - (double)4, textColor, false, 16, null)
   }

   protected open fun getHoverState(): Int {
      var state: Byte = 1
      if (!this.getEnabled()) {
         state = 0
      } else if (this.getHovering()) {
         state = 2
      }

      return state
   }

   init {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      super(offset, onClick, null, 4, null)
      this.displayText = displayText
      this.renderer = EdgeReactRenderer(width, height, buttonTextures, 0, 0, 200, 20, 4)
      this.setOffset(offset)
      this.size = Vec2D(width, height)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int, height: Int, offset: Vec2D, displayText: java.lang.String) {
      this(width, height, offset, displayText, null, 16, null)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int, height: Int, offset: Vec2D) {
      this(width, height, offset, null, null, 24, null)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int, height: Int) {
      this(width, height, null, null, null, 28, null)
   }

   @JvmOverloads
   public constructor(width: Int, offset: Vec2D = Vec2D.Companion.ORIGIN, displayText: String = "", onClick: () -> Unit = NGuiButtonBase.Companion.nop) : Intrinsics.checkParameterIsNotNull(
         offset, "offset"
      ) {
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      this(width, 20, offset, displayText, onClick)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int, offset: Vec2D, displayText: java.lang.String) {
      this(width, offset, displayText, null, 8, null)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int, offset: Vec2D) {
      this(width, offset, null, null, 12, null)
   }

   @JvmOverloads
   open fun NGuiButton(width: Int) {
      this(width, null, null, null, 14, null)
   }

   public companion object {
      @JvmStatic
      protected final val buttonTextures: ResourceLocation
   }
}
