package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import kotlin.jvm.internal.PropertyReference1
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KProperty1

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `TileUYK43_CD$liContainer$1` : PropertyReference1 {
   @JvmStatic
   public KProperty1 INSTANCE = TileUYK43_CD$liContainer$1();

   override fun getName(): java.lang.String {
      "missileId"
   }

   override fun getSignature(): java.lang.String {
      "getMissileId()I"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(MissileLaunchingItem.class)
   }

   override fun get(receiver: Any?) {
      MissileId.box-impl(receiver as MissileLaunchingItem.getMissileId())
   }
}
