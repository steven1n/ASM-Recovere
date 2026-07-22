package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `GunLIController$container$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = GunLIController$container$1();

   override fun getName(): java.lang.String {
      "gunLIId"
   }

   override fun getSignature(): java.lang.String {
      "getGunLIId()I"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(GunLaunchingItem.class)
   }

   override fun get(receiver: Any?) {
      GunLIId.box-impl(receiver as GunLaunchingItem.getGunLIId())
   }
}
