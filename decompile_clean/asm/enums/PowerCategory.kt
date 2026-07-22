package com.gitlab.minecraft_defense_force.asm.enums


public enum class PowerCategory(memberID: Int) {
   Radar,
   Network,
   WeaponMissile,
   WeaponGun,
   Gui;

   public final val memberID: Int
   @JvmStatic
   public PowerCategory.Companion Companion = PowerCategory.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getType(ordinal: Byte): PowerCategory {
         var var10000: PowerCategory
         when (ordinal) {
            0 -> var10000 = PowerCategory.Radar
            1 -> var10000 = PowerCategory.Network
            2 -> var10000 = PowerCategory.WeaponMissile
            3 -> var10000 = PowerCategory.WeaponGun
            4 -> var10000 = PowerCategory.Gui
            else -> throw IllegalArgumentException(
                  StringBuilder().append("PowerCategory getType Argument is Illegal : ").append(ordinal).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
