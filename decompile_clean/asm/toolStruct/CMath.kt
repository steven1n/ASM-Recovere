@file:JvmName(name = "CMath")

package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.util.Random
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@JvmField
@NotNull
public final val RANDOM: Random = Random()

public const val PI: Double = Math.PI

@JvmField
public final val PI2: Double = Math.PI * 2

@JvmField
public final val PI_2: Double = Math.PI / 2

@JvmField
public final val PI_3: Double = Math.PI / 3

@JvmField
public final val PI_4: Double = Math.PI / 4

@JvmField
public final val RAD_80: Double = Math.toRadians(80.0)

@JvmField
public final val RAD_50: Double = Math.toRadians(50.0)

@JvmField
public final val RAD_47: Double = Math.toRadians(47.0)

@JvmField
public final val RAD_43: Double = Math.toRadians(43.0)

@JvmField
public final val RAD_40: Double = Math.toRadians(40.0)

@JvmField
public final val RAD_0_9: Double = Math.toRadians(0.9)

private const val NUM: Int = 3600
private final val sinMap: DoubleArray

public fun sin(t: Double): Double {
   var tx: Double = t
   var m: Double = 1.0
   if (t > Math.PI) {
      tx = CMath.wrapAngleToPiPiDouble(t)
   }

   if (tx < 0) {
      tx = -tx
      m = -1.0
   }

   return sinMap[(int)Math.round(tx / Math.PI * (double)3600) % 3600] * m
}

public fun cos(t: Double): Double {
   return CMath.sin(t + PI_2)
}

public fun wrapAngleToPiPiDouble(ang: Double): Double {
   var var4: Double = ang % PI2
   if (ang % PI2 >= Math.PI) {
      var4 -= PI2
   }

   if (var4 < -Math.PI) {
      var4 += PI2
   }

   return var4
}

public fun wrapAngleTo360180Double(ang: Double): Double {
   var var4: Double = ang % 360.0
   if (ang % 360.0 > 180) {
      var4 -= 360.0
   }

   if (var4 < -180) {
      var4 += 360.0
   }

   return var4
}

public fun wrapAngleToAngleRange(fromAng: Double, angSpeed: Double, angRange: AngleRange): Double {
   val toAng: Double = fromAng + angSpeed
   if (angRange.contains(fromAng + angSpeed)) {
      return toAng
   } else {
      return if (angRange.getMax()
            < angRange.getMin())
         (
            if (angSpeed < 0)
               angRange.getMax()
               else
               angRange.getMin()
         )
         else
         (
            if (0 < angSpeed)
               angRange.getMax()
               else
               angRange.getMin()
         )
      }
}

public fun doubleInt(d: Double): Int {
   return if (d < (int)d + 0.5) (int)d else (int)d + 1
}

public fun resolveLinearEquation(a: Double, b: Double): Double {
   return -b / a
}

public fun resolveQuadraticEquation(a: Double, b: Double, c: Double): Set<Double> {
   val d: Double = b * b - 4 * a * c
   label16@
   if (b * b - 4 * a * c < 0) {
      return SetsKt.emptySet()
   } else {
      return if (d == 0.0)
         SetsKt.setOf(Double.valueOf(-b / ((double)2 * a)))
         else
         SetsKt.setOf(arrayOf(
               Double.valueOf((-b + Math.sqrt(d)) / ((double)2 * a)),
               Double.valueOf((-b - Math.sqrt(d)) / ((double)2 * a))
            ))
      }
}

fun {
   val sinMap: DoubleArray = DoubleArray(3600)
   var i: Int = 0

   for (var5 in 3600..i) {
      sinMap[i] = Math.sin((double)i / (double)3600 * Math.PI)
   }

   sinMap = sinMap
}
