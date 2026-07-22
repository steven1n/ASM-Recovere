package com.gitlab.minecraft_defense_force.asm.enums


public enum class ActsMode(memberID: Int) {
   Normal,
   ACTS;

   public final val memberID: Int
   @JvmStatic
   public ActsMode.Companion Companion = ActsMode.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getModeFromID(id: Int): ActsMode {
         var var10000: ActsMode
         when (id) {
            1 -> var10000 = ActsMode.Normal
            2 -> var10000 = ActsMode.ACTS
            else -> throw IllegalArgumentException(
                  StringBuilder().append("ActsMode getType Argument is Illegal : ").append(id).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
