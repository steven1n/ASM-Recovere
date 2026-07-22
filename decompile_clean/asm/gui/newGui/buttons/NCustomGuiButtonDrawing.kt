package com.gitlab.minecraft_defense_force.asm.gui.newGui.buttons

import com.gitlab.minecraft_defense_force.asm.vector.Vec2D
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics

public class NCustomGuiButtonDrawing @JvmOverloads  public constructor(width: Int,
      height: Int,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      onClick: () -> Unit = NGuiButtonBase.Companion.nop,
      drawer: (NCustomGuiButtonDrawing, Int) -> Unit
   )
   : NGuiButton {
   public final val drawer: (NCustomGuiButtonDrawing, Int) -> Unit

   protected override fun drawInternal() {
      super.drawInternal()
      var textColor: Int = 14737632
      if (this.getTextColour() != 0) {
         textColor = this.getTextColour()
      } else if (!this.getEnabled()) {
         textColor = 10526880
      } else if (this.getHovering()) {
         textColor = 16777120
      }

      this.drawer.invoke(this, Integer.valueOf(textColor))
   }

   init {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      Intrinsics.checkParameterIsNotNull(drawer, "drawer")
      super(width, height, offset, "", onClick)
      this.drawer = drawer
   }

   @JvmOverloads
   fun NCustomGuiButtonDrawing(width: Int, height: Int, offset: Vec2D, drawer: (NCustomGuiButtonDrawing?, Int?) -> Unit) {
      this(width, height, offset, null, drawer, 8, null)
   }

   @JvmOverloads
   fun NCustomGuiButtonDrawing(width: Int, height: Int, drawer: (NCustomGuiButtonDrawing?, Int?) -> Unit) {
      this(width, height, null, null, drawer, 12, null)
   }

   @JvmOverloads
   public constructor(width: Int,
      offset: Vec2D = Vec2D.Companion.ORIGIN,
      onClick: () -> Unit = NGuiButtonBase.Companion.nop,
      drawer: (NCustomGuiButtonDrawing, Int) -> Unit
   ) : Intrinsics.checkParameterIsNotNull(offset, "offset") {
      Intrinsics.checkParameterIsNotNull(onClick, "onClick")
      Intrinsics.checkParameterIsNotNull(drawer, "drawer")
      this(width, 20, offset, onClick, drawer)
   }

   @JvmOverloads
   fun NCustomGuiButtonDrawing(width: Int, offset: Vec2D, drawer: (NCustomGuiButtonDrawing?, Int?) -> Unit) {
      this(width, offset, null, drawer, 4, null)
   }

   @JvmOverloads
   fun NCustomGuiButtonDrawing(width: Int, drawer: (NCustomGuiButtonDrawing?, Int?) -> Unit) {
      this(width, null, null, drawer, 6, null)
   }
}
