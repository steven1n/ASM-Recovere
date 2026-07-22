package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.gui.IColoredText
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType

public sealed class LaunchingItemWeaponType private constructor() : IColoredText {
   @JvmStatic
   public LaunchingItemWeaponType.Companion Companion = LaunchingItemWeaponType.Companion(null);

   public abstract fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
   }

   public abstract val memberID: Int

   public abstract val guiString: String

   public open val missileType: LaunchableMissileType?
      public open get() {
         return null
      }


   public open val weaponType: WeaponType?
      public open get() {
         return null
      }


   public companion object {
      public fun getType(memberID: Int): LaunchingItemWeaponType? {
         when (memberID / 100) {
            0 -> return null
            1 -> {
               val typex: LaunchableMissileType = LaunchableMissileType.Companion.getTypeOrNull(memberID % 100)
               if (typex != null) {
                  return LaunchingItemWeaponMissile(typex)
               }
            }
            2 -> {
               val type: WeaponType = WeaponType.Companion.getType((byte)(memberID % 100))
               if (type != null) {
                  return LaunchingItemWeapon(type)
               }
            }
            else -> {}
         }

         throw IllegalArgumentException(
            StringBuilder().append("LaunchingItemWeaponType getType Argument is Illegal : ").append(memberID).append('"').toString()
         ) as java.lang.Throwable
      }
   }
}
