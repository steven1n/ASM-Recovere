package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics

public class SimpleContainerGuiElement(size: Vec2D) : ContainerGuiElement {
   public open var size: Vec2D
      internal final set

   public operator fun <T : GuiElement> T.unaryPlus(): T {
      this.addElement(`$this$unaryPlus`)
      return (T)`$this$unaryPlus`
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      super()
      this.size = size
   }
}
