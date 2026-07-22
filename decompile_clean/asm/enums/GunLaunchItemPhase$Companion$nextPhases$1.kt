package com.gitlab.minecraft_defense_force.asm.enums

import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `GunLaunchItemPhase$Companion$nextPhases$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = GunLaunchItemPhase$Companion$nextPhases$1();

   override fun getName(): java.lang.String {
      "nextPhases"
   }

   override fun getSignature(): java.lang.String {
      "getNextPhases()Ljava/util/Set;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(GunLaunchItemPhase.class)
   }

   override fun get(receiver: Any?) {
      receiver as GunLaunchItemPhase.getNextPhases()
   }
}
