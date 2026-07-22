package com.gitlab.minecraft_defense_force.asm.machineI.uyk44

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_LINK
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK44DataLINK11$uyk43Port$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK44DataLINK11$uyk43Port$1();

   override fun getName(): java.lang.String {
      "uyk44Port"
   }

   override fun getSignature(): java.lang.String {
      "getUyk44Port()Lcom/gitlab/minecraft_defense_force/asm/cable/SlavePort;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(TileUYK43_LINK.class)
   }

   override fun get(receiver: Any?) {
      receiver as TileUYK43_LINK.getUyk44Port()
   }
}
