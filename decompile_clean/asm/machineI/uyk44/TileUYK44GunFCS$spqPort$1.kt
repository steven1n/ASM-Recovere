package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.machineO.spq_9.TileSPQ9
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK44GunFCS$spqPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK44GunFCS$spqPort$1();

   override fun getName(): java.lang.String {
      "uykPort"
   }

   override fun getSignature(): java.lang.String {
      "getUykPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileSPQ9.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileSPQ9.getUykPort()
   }
}
