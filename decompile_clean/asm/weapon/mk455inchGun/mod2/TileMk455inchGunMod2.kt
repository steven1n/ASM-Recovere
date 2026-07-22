package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.mod2

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.enums.LauncherType
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase

public class TileMk455inchGunMod2 : TileMk455inchGunBase {
   public open val launcherType: LauncherType = LauncherType.Mk45mod2
   public open val bulletSpeed: Double = 52.58
   public open val gunHeight: Double = 2.81
   public open val thisWeaponType: WeaponType = WeaponType.Mk45mod2

   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockMk455inchGunMod2.INSTANCE, this)
      }

}
