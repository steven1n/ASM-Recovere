package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.ArrayList
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

@SideOnly(Side.CLIENT)
public object ToastAlert {
   private final val toastItemList: CopyOnWriteArrayList<ToastItem> = CopyOnWriteArrayList()
   @JvmStatic
   public ToastAlert INSTANCE = ToastAlert();

   public fun timeUpdate() {
      val var2: java.util.Iterator = toastItemList.iterator()

      while (var2.hasNext()) {
         val TI: ToastItem = var2.next() as ToastItem
         if (TI.getViewTime() <= 0) {
            toastItemList.remove(TI)
         }
      }
   }

   public fun addToast(type: TemplateToasts) {
      this.addToast(type.getBodyGenerator().invoke() as ToastItem)
   }

   public fun addToast(TI: ToastItem) {
      this.clearTiMode(TI.getGuiMode())
      toastItemList.add(TI)
   }

   public fun clearTiMode(mode: GuiId) {
      val var3: java.util.Iterator = toastItemList.iterator()

      while (var3.hasNext()) {
         val TI: ToastItem = var3.next() as ToastItem
         if (mode === GuiId.Any
            || TI.getGuiMode() === mode
            )
          {
            toastItemList.remove(TI)
         }
      }
   }

   public fun getAllToasts(guiModes: Set<GuiId>): List<ToastItem> {
      val `$this$filterTo$iv$iv`: java.lang.Iterable = toastItemList
      val `destination$iv$iv`: java.util.Collection = ArrayList()
      val var7: java.util.Iterator = `$this$filterTo$iv$iv`.iterator()

      while (var7.hasNext()) {
         val `element$iv$iv`: Any = var7.next()
         if (`element$iv$iv` as ToastItem.getGuiMode() === GuiId.Any
            || guiModes.contains(`element$iv$iv` as ToastItem.getGuiMode())) {
            `destination$iv$iv`.add(`element$iv$iv`)
         }
      }

      return `destination$iv$iv` as MutableList<ToastItem>
   }
}
