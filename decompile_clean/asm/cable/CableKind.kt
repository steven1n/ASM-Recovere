package com.gitlab.minecraft_defense_force.asm.cable

public enum class CableKind(meta: Int, info: CableConnectableInfo) {
   White,
   Gray,
   Black;

   public final val meta: Int
   public final val info: CableConnectableInfo

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      SignalKind.Companion.init$ASM__1_7_10_()
   }

   init {
      this.meta = meta
      this.info = info
   }

   public companion object
}
