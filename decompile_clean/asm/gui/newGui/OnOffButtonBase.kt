package com.gitlab.minecraft_defense_force.asm.gui.newGui

import com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons.NGuiButtonBase
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.internal.Intrinsics

public abstract class OnOffButtonBase : NGuiButtonBase {
   public final var push: Boolean
      internal set

   protected fun getHoverState(): Int {
      var state: Int = 1
      if (!this.getEnabled()) {
         state = 0
      } else {
         if (this.getHovering()) {
            state = 2
         }

         if (this.push) {
            state += 2
         }
      }

      return state
   }

   @JvmOverloads
   open fun OnOffButtonBase(offset: Vec2D, onClick: () -> Unit) {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      super(offset, onClick, null, 4, null)
   }

   @JvmOverloads
   open fun OnOffButtonBase(offset: Vec2D) {
      this(offset, null, 2, null)
   }

   @JvmOverloads
   open fun OnOffButtonBase() {
      this(null, null, 3, null)
   }
}
