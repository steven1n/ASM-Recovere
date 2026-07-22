package com.gitlab.minecraft_defense_force.asm.observer

import kotlin.jvm.internal.Intrinsics

public interface Observable<T> {
   public abstract fun subscribe(block: (Any) -> Unit): Observer {
   }

   public open operator fun invoke(block: (Any) -> Unit): Observer {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun <T> invoke(`$this`: Observable<T>, block: (T?) -> Unit): Observer {
         `$this`.subscribe(block)
      }
   }
}
