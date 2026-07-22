package com.gitlab.minecraft_defense_force.asm.enums

public enum class TargetType(memberID: Int) {
   XYZ,
   Entity;

   public final val memberID: Int
   @JvmStatic
   public TargetType.Companion Companion = TargetType.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getType(ordinal: Int): TargetType {
         return if (ordinal == 1) TargetType.Entity else TargetType.XYZ
      }
   }
}
