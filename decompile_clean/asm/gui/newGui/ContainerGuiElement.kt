package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.opengl.GL11

public abstract class ContainerGuiElement : GuiElement {
   protected final val children: MutableList<GuiElement> = ArrayList() as java.util.List

   public final var backGroundColor: Int = -1
      internal set

   public final var borderColor: Int
      internal set

   public final var borderWidth: Float
      internal set

   private final var hoveringElement: GuiElement?

   protected fun addElement(element: GuiElement) {
      this.children.add(element)
   }

   private fun drawBackGround() {
      GL11.glPushMatrix()
      GL11.glDisable(3553)
      GL11.glLineWidth(1.0F)
      GL11.glColor3ub((byte)(this.backGroundColor ushr 16 and 255), (byte)(this.backGroundColor ushr 8 and 255), (byte)(this.backGroundColor ushr 0 and 255))
      GL11.glBegin(7)
      GL11.glVertex3d(0.0, 0.0, 0.0)
      GL11.glVertex3d(0.0, this.getSize()
            .y, 0.0)
      GL11.glVertex3d(this.getSize()
            .x, this.getSize()
            .y, 0.0)
      GL11.glVertex3d(this.getSize()
            .x, 0.0, 0.0)
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glPopMatrix()
   }

   private fun drawBorder() {
      GL11.glPushMatrix()
      GL11.glDisable(3553)
      GL11.glLineWidth(this.borderWidth
            * (float)GuiElement.Companion.getGuiScale())
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.borderColor)
      GL11.glBegin(2)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glPopMatrix()
   }

   protected override fun drawInternal() {
      if (this.backGroundColor != -1) {
         this.drawBackGround()
      }

      if (this.borderWidth != 0.0F) {
         this.drawBorder()
      }

      val var2: java.util.Iterator = this.children.iterator()

      while (var2.hasNext()) {
         var2.next() as GuiElement.draw()
      }
   }

   protected override fun tickInternal(mouseAt: Vec2D?) {
      val var3: java.util.Iterator = this.children.iterator()

      while (var3.hasNext()) {
         var3.next() as GuiElement.tick(mouseAt)
      }
   }

   protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.children
      var var10000: Boolean
      if (this.children is java.util.Collection
         && this.children.isEmpty()) {
         var10000 = false
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false
               break
            }

            if (var5.next() as GuiElement.mouseUpAnywhere(mouseAt, button)) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.children
      var var10000: Boolean
      if (this.children is java.util.Collection
         && this.children.isEmpty()) {
         var10000 = false
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false
               break
            }

            if (var5.next() as GuiElement.mouseMoveAnywhere(mouseAt, movement)) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }

   protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
      if (this.hoveringElement != null) {
         this.hoveringElement.mouseDown(mouseAt, button)
      }
   }

   protected override fun mouseUpInternal(mouseAt: Vec2D, button: Int) {
      if (this.hoveringElement != null) {
         this.hoveringElement.mouseUp(mouseAt, button)
      }
   }

   protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {
      var willEnter: GuiElement = null as GuiElement
      val var5: java.util.Iterator = CollectionsKt.asReversedMutable(this.children).iterator()

      while (var5.hasNext()) {
         val child: GuiElement = var5.next() as GuiElement
         val movedPos: Vec2D = mouseAt.plus(movement)
         if (child.convertPosFromOutToLocal(movedPos)
            != null) {
            if (this.hoveringElement != child) {
               if (this.hoveringElement != null) {
                  this.hoveringElement.mouseLeave(mouseAt)
               }

               child.mouseEnter(movedPos)
               willEnter = child
               this.hoveringElement = null as GuiElement
            }
            break
         }
      }

      if (this.hoveringElement != null) {
         val var14: GuiElement = this.hoveringElement
         if (this.hoveringElement.convertPosFromOutToLocal(mouseAt.plus(movement))
            == null) {
            var14.mouseLeave(mouseAt)
            this.hoveringElement = null as GuiElement
         }
      }

      if (this.hoveringElement != null) {
         this.hoveringElement.mouseMove(mouseAt, movement)
      }

      if (willEnter != null) {
         this.hoveringElement = willEnter
      }
   }

   protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {
      if (this.hoveringElement != null) {
         this.hoveringElement.mouseScroll(mouseAt, length)
      }
   }

   protected override fun mouseLeaveInternal(mouseAt: Vec2D) {
      if (this.hoveringElement != null) {
         this.hoveringElement.mouseLeave(mouseAt)
      }

      this.hoveringElement = null as GuiElement
   }
}
