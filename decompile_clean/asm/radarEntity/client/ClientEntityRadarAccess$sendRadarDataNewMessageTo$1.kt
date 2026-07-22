package com.gitlab.minecraft_defense_force.asm.radarEntity.client

import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.MutablePropertyReference0
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `ClientEntityRadarAccess$sendRadarDataNewMessageTo$1` : MutablePropertyReference0 {
   fun `ClientEntityRadarAccess$sendRadarDataNewMessageTo$1`(var1: ClientEntityRadarAccess) {
      super(var1)
   }

   override fun getName(): java.lang.String {
      "radarSearchPosition"
   }

   override fun getSignature(): java.lang.String {
      "getRadarSearchPosition()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3I;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(ClientEntityRadarAccess.class)
   }

   override fun get() {
      this.receiver as ClientEntityRadarAccess.getRadarSearchPosition()
   }

   override fun set(value: Any?) {
      this.receiver as ClientEntityRadarAccess.setRadarSearchPosition(value as Vec3I)
   }
}
