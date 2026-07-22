package com.gitlab.minecraft_defense_force.asm.weapon.vls

public enum class CellMissileStatus(memberID: Int) {
   NONE,
   Lunch,
   Lunched,
   STARE,
   Explode;

   public final val memberID: Int
   @JvmStatic
   public CellMissileStatus.Companion Companion = CellMissileStatus.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun newCellMissileStatus(size: Int): Array<CellMissileStatus> {
         val var2: Array<CellMissileStatus> = arrayOfNulls(size)

         repeat(size) { var3 ->
            var2[var3] = CellMissileStatus.NONE
         }

         return var2
      }
   }
}
