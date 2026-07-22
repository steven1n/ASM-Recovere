package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

public fun MissileType?.toString(): String {
   if (`$this$toString` != null) {
      val var10000: java.lang.String = `$this$toString`.toString()
      if (var10000 != null) {
         return var10000
      }
   }

   return "NONE"
}

public final val memberID: Int
   public final get() {
      return if (`$this$memberID` != null)
         `$this$memberID`.getMemberID()
         else
         0
      }


public final val maxHeight: Double
   public final get() {
      return if (`$this$maxHeight` != null)
         `$this$maxHeight`.getMaxHeight()
         else
         -1.0
      }


public final val minFlightLong: Double
   public final get() {
      return if (`$this$minFlightLong` != null)
         `$this$minFlightLong`.getMinFlightLong()
         else
         -1.0
      }


public final val maxFlightLong: Double
   public final get() {
      return if (`$this$maxFlightLong` != null)
         `$this$maxFlightLong`.getMaxFlightLong()
         else
         -1.0
      }


public fun LaunchableMissileType?.predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {
   return if (`$this$predictedSpeed` != null)
      `$this$predictedSpeed`.predictedSpeed(age, missilePos, targetPos)
      else
      0.0
   }

public fun LaunchableMissileType?.toStringGUI(): String {
   if (`$this$toStringGUI` != null) {
      val var10000: java.lang.String = `$this$toStringGUI`.toStringGUI()
      if (var10000 != null) {
         return var10000
      }
   }

   return MissileTypeKt.toString(`$this$toStringGUI`)
}
