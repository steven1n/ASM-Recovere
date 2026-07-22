package com.gitlab.minecraft_defense_force.asm.gui.newGui

import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

public open class GuiElementGroup {
   private final val children: MutableList<GuiElement> = ArrayList() as java.util.List
   private final val childGroups: MutableList<GuiElementGroup> = ArrayList() as java.util.List
   private final val groups: MutableList<GuiElementGroup> = ArrayList() as java.util.List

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

   public fun <T : GuiElement> T.addToGroup(): T {
      this.children.add(`$this$addToGroup`)
      `$this$addToGroup`.setVisible(`$this$addToGroup`.getVisible())
      `$this$addToGroup`.getGroups$ASM__1_7_10_().add(this)
      return (T)`$this$addToGroup`
   }

   public fun <T : GuiElementGroup> T.addToGroup(): T {
      this.childGroups.add(`$this$addToGroup`)
      `$this$addToGroup`.groups.add(this)
      return (T)`$this$addToGroup`
   }
}
