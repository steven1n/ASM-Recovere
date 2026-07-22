package com.gitlab.minecraft_defense_force.asm.radarEntity

public enum class Ally(memberID: Int) {
   Friend,
   Neutral,
   Enemy,
   Unknown;

   public final val memberID: Int
   @JvmStatic
   public Ally.Companion Companion = Ally.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getFFFromInt(ordinal: Int): Ally? {
         when (ordinal) {
            -2 -> return null
            -1 -> return Ally.Enemy
            0 -> return Ally.Unknown
            1 -> return Ally.Neutral
            2 -> return Ally.Friend
            else -> return Ally.Unknown
         }
      }
   }
}
