package com.gitlab.minecraft_defense_force.asm.radarEntity

public enum class TargetKind(memberID: Int) {
   Planes,
   Surface,
   Submarine;

   public final val memberID: Int
   @JvmStatic
   public TargetKind.Companion Companion = TargetKind.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getByYPos(yPos: Double): TargetKind {
         return if (yPos > 70) TargetKind.Planes else (if (yPos >= 60) TargetKind.Surface else TargetKind.Submarine)
      }

      public fun getFromId(memberID: Int): TargetKind {
         var var10000: TargetKind
         when (memberID) {
            2 -> var10000 = TargetKind.Planes
            3 -> var10000 = TargetKind.Surface
            4 -> throw IllegalArgumentException("invalid memberID") as java.lang.Throwable
            5 -> var10000 = TargetKind.Submarine
            else -> throw IllegalArgumentException("invalid memberID") as java.lang.Throwable
         }

         return var10000
      }
   }
}
