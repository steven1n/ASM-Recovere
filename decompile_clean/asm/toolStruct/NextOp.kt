package com.gitlab.minecraft_defense_force.asm.toolStruct

import kotlin.jvm.internal.Intrinsics

public enum class NextOp {
   Next,
   Previous;

   public fun has(i: ListIterator<*>): Boolean {
var var10000: Boolean
      when (NextOp$WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
         1 -> var10000 = i.hasNext()
         2 -> var10000 = i.hasPrevious()
         else -> throw NoWhenBranchMatchedException()
      }

      return var10000
   }

   public fun <T> get(i: ListIterator<T>): T {
var var10000: Any
      when (NextOp$WhenMappings.$EnumSwitchMapping$1[this.ordinal()]) {
         1 -> var10000 = i.next()
         2 -> var10000 = i.previous()
         else -> throw NoWhenBranchMatchedException()
      }

      return (T)var10000
   }
}
