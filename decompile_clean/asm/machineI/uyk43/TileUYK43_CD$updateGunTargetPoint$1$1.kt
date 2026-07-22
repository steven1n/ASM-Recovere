package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.NanBlocker
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

{ elapsedTime: Int, distance: Vec3D, spd: Double ->
   Intrinsics.checkParameterIsNotNull(distance, "distance")
   val tX: Double = distance.x + this.$launchPos.x
   val tZ: Double = distance.z + this.$launchPos.z
   val tY: Double = distance.y + this.$launchPos.y
   var var12: NanBlocker.Companion = NanBlocker.Companion
   var `blocker$iv`: NanBlocker = this.$nan
   if (java.lang.Double.isNaN(tX)) {
      val var29: java.lang.String = "tX(elapsedTime=$elapsedTime)"
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      val var58: StackTraceElement = var10002.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var58, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var29, var58)
   }

   var12 = NanBlocker.Companion
   `blocker$iv` = this.$nan
   if (java.lang.Double.isNaN(tZ)) {
      val var56: java.lang.String = "tZ(elapsedTime=$elapsedTime)"
      val var59: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var59, "Thread.currentThread()")
      val var60: StackTraceElement = var59.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var60, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var56, var60)
   }

   var12 = NanBlocker.Companion
   `blocker$iv` = this.$nan
   if (java.lang.Double.isNaN(tY)) {
      val var57: java.lang.String = "tY(elapsedTime=$elapsedTime)"
      val var61: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var61, "Thread.currentThread()")
      val var62: StackTraceElement = var61.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var62, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var57, var62)
   }

   if (tY <= -400) {
      TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.")
      return null
   } else {
      if (tY <= 0) {
         TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=0. So Canceled.")
      }

      return PosSpeed(tX, tY, tZ, spd) to elapsedTime
   }
}