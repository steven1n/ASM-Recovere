package com.gitlab.minecraft_defense_force.asm.weapon.vls

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileVLS
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileVLS$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileVLS$uykPort$1();

   override fun getName(): java.lang.String {
      "vlsPort"
   }

   override fun getSignature(): java.lang.String {
      "getVlsPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44MissileVLS.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44MissileVLS.getVlsPort()
   }
}
