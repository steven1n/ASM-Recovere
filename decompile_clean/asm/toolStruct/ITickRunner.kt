package com.gitlab.minecraft_defense_force.asm.toolStruct

public interface ITickRunner {
   public abstract fun doTick(): Boolean {
   }

   public abstract suspend fun yield() {
   }
}
