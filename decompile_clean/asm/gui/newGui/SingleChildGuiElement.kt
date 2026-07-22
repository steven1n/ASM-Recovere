package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public abstract class SingleChildGuiElement : GuiElement {
   public final var backGroundColor: Int = -1
      internal set

   protected abstract val child: GuiElement?

   private fun drawBackGround() {
      GL11.glPushMatrix()
      GL11.glDisable(3553)
      GL11.glLineWidth(1.0F)
      GL11.glColor3ub((byte)(this.backGroundColor ushr 16 and 255), (byte)(this.backGroundColor ushr 8 and 255), (byte)(this.backGroundColor ushr 0 and 255))
      GL11.glBegin(7)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glPopMatrix()
   }

   protected override fun drawInternal() {
      if (this.backGroundColor != -1) {
         this.drawBackGround()
      }

      val var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         var10000.draw()
      }
   }

   protected override fun tickInternal(mouseAt: Vec2D?) {
      val var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         var10000.tick(mouseAt)
      }
   }

   protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      val var10000: GuiElement = this.getChild()
      return var10000 != null
         && var10000.mouseMoveAnywhere(mouseAt, movement)
      }

   protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      val var10000: GuiElement = this.getChild()
      return var10000 != null
         && var10000.mouseUpAnywhere(mouseAt, button)
      }

   protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
      val var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         var10000.mouseDown(mouseAt, button)
      }
   }

   protected override fun mouseUpInternal(mouseAt: Vec2D, button: Int) {
      val var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         var10000.mouseUp(mouseAt, button)
      }
   }

   protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {
      var var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         if (!var10000.getHovering()) {
            val movedPos: Vec2D = mouseAt.plus(movement)
            var10000 = this.getChild()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.convertPosFromOutToLocal(movedPos)
               != null) {
               var10000 = this.getChild()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.mouseEnter(movedPos)
            }
         }
      }

      var10000 = this.getChild()
      if (var10000 != null) {
         var10000.mouseMove(mouseAt, movement)
      }

      var10000 = this.getChild()
      if (var10000 != null) {
         if (var10000.getHovering()) {
            val var5: Vec2D = mouseAt.plus(movement)
            var10000 = this.getChild()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.convertPosFromOutToLocal(var5)
               == null) {
               var10000 = this.getChild()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.mouseLeave(mouseAt)
            }
         }
      }
   }

   protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {
      var var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         if (var10000.getHovering()) {
            var10000 = this.getChild()
            if (var10000 != null) {
               var10000.mouseScroll(mouseAt, length)
            }
         }
      }
   }

   protected override fun mouseLeaveInternal(mouseAt: Vec2D) {
      var var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         if (var10000.getHovering()) {
            var10000 = this.getChild()
            if (var10000 != null) {
               var10000.mouseLeave(mouseAt)
            }
         }
      }
   }
}
