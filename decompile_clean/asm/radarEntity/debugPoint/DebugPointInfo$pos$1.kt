package com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.MutablePropertyReference0
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KDeclarationContainer

// $VF: Class flags could not be determined
@JvmSynthetic
internal class `DebugPointInfo$pos$1` : MutablePropertyReference0 {
   fun `DebugPointInfo$pos$1`(var1: DebugPointInfo) {
      super(var1)
   }

   override fun getName(): java.lang.String {
      "_pos"
   }

   override fun getSignature(): java.lang.String {
      "get_pos()Lcom/gitlab/minecraft_defense_force/asm/vector/Vec3D;"
   }

   override fun getOwner(): KDeclarationContainer {
      Reflection.getOrCreateKotlinClass(DebugPointInfo.class)
   }

   override fun get() {
      DebugPointInfo.access$get_pos$p(this.receiver as DebugPointInfo)
   }

   override fun set(value: Any?) {
      DebugPointInfo.access$set_pos$p(this.receiver as DebugPointInfo, value as Vec3D)
   }
}
