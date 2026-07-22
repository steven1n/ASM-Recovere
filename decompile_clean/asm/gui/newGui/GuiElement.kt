package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.toolStruct.GLTool
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.UnicodeFontRenderer
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.FontRenderer
import org.lwjgl.opengl.GL11

@GuiDSLSystem
public abstract class GuiElement {
   public final var offset: Vec2D = Vec2D(0.0, 0.0)
      internal set

   public final var visible: Boolean = true
      public final get() {
         if (this.visible) {
            val `$this$all$iv`: java.lang.Iterable = this.groups
            var var10000: Boolean
            if (this.groups is java.util.Collection
               && this.groups.isEmpty()) {
               var10000 = true
            } else {
               val var3: java.util.Iterator = `$this$all$iv`.iterator()

               while (true) {
                  if (!var3.hasNext()) {
                     var10000 = true
                     break
                  }

                  if (!var3.next() as GuiElementGroup.getVisible()) {
                     var10000 = false
                     break
                  }
               }
            }

            if (var10000) {
               return true
            }
         }

         return false
      }

      internal set

   public final var hovering: Boolean
      private set

   protected final var hideDebug: Boolean
      internal set

   protected final var fontRenderer: FontRenderer = CommonVars.INSTANCE.unicodeFontRenderer as FontRenderer
      internal set

   internal final val groups: MutableList<GuiElementGroup> = ArrayList() as java.util.List
   @JvmStatic
   private int guiScale = 1;
   @JvmStatic
   public GuiElement.Companion Companion = GuiElement.Companion(null);

   public abstract val size: Vec2D

   protected final val minecraft: Minecraft
      protected final get() {
         val var10000: Minecraft = Minecraft.func_71410_x()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000
      }


   public fun draw() {
      if (this.getVisible()) {
         GL11.glPushMatrix()
         GL11.glTranslated(this.offset.x, this.offset.y, 0.0)
         this.drawInternal()
         GL11.glPopMatrix()
      }

      if (ASMDebug.INSTANCE.getDebugNewGuiEnabled() && !this.hideDebug) {
         this.drawDebug(this.getVisible())
      }
   }

   private fun drawDebug(visiable: Boolean) {
      val var10000: java.lang.String = this.getClass().getName()
      val debugColor: Int = StringsKt.substringAfterLast$default(var10000, '.', null, 2, null).hashCode() and 4095
      val red: Int = debugColor ushr 6 and 63
      val blue: Int = debugColor and 63
      val alpha: Int = if (visiable) 255 else 127
      val fontRenderer: UnicodeFontRenderer = CommonVars.INSTANCE.getUnicodeFontRenderer()
      GL11.glPushMatrix()
      GL11.glEnable(3042)
      GL11.glTranslated(this.offset.x, this.offset.y, 100.0)
      GL11.glDisable(3553)
      GL11.glLineWidth(1.0F)
      GL11.glColor4ub((byte)red, (byte)255, (byte)blue, (byte)alpha)
      GL11.glBegin(2)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      val var8: FontRenderer = fontRenderer
      val var10001: java.lang.String = this.getClass().getName()
      KotlinUtil.drawString$default(var8, StringsKt.replace$default(StringsKt.replace$default(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(var10001, '.', null, 2, null), '$', null, 2, null), "GuiElement", "", false, 4, null), "NCustomGuiButton", "Button", false, 4, null), 2.5, 1.5, alpha shl 24 or red shl 16 or 255 shl 8 or blue, false, 16, null)
      GL11.glPopMatrix()
   }

   protected abstract fun drawInternal() {
   }

   public open fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {
      label22@
      if (!this.getVisible()) {
         return null
      } else {
         val posInThis: Vec2D = pos.minus(this.offset)
         return if (posInThis.x >= 0.0
               && posInThis.x
                  <= this.getSize()
                     .x
               && posInThis.y >= 0.0
               && posInThis.y
                  <= this.getSize()
                     .y)
            posInThis
            else
            null
         }
   }

   public inline fun mouseEvent(pos: Vec2D, block: (Vec2D) -> Unit) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(pos)
      if (var10000 != null) {
         block.invoke(var10000)
      }
   }

   public fun tick(mouseAt: Vec2D?) {
      this.tickInternal(if (mouseAt == null)
            null
            else
            (
               if (!this.getVisible())
                  null
                  else
                  this.convertPosFromOutToLocal(mouseAt)
            ))
   }

   protected open fun tickInternal(mouseAt: Vec2D?) {
   }

   private inline fun mouseAnywhereEvent(pos: Vec2D, block: (Vec2D) -> Boolean): Boolean {
      return this.getVisible()
         && block.invoke(pos.minus(this.getOffset())) as java.lang.Boolean.booleanValue()
      }

   public fun mouseUpAnywhere(mouseAt: Vec2D, button: Int): Boolean {
      return this.getVisible()
         && this.mouseUpAnywhereInternal(mouseAt.minus(this.getOffset()), button)
      }

   protected open fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      return false
   }

   public fun mouseMoveAnywhere(mouseAt: Vec2D, movement: Vec2D): Boolean {
      return this.getVisible()
         && this.mouseMoveAnywhereInternal(mouseAt.minus(this.getOffset()), movement)
      }

   protected open fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      return false
   }

   public fun mouseDown(mouseAt: Vec2D, button: Int) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(mouseAt)
      if (var10000 != null) {
         this.mouseDownInternal(var10000, button)
      }
   }

   protected open fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
   }

   public fun mouseUp(mouseAt: Vec2D, button: Int) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(mouseAt)
      if (var10000 != null) {
         this.mouseUpInternal(var10000, button)
      }
   }

   protected open fun mouseUpInternal(mouseAt: Vec2D, button: Int) {
   }

   public fun mouseMove(mouseAt: Vec2D, movement: Vec2D) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(mouseAt)
      if (var10000 != null) {
         this.mouseMoveInternal(var10000, movement)
      }
   }

   protected open fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {
   }

   public fun mouseScroll(mouseAt: Vec2D, length: Double) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(mouseAt)
      if (var10000 != null) {
         this.mouseScrollInternal(var10000, length)
      }
   }

   protected open fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {
   }

   public fun mouseEnter(mouseAt: Vec2D) {
      val var10000: Vec2D = this.convertPosFromOutToLocal(mouseAt)
      if (var10000 != null) {
         this.hovering = true
         this.mouseEnterInternal(var10000)
      }
   }

   protected open fun mouseEnterInternal(mouseAt: Vec2D) {
   }

   public fun mouseLeave(mouseAt: Vec2D) {
      this.hovering = false
      this.mouseLeaveInternal(mouseAt.minus(this.offset))
   }

   protected open fun mouseLeaveInternal(mouseAt: Vec2D) {
   }

   public companion object {
      public final var guiScale: Int
         internal final set(<set-?>) {
            GuiElement.access$setGuiScale$cp(var1)
         }

   }
}
