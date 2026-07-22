package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK44GunFCS$ControllerPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK44GunFCS$ControllerPort$1();

   override fun getName(): java.lang.String {
      "uyk44GunPorts"
   }

   override fun getSignature(): java.lang.String {
      "getUyk44GunPorts()Lkotlin/sequences/Sequence;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(IGunController.class)
   }

   override fun get(receiver: Any?) {
      receiver as IGunController.getUyk44GunPorts()
   }
}
