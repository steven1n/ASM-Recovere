package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileNavalGun$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileNavalGun$uykPort$1();

   override fun getName(): java.lang.String {
      "gunPort"
   }

   override fun getSignature(): java.lang.String {
      "getGunPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44GunFCS.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44GunFCS.getGunPort()
   }
}
