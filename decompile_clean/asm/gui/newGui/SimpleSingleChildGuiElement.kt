package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics

public class SimpleSingleChildGuiElement(size: Vec2D) : SingleChildGuiElement {
   public open var child: GuiElement?
      internal final set

   public open var size: Vec2D
      internal final set

   public override fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {
      return if (this.getBackGroundColor() == -1
            && this.getChild()
               == null)
         null
         else
         super.convertPosFromOutToLocal(pos)
      }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      super()
      this.size = size
   }
}
