package com.gitlab.minecraft_defense_force.asm.observer

import java.io.Closeable

public interface Observer : Closeable {
   public abstract fun unsubscribe() {
   }

   public override fun close() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun close(`$this`: Observer) {
         `$this`.unsubscribe()
      }
   }
}
