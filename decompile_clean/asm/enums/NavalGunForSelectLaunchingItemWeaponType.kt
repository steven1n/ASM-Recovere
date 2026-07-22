package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import kotlin.jvm.internal.Intrinsics

public object NavalGunForSelectLaunchingItemWeaponType : LaunchingItemWeaponType() {
   @JvmStatic
   public NavalGunForSelectLaunchingItemWeaponType INSTANCE = NavalGunForSelectLaunchingItemWeaponType();

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return true
   }

   public open val memberID: Int
      public open get() {
         throw IllegalStateException(
            "serialize not implemented".toString()
         ) as java.lang.Throwable
      }


   public open val guiString: String
      public open get() {
         return "NavalGun"
      }


   public open val color: Int
      public open get() {
         return 0
      }

}
