package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.audio.ISound
import net.minecraft.client.audio.PositionedSoundRecord
import net.minecraft.client.audio.SoundHandler
import net.minecraft.util.ResourceLocation

public abstract class NGuiButtonBase : GuiElement {
   public final var enabled: Boolean
      internal set

   private final var clicked: Boolean

   public final var onClick: () -> Unit
      internal set

   public final var onUnClick: () -> Unit
      internal set

   @JvmStatic
   private Function0<Unit> nop = {
   };
   @JvmStatic
   public NGuiButtonBase.Companion Companion = NGuiButtonBase.Companion(null);

   protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
      if (button == 0 && this.enabled) {
         val mc: Minecraft = Minecraft.func_71410_x()
         mc.func_147118_V().func_147682_a(PositionedSoundRecord.func_147674_a(ResourceLocation("gui.button.press"), 1.0F) as ISound)
         this.onClick.invoke()
         this.clicked = true
      }

      super.mouseDownInternal(mouseAt, button)
   }

   protected override fun mouseUpInternal(mouseAt: Vec2D, button: Int) {
      if (button == 0 && this.clicked) {
         this.onUnClick.invoke()
         this.clicked = false
      }

      super.mouseUpInternal(mouseAt, button)
   }

   protected override fun mouseLeaveInternal(mouseAt: Vec2D) {
      if (this.clicked) {
         this.onUnClick.invoke()
         this.clicked = false
      }

      super.mouseLeaveInternal(mouseAt)
   }

   @JvmOverloads
   open fun NGuiButtonBase(offset: Vec2D, onClick: () -> Unit, onUnClick: () -> Unit) {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      Intrinsics.checkParameterIsNotNull(onUnClick, "onUnClick")
      super()
      this.onClick = onClick
      this.onUnClick = onUnClick
      this.setOffset(offset)
      this.enabled = true
   }

   @JvmOverloads
   open fun NGuiButtonBase(offset: Vec2D, onClick: () -> Unit) {
      this(offset, onClick, null, 4, null)
   }

   @JvmOverloads
   open fun NGuiButtonBase(offset: Vec2D) {
      this(offset, null, null, 6, null)
   }

   @JvmOverloads
   open fun NGuiButtonBase() {
      this(null, null, null, 7, null)
   }

   public companion object {
      @JvmStatic
      public final val nop: () -> Unit
   }
}
