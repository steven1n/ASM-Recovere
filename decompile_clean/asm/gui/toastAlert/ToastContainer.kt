package com.gitlab.minecraft_defense_force.asm.gui.toastAlert

import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.gui.newGui.ContainerGuiElement
import com.gitlab.minecraft_defense_force.asm.gui.newGui.GuiElement
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics

public class ToastContainer(size: Vec2D, guiModes: Set<GuiId>) : ContainerGuiElement {
   public open val size: Vec2D
   public final val guiModes: Set<GuiId>

   public override fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {
      return null
   }

   internal fun addToast(toastItem: ToastItem) {
      this.getChildren().add(toastItem)
   }

   protected override fun tickInternal(mouseAt: Vec2D?) {
      super.tickInternal(mouseAt)
      this.getChildren().clear()
      this.getChildren().addAll(ToastAlert.INSTANCE.getAllToasts(this.guiModes))
      this.getChildren().removeIf({ it ->
            it as ToastItem.getViewTime() == 0
         })
      var yOffset: Double = this.getSize()
         .y
      val var5: java.util.Iterator = this.getChildren().iterator()

      while (var5.hasNext()) {
         val child: GuiElement = var5.next() as GuiElement
         yOffset = yOffset
            - 10.0
            - child.getSize()
               .y
            child.setOffset(Vec2D(
               this.getSize()
                        .x
                     / (double)2
                  - child.getSize()
                        .x
                     / (double)2,
               yOffset
            ))
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      Intrinsics.checkParameterIsNotNull(guiModes, "guiModes")
      super()
      this.size = size
      this.guiModes = guiModes
   }

   public constructor(size: Vec2D, vararg guiModes: GuiId) : Intrinsics.checkParameterIsNotNull(size, "size") {
      Intrinsics.checkParameterIsNotNull(guiModes, "guiModes")
      this(size, ArraysKt.toSet(guiModes))
   }

   public companion object {
      private const val margin: Double = 10.0
   }
}
