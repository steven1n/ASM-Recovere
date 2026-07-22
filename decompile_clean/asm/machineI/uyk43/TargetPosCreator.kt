package com.gitlab.minecraft_defense_force.asm.machineI.uyk43

import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.Coefficients
import com.gitlab.minecraft_defense_force.asm.toolStruct.NanBlocker
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.DoubleCompanionObject
import kotlin.jvm.internal.Intrinsics

public class TargetPosCreator private constructor(posX: Double,
   posZ: Double,
   missilePos: Vec3D,
   age: Int,
   nan: NanBlocker,
   coefficientsOfY: Coefficients,
   coefficientsOnXZ: Coefficients?,
   moviesStatus: com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TargetPosCreator.Movies,
   speedXZ: Double
) {
   private final val posX: Double
   private final val posZ: Double
   private final val missilePos: Vec3D
   public final val age: Int
   public final val nan: NanBlocker
   private final val coefficientsOfY: Coefficients
   private final val coefficientsOnXZ: Coefficients?
   private final val moviesStatus: com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TargetPosCreator.Movies
   private final val speedXZ: Double
   @JvmStatic
   public TargetPosCreator.Companion Companion = TargetPosCreator.Companion(null);

   public fun distanceAt(elapsedTime: Int): Vec3D {
      return this.distanceAt((double)elapsedTime)
   }

   public fun distanceAt(elapsedTime: Double): Vec3D {
      var distanceX: Double = 0.0
var distanceY: Double = 0.0
var distanceZ: Double = 0.0
      when (TargetPosCreator$WhenMappings.$EnumSwitchMapping$0[this.moviesStatus.ordinal()]) {
         1 -> {
            distanceX = this.posX - this.missilePos.x
            distanceY = Coefficients.calculate_impl/* $VF was: calculate-impl */(this.coefficientsOfY, elapsedTime + (double)this.age) - this.missilePos.y
            distanceZ = this.posZ - this.missilePos.z
         }
         2 -> {
            distanceX = this.posX + this.speedXZ * elapsedTime - this.missilePos.x
            distanceY = Coefficients.calculate_impl/* $VF was: calculate-impl */(this.coefficientsOfY, elapsedTime + (double)this.age) - this.missilePos.y
            if (this.coefficientsOnXZ == null) {
               Intrinsics.throwNpe()
            }

            distanceZ = Coefficients.calculate_impl/* $VF was: calculate-impl */(this.coefficientsOnXZ, distanceX + this.missilePos.x) - this.missilePos.z
            break
         }
         3 -> {
            distanceZ = this.posZ + this.speedXZ * elapsedTime - this.missilePos.z
            distanceY = Coefficients.calculate_impl/* $VF was: calculate-impl */(this.coefficientsOfY, elapsedTime + (double)this.age) - this.missilePos.y
            if (this.coefficientsOnXZ == null) {
               Intrinsics.throwNpe()
            }

            distanceX = Coefficients.calculate_impl/* $VF was: calculate-impl */(this.coefficientsOnXZ, distanceZ + this.missilePos.z) - this.missilePos.x
            break
         }
         else -> throw NoWhenBranchMatchedException()
      }

      val `$this$nanBlocking$iv`: Vec3D = Vec3D(distanceX, distanceY, distanceZ)
      val `blocker$iv`: NanBlocker = this.nan
      if (!java.lang.Double.isNaN(`$this$nanBlocking$iv`.x)
         && !java.lang.Double.isNaN(`$this$nanBlocking$iv`.y)
         && !java.lang.Double.isNaN(`$this$nanBlocking$iv`.z)) {
         return `$this$nanBlocking$iv`
      } else {
         val var24: java.lang.String = "distance(elapsedTime=$elapsedTime) = $`$this$nanBlocking$iv`"
         val var10002: Thread = Thread.currentThread()
         Intrinsics.checkExpressionValueIsNotNull(var10002, "Thread.currentThread()")
         val var32: StackTraceElement = var10002.getStackTrace()[1]
         Intrinsics.checkExpressionValueIsNotNull(var32, "Thread.currentThread().stackTrace[1]")
         `blocker$iv`.nan(var24, var32)
         return `$this$nanBlocking$iv`
      }
   }

   init {
      this.posX = posX
      this.posZ = posZ
      this.missilePos = missilePos
      this.age = age
      this.nan = nan
      this.coefficientsOfY = coefficientsOfY
      this.coefficientsOnXZ = coefficientsOnXZ
      this.moviesStatus = moviesStatus
      this.speedXZ = speedXZ
   }

   public companion object {
      public operator fun invoke(target: ServerRadarEntityData, worldTime: Long, posX: Double, posZ: Double, missilePos: Vec3D, age: Int, nan: NanBlocker): TargetPosCreator? {
         val var10000: DoubleArray = target.getCoefficientsOfNThDegreeFunctionOfY(2, worldTime, age)
         if (var10000 == null) {
            return null
         } else {
            val xSpeed: Double = target.getXSpeedAverage()
            val zSpeed: Double = target.getZSpeedAverage()
            var coefficientsOnXZ: DoubleArray = null
            var speedXZ: Double = 0.0
            val var25: TargetPosCreator.Movies
            if (xSpeed == 0.0 && zSpeed == 0.0) {
               var25 = TargetPosCreator.Movies.NotMoving
               speedXZ = DoubleCompanionObject.INSTANCE.getNaN()
            } else if (Math.abs(zSpeed)
               < Math.abs(xSpeed)) {
               speedXZ = xSpeed
               coefficientsOnXZ = target.getCoefficientsOfNThDegreeFunctionOfXZ(1)
               var25 = TargetPosCreator.Movies.MoviesX
            } else {
               speedXZ = zSpeed
               coefficientsOnXZ = target.getCoefficientsOfNThDegreeFunctionOfZX(1)
               var25 = TargetPosCreator.Movies.MoviesZ
            }

            return TargetPosCreator(posX, posZ, missilePos, age, nan, var10000, coefficientsOnXZ, var25, speedXZ, null)
         }
      }
   }

   private enum class Movies {
      NotMoving,
      MoviesX,
      MoviesZ;
   }
}
