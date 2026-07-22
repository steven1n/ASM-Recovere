package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.util.ResourceLocation
import org.lwjgl.opengl.GL11

public class NBackGround(sizeX: Int, sizeY: Int) : GuiElement {
   public open val size: Vec2D
   private final val renderer: EdgeReactRenderer

   protected override fun drawInternal() {
      GL11.glColor3d(1.0, 1.0, 1.0)
      val var10000: EdgeReactRenderer = this.renderer
      val var10001: TextureManager = this.getMinecraft().func_110434_K()
      var10000.draw(var10001)
   }

   init {
      this.size = Vec2D(sizeX, sizeY)
      this.renderer = EdgeReactRenderer(sizeX, sizeY, background, 13)
   }

   public companion object {
      private final val background: ResourceLocation
   }
}
