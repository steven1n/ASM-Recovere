package com.gitlab.minecraft_defense_force.asm.toolStruct


public enum class Link11Mode(debugTypeId: Int) {
   Open,
   Join,
   Single,
   NotConnect;

   public final val debugTypeId: Int
   @JvmStatic
   public Link11Mode.Companion Companion = Link11Mode.Companion(null);

   init {
      this.debugTypeId = debugTypeId
   }

   public companion object {
      public fun getDebugTypeFromInt(modeID: Int): Link11Mode {
         var var10000: Link11Mode
         when (modeID) {
            0 -> throw IllegalStateException(
                  "Link11Mode input 0".toString()
               ) as java.lang.Throwable
            1 -> var10000 = Link11Mode.Open
            2 -> var10000 = Link11Mode.Join
            3 -> var10000 = Link11Mode.Single
            4 -> var10000 = Link11Mode.NotConnect
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Link11Mode getType Argument is Illegal : ").append(modeID).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
