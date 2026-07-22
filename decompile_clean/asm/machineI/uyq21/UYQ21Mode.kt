package com.gitlab.minecraft_defense_force.asm.machineI.uyq21


public enum class UYQ21Mode(id: Int) {
   Missile,
   Gun;

   public final val id: Int
   @JvmStatic
   public UYQ21Mode.Companion Companion = UYQ21Mode.Companion(null);

   init {
      this.id = id
   }

   public companion object {
      public fun fromId(id: Int): UYQ21Mode? {
         var var10000: UYQ21Mode
         when (id) {
            0 -> var10000 = null
            1 -> var10000 = UYQ21Mode.Missile
            2 -> var10000 = UYQ21Mode.Gun
            else -> throw IllegalArgumentException(
                  StringBuilder().append(id).append(" is not valid UYK21 mode").toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
