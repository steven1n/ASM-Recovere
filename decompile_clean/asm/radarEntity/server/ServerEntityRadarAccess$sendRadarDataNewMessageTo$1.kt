package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.internal.MutablePropertyReference0
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `ServerEntityRadarAccess$sendRadarDataNewMessageTo$1` : MutablePropertyReference0 {
   fun `ServerEntityRadarAccess$sendRadarDataNewMessageTo$1`(var1: ServerEntityRadarAccess) {
      super(var1)
   }

   override fun getName(): java.lang.String {
      "radarSearchPosition"
   }

   override fun getSignature(): java.lang.String {
      "getRadarSearchPosition()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3I;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(ServerEntityRadarAccess.class)
   }

   override fun get() {
      this.receiver as ServerEntityRadarAccess.getRadarSearchPosition()
   }

   override fun set(value: Any?) {
      this.receiver as ServerEntityRadarAccess.setRadarSearchPosition(value as Vec3I)
   }
}
