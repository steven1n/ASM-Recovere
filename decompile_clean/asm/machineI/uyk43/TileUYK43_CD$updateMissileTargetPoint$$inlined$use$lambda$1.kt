package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.toolStruct.NanBlocker
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

{ elapsedTime: Int, distance: Vec3D, spd: Double, ignoreFlag: Boolean ->
   Intrinsics.checkParameterIsNotNull(distance, "distance")
   this.$MUI$inlined.timeToCollision = elapsedTime
   val tX: Double = distance.x + this.$missile.field_70165_t
   val tZ: Double = distance.z + this.$missile.field_70161_v
   var tY: Double = distance.y + this.$missile.field_70163_u
   var var14: NanBlocker.Companion = NanBlocker.Companion
   var `blocker$iv`: NanBlocker = this.$nan
   if (java.lang.Double.isNaN(tX)) {
      val var29: java.lang.String = "tX(elapsedTime=$elapsedTime)"
      val var10002: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
      val var58: StackTraceElement = var10002.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var58, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var29, var58)
   }

   var14 = NanBlocker.Companion
   `blocker$iv` = this.$nan
   if (java.lang.Double.isNaN(tZ)) {
      val var56: java.lang.String = "tZ(elapsedTime=$elapsedTime)"
      val var59: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var59, "Thread.currentThread()")
      val var60: StackTraceElement = var59.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var60, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var56, var60)
   }

   var14 = NanBlocker.Companion
   `blocker$iv` = this.$nan
   if (java.lang.Double.isNaN(tY)) {
      val var57: java.lang.String = "tY(elapsedTime=$elapsedTime)"
      val var61: Thread = Thread.currentThread()
      Intrinsics.checkExpressionValueIsNotNull(var61, "Thread.currentThread()")
      val var62: StackTraceElement = var61.getStackTrace()[1]
      Intrinsics.checkExpressionValueIsNotNull(var62, "Thread.currentThread().stackTrace[1]")
      `blocker$iv`.nan(var57, var62)
   }

   if (ignoreFlag || !this.$MUI$inlined.flag) {
      if (this.$MUI$inlined.timeToCollision >= 300) {
         tY += 100.0
      } else if (this.$MUI$inlined.timeToCollision >= 150) {
         tY += 10.0
      } else {
         this.$MUI$inlined.flag = true
      }
   }

   if (tY <= -400) {
      if (this.$MUI$inlined.yLessThanMinus400At == -1L) {
         this.$MUI$inlined.yLessThanMinus400At = this.$worldTime
         TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.")
      } else if (this.$worldTime - this.$MUI$inlined.yLessThanMinus400At >= 100) {
         this.$MUI$inlined.yLessThanMinus400At = this.$worldTime
         if (this.$unregistlistMissiles$inlined == null) {
            this.$missile.explodeAndDeadDestroy()
         } else {
            this.$missile.explodeAndDeadDestroyWithoutUnregister()
            this.$unregistlistMissiles$inlined.add(this.$missile)
         }

         TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400 for long time. So exploded.")
      } else {
         TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=-400. So canceled.")
      }

      return null
   } else {
      if (tY <= 0) {
         TileUYK43_CD.access$getLogger$cp().info(" TargetPoint update. But tY<=0. So Canceled.")
      } else {
         this.$missile.setTargetPos(tX, tY, tZ)
         this.$MUI$inlined.setTargetPos(Vec3D(tX, tY, tZ), this.this$0)
      }

      this.$MUI$inlined.yLessThanMinus400At = -1L
      this.$MUI$inlined.speedAtCollision = spd
      return PosSpeed(tX, tY, tZ, spd)
   }
}