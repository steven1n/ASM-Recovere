package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import kotlin.jvm.internal.MutablePropertyReference0
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `ComplexClientRadarEntityData$updateValuesFromERA$1` : MutablePropertyReference0 {
   fun `ComplexClientRadarEntityData$updateValuesFromERA$1`(var1: ComplexClientRadarEntityData) {
      super(var1)
   }

   override fun getName(): java.lang.String {
      "entityList"
   }

   override fun getSignature(): java.lang.String {
      "getEntityList()Ljava/util/Set;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(ComplexClientRadarEntityData.class)
   }

   override fun get() {
      this.receiver as ComplexClientRadarEntityData.getEntityList()
   }

   override fun set(value: Any?) {
      this.receiver as ComplexClientRadarEntityData.setEntityList(value as java.util.Set)
   }
}
