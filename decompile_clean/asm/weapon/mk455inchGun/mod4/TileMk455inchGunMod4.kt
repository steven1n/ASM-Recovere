package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod4

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase

public class TileMk455inchGunMod4 : TileMk455inchGunBase {
   public open val launcherType: LauncherType = LauncherType.Mk45mod4
   public open val bulletSpeed: Double = 38.1
   public open val gunHeight: Double = 2.32
   public open val thisWeaponType: WeaponType = WeaponType.Mk45mod4

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockMk455inchGunMod4.INSTANCE, this)
      }

}
