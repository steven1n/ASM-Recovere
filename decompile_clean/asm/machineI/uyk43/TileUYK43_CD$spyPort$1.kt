package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK43_CD$spyPort$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK43_CD$spyPort$1();

   override fun getName(): java.lang.String {
      "cdPort"
   }

   override fun getSignature(): java.lang.String {
      "getCdPort()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK43_SPY1D.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK43_SPY1D.getCdPort()
   }
}
