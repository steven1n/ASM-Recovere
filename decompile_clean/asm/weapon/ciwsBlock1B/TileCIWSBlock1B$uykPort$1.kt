package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44CIWS
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileCIWSBlock1B$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileCIWSBlock1B$uykPort$1();

   override fun getName(): java.lang.String {
      "ciwsPort"
   }

   override fun getSignature(): java.lang.String {
      "getCiwsPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44CIWS.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44CIWS.getCiwsPort()
   }
}
