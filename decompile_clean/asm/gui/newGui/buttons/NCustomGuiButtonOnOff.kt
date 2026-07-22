package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.EdgeReactRenderer
import com.gitlab.minecraft_defense_force.asm.gui.newGui.OnOffButtonBase
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public open class NCustomGuiButtonOnOff @JvmOverloads  public constructor(width: Int,
      height: Int = 20,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      displayText: String = "",
      onClick: () -> Unit = NGuiButtonBase.Companion.nop
   )
   : OnOffButtonBase {
   public open val size: Vec2D
   public final val renderer: EdgeReactRenderer

   public final var displayText: String
      internal set

   protected override fun drawInternal() {
      this.getMinecraft().func_110434_K().func_110577_a(buttonTextures)
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      this.renderer.setTexTop(this.getHoverState() * 20)
      val var10000: EdgeReactRenderer = this.renderer
      val var10001: TextureManager = this.getMinecraft().func_110434_K()
      var10000.draw(var10001)
      var textColor: Int = 14737632
      if (!this.getEnabled()) {
         textColor = 10526880
      } else if (this.getPush()) {
         textColor = ENABLED_COLLAR
      }

      KotlinUtil.drawCenteredString$default(this.getFontRenderer(), this.displayText, this.getSize()
               .x
            / (double)2, this.getSize()
                  .y
               / (double)2
            - (double)4, textColor, false, 16, null)
   }

   init {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      super(offset, onClick)
      this.displayText = displayText
      this.size = Vec2D(width, height)
      this.renderer = EdgeReactRenderer(width, height, buttonTextures, 0, 0, 200, 20, 4)
   }

   @JvmOverloads
   open fun NCustomGuiButtonOnOff(width: Int, height: Int, offset: Vec2D, displayText: java.lang.String) {
      this(width, height, offset, displayText, null, 16, null)
   }

   @JvmOverloads
   open fun NCustomGuiButtonOnOff(width: Int, height: Int, offset: Vec2D) {
      this(width, height, offset, null, null, 24, null)
   }

   @JvmOverloads
   open fun NCustomGuiButtonOnOff(width: Int, height: Int) {
      this(width, height, null, null, null, 28, null)
   }

   @JvmOverloads
   open fun NCustomGuiButtonOnOff(width: Int) {
      this(width, 0, null, null, null, 30, null)
   }

   public constructor(width: Int, offset: Vec2D = Vec2D.Companion.ORIGIN, displayText: String = "", onClick: () -> Unit = NGuiButtonBase.Companion.nop) : Intrinsics.checkParameterIsNotNull(
         offset, "offset"
      ) {
      Intrinsics.checkParameterIsNotNull(displayText, "displayText")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      this(width, 20, offset, displayText, onClick)
   }

   public companion object {
      private final val ENABLED_COLLAR: Int
      private final val buttonTextures: ResourceLocation
   }
}
