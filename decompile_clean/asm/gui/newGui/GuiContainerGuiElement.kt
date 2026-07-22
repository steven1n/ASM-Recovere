package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.ScaledResolution
import net.minecraft.client.gui.inventory.GuiContainer
import net.minecraft.inventory.Container
import org.lwjgl.input.Mouse
import org.lwjgl.opengl.GL11

public abstract class GuiContainerGuiElement : GuiContainer {
   protected final val controllers: MutableList<GuiController?>
   private final var offset: Vec2D
   private final var prevMouse: Vec2D
   private final var eventButton: Int
   private final var lastMouseEvent: Long
   private final var clickCnt: Int

   protected abstract val containerImpl: GuiElement

   open fun func_146280_a(mc: Minecraft?, width: Int, height: Int) {
      this.offset = Vec2D(width / 2, height / 2).minus(this.getContainerImpl().getSize().div(2.0))
      super.func_146280_a(mc, width, height)
   }

   open fun func_73866_w_() {
      this.field_147000_g = (int)this.getContainerImpl().getSize()
         .y
      this.field_146999_f = (int)this.getContainerImpl().getSize()
         .x
      GuiElement.Companion.setGuiScale$ASM__1_7_10_(ScaledResolution(this.field_146297_k, this.field_146297_k.field_71443_c, this.field_146297_k.field_71440_d).func_78325_e())
      super.func_73866_w_()
   }

   private fun getMousePos(): Vec2D {
      val mc: Minecraft = Minecraft.func_71410_x()
      return Vec2D(
            (double)Mouse.getX()
               * (double)this.field_146294_l
               / (double)mc.field_71443_c,
            (double)this.field_146295_m
               - (double)Mouse.getY()
                  * (double)this.field_146295_m
                  / (double)mc.field_71440_d
               - (double)1
         ).minus(this.offset)
   }

   open fun func_73876_c() {
      val wheel: Int = Mouse.getDWheel()
      if (wheel != 0) {
         this.getContainerImpl().mouseScroll(this.prevMouse, (double)wheel)
      }

      this.tick()
      val var3: java.util.Iterator = this.controllers.iterator()

      while (var3.hasNext()) {
         val controller: GuiController = var3.next() as GuiController
         if (controller != null) {
            controller.tick()
         }
      }

      this.getContainerImpl().tick(this.prevMouse)
      super.func_73876_c()
   }

   protected open fun tick() {
   }

   open fun func_146274_d() {
      val pos: Vec2D = this.getMousePos()
      val button: Int = Mouse.getEventButton()
      this.handleInputVanilla(pos, button)
      if (Mouse.getEventButtonState()) {
         this.getContainerImpl().mouseDown(pos, button)
      } else if (button == -1) {
         if (!this.getContainerImpl().getHovering()
            && this.getContainerImpl().convertPosFromOutToLocal(pos)
               != null) {
            this.getContainerImpl().mouseEnter(pos)
         }

         if (!this.getContainerImpl().mouseMoveAnywhere(this.prevMouse, pos.minus(this.prevMouse))) {
            this.getContainerImpl().mouseMove(this.prevMouse, pos.minus(this.prevMouse))
         }

         if (this.getContainerImpl().getHovering()
            && this.getContainerImpl().convertPosFromOutToLocal(pos)
               == null) {
            this.getContainerImpl().mouseLeave(this.prevMouse)
         }

         this.prevMouse = pos
      } else if (!this.getContainerImpl().mouseUpAnywhere(this.prevMouse, button)) {
         this.getContainerImpl().mouseUp(this.prevMouse, button)
      }
   }

   private fun handleInputVanilla(posIn: Vec2D, button: Int) {
      val pos: Vec2D = posIn.plus(this.offset)
      if (Mouse.getEventButtonState()) {
         if (this.field_146297_k.field_71474_y.field_85185_A && this.clickCnt++ > 0) {
            return
         }

         this.eventButton = button
         this.lastMouseEvent = Minecraft.func_71386_F()
         this.func_73864_a((int)pos.x, (int)pos.y, this.eventButton)
      } else if (button != -1) {
         if (this.field_146297_k.field_71474_y.field_85185_A) {
            this.clickCnt += -1
            if (this.clickCnt > 0) {
               return
            }
         }

         this.eventButton = -1
         this.func_146286_b((int)pos.x, (int)pos.y, button)
      } else if (this.eventButton != -1 && this.lastMouseEvent > 0L) {
         this.func_146273_a((int)pos.x, (int)pos.y, this.eventButton, Minecraft.func_71386_F() - this.lastMouseEvent)
      }
   }

   open fun func_146976_a(p_146976_1_: Float, p_146976_2_: Int, p_146976_3_: Int) {
      GL11.glPushMatrix()
      GL11.glTranslated(this.offset.x, this.offset.y, 0.0)
      this.getContainerImpl().draw()
      GL11.glPopMatrix()
   }

   open fun GuiContainerGuiElement(container: Container) {
      Intrinsics.checkParameterIsNotNull(container, "container")
      super(container)
      this.controllers = ArrayList<>()
      this.offset = Vec2D.Companion.ORIGIN
      this.prevMouse = this.getMousePos()
   }
}
