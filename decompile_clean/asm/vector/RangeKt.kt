package com.gitlab.minecraft_defense_force.asm.vector

import kotlin.jvm.internal.Intrinsics

public operator fun Vec3I.rangeTo(vec3I: Vec3I): Vec3IRange {
   return Vec3IRange(`$this$rangeTo`, vec3I)
}
