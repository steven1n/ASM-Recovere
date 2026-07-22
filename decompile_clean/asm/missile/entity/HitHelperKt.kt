package com.gitlab.minecraft_defense_force.asm.missile.entity

import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

public fun checkHit(missilePos: Vec3D, missileMotion: Vec3D, targetPos: Vec3D, targetMotion: Vec3D): HitResult? {
   val vA: Vec3D = if (missileMotion.getNormPow2() == 0.0)
      Vec3D(0, 0, 0)
      else
      missileMotion.normalized()
      val vB: Vec3D = if (targetMotion.getNormPow2() == 0.0)
      Vec3D(0, 0, 0)
      else
      targetMotion.normalized()
      val pApB: Vec3D = targetPos.minus(missilePos)
   val pApBvA: Double = pApB.dot(vA)
   val pApBvB: Double = pApB.dot(vB)
   val vAvB: Double = vA.dot(vB)
   val s: Double = (pApBvA - pApBvB * vAvB) / (1 - vAvB * vAvB)
   val t: Double = (pApBvA * vAvB - pApBvB) / (1 - vAvB * vAvB)
   if (!KotlinUtil.expand(RangesKt.rangeTo(0.0, missileMotion.getNorm()), 10.0).contains(Double.valueOf(s))) {
      return null
   } else {
      val hitA: Vec3D = missilePos.plus(vA.times(s))
      val hitB: Vec3D = targetPos.plus(vB.times(t))
      var distance: Double = hitA.minus(hitB).getNorm()
      if (t < 0) {
         distance = Math.max(distance, -t)
      }

      if (t > targetMotion.getNorm()) {
         distance = Math.max(distance, t - targetMotion.getNorm())
      }

      return if (distance > 10) null else HitResult(hitB, hitA, distance)
   }
}
