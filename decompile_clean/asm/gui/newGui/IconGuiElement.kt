package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class IconGuiElement(size: Vec2D, texture: ResourceLocation, uvEnd: Vec2D = uvEndDefault, centered: Boolean = false) : GuiElement {
   public open val size: Vec2D

   public final var texture: ResourceLocation
      internal set

   public final val uvEnd: Vec2D
   public final val centered: Boolean

   protected override fun drawInternal() {
      this.getMinecraft().func_110434_K().func_110577_a(this.texture)
      GL11.glColor3d(1.0, 1.0, 1.0)
      GL11.glBegin(7)
      GL11.glTexCoord2d(0.0, this.uvEnd.y)
      GL11.glVertex2d(0.0, this.getSize()
            .y)
      GL11.glTexCoord2d(this.uvEnd.x, this.uvEnd.y)
      GL11.glVertex2d(this.getSize()
            .x, this.getSize()
            .y)
      GL11.glTexCoord2d(this.uvEnd.x, 0.0)
      GL11.glVertex2d(this.getSize()
            .x, 0.0)
      GL11.glTexCoord2d(0.0, 0.0)
      GL11.glVertex2d(0.0, 0.0)
      GL11.glEnd()
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      Intrinsics.checkParameterIsNotNull(texture, "texture")
      Intrinsics.checkParameterIsNotNull(uvEnd, "uvEnd")
      super()
      this.size = size
      this.texture = texture
      this.uvEnd = uvEnd
      this.centered = centered
      this.setHideDebug(true)
   }

   public constructor(size: Vec2D, texture: ResourceLocation, centered: Boolean = false) : Intrinsics.checkParameterIsNotNull(size, "size") {
      Intrinsics.checkParameterIsNotNull(texture, "texture")
      this(size, texture, uvEndDefault, centered)
   }

   public constructor(size: Vec2D, offset: Vec2D, texture: ResourceLocation, centered: Boolean = false) : Intrinsics.checkParameterIsNotNull(size, "size") {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(texture, "texture")
      this(size, texture, centered)
      this.setOffset(offset)
   }

   public companion object {
      public final val uvEndDefault: Vec2D
   }
}
