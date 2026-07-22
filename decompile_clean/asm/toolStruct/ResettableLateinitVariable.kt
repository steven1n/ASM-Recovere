package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.jvm.internal.Intrinsics

public class ResettableLateinitVariable<T> {
   private final var _value: Any? = UNINITIALIZED.INSTANCE

   public fun get(): Any? {
      return (T)(if (Intrinsics.areEqual(this._value, UNINITIALIZED.INSTANCE))
         null
         else
         this._value)
   }

   public fun getOrInit(value: Any): Any {
      if (Intrinsics.areEqual(this._value, UNINITIALIZED.INSTANCE)) {
         this._value = value
      }

      return (T)this._value
   }

   public fun reset() {
      this._value = UNINITIALIZED.INSTANCE
   }
}
