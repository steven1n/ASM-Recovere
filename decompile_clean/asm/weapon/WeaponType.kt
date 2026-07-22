package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.gui.IColoredText

public enum class WeaponType(memberID: Int, color: Int, guiString: String, guiShortString: String) : IColoredText {
   Oto76mm,
   Oto127mm,
   Mk45mod2,
   Mk45mod4;

   public final val memberID: Int
   public open val color: Int
   public open val guiString: String
   public final val guiShortString: String
   @JvmStatic
   public WeaponType.Companion Companion = WeaponType.Companion(null);

   init {
      this.memberID = memberID
      this.color = color
      this.guiString = guiString
      this.guiShortString = guiShortString
   }

   public companion object {
      public fun getType(ordinal: Byte): WeaponType {
         val var10000: WeaponType = this.getTypeOrNull(ordinal)
         if (var10000 != null) {
            return var10000
         } else {
            throw IllegalArgumentException(
               StringBuilder().append("WeaponType getType Argument is Illegal : ").append(ordinal).toString()
            ) as java.lang.Throwable
         }
      }

      public fun getTypeOrNull(ordinal: Byte): WeaponType? {
         var var10000: WeaponType
         when (ordinal) {
            0 -> var10000 = null
            1 -> var10000 = WeaponType.Oto76mm
            2 -> var10000 = WeaponType.Oto127mm
            3 -> var10000 = WeaponType.Mk45mod2
            4 -> var10000 = WeaponType.Mk45mod4
            else -> throw IllegalArgumentException(
                  StringBuilder().append("WeaponType getType Argument is Illegal : ").append(ordinal).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
