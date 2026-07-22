package com.gitlab.minecraft_defense_force.asm.machineO.spg62

import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44MissileFCS
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileSPG62$uykPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileSPG62$uykPort$1();

   override fun getName(): java.lang.String {
      "spgPort"
   }

   override fun getSignature(): java.lang.String {
      "getSpgPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK44MissileFCS.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK44MissileFCS.getSpgPort()
   }
}
