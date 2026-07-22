package com.gitlab.minecraft_defense_force.asm.cable

public interface IConnectionIO {
   public abstract fun doIo(connection: MasterPort<*, *>) {
   }

   public abstract fun doIo(connection: SlavePort<*, *>) {
   }

   public abstract fun doIo(connection: InfinitySlavePorts<*, *>) {
   }
}
