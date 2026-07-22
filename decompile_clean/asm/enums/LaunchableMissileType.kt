package com.gitlab.minecraft_defense_force.asm.enums

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

public sealed class LaunchableMissileType private constructor(name: String,
   memberID: Int,
   maxHeight: Double = -1.0,
   minHeight: Double = 0.0,
   minFlightLong: Double = -1.0,
   maxFlightLong: Double = -1.0,
   effectiveRange: ClosedFloatingPointRange<Double> = RangesKt.rangeTo(1.0, -1.0),
   interceptionStartRadius: Double = 0.0,
   interceptionStartRadiusOnBMD: Double = interceptionStartRadius,
   destroySPD: Double = -1.0,
   launchCoolTimeModule: Int = 20,
   launchCoolTimeVLS: Int = 10
) : MissileType(name, memberID) {
   private final val interceptionStartRadiusPow2: Double
   private final val interceptionStartRadiusOnBMDPow2: Double
   public final val effectiveRangePow2: ClosedFloatingPointRange<Double>
   public final val maxHeight: Double
   public final val minHeight: Double
   public final val minFlightLong: Double
   public final val maxFlightLong: Double
   public final val effectiveRange: ClosedFloatingPointRange<Double>
   public final val interceptionStartRadius: Double
   public final val interceptionStartRadiusOnBMD: Double
   public final val destroySPD: Double
   public final val launchCoolTimeModule: Int
   public final val launchCoolTimeVLS: Int
   @JvmStatic
   public LaunchableMissileType.Companion Companion = LaunchableMissileType.Companion(null);

   public fun getInterceptionStartRadiusPow2For(tileCD: TileUYK43_CD): Double {
      return if (tileCD.getOperatingMode() === OperatingMode.BMD)
         this.interceptionStartRadiusOnBMDPow2
         else
         this.interceptionStartRadiusPow2
      }

   public open fun predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {
      return 0.0
   }

   public open fun toStringGUI(): String {
      return this.toString()
   }

   public open fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      val var4: Double = this.minHeight
      val var6: Double = this.maxHeight
      val var2: Double = launchingItem.getTargetSpot()
         .y
      return var2 >= var4 && var2 <= var6
   }

   init {
      this.maxHeight = maxHeight
      this.minHeight = minHeight
      this.minFlightLong = minFlightLong
      this.maxFlightLong = maxFlightLong
      this.effectiveRange = effectiveRange
      this.interceptionStartRadius = interceptionStartRadius
      this.interceptionStartRadiusOnBMD = interceptionStartRadiusOnBMD
      this.destroySPD = destroySPD
      this.launchCoolTimeModule = launchCoolTimeModule
      this.launchCoolTimeVLS = launchCoolTimeVLS
      this.interceptionStartRadiusPow2 = this.interceptionStartRadius * this.interceptionStartRadius
      this.interceptionStartRadiusOnBMDPow2 = this.interceptionStartRadiusOnBMD * this.interceptionStartRadiusOnBMD
      this.effectiveRangePow2 = RangesKt.rangeTo(
         Math.pow(this.effectiveRange.getStart().doubleValue(), (double)2), Math.pow(this.effectiveRange.getEndInclusive().doubleValue(), (double)2)
      )
   }

   public companion object {
      public fun getType(ordinal: Int): LaunchableMissileType {
         var var10000: LaunchableMissileType = MissileType.Companion.getType(ordinal)
         if (var10000 !is LaunchableMissileType) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            return var10000
         } else {
            throw IllegalStateException(
               "invalid oridinal".toString()
            ) as java.lang.Throwable
         }
      }

      public fun getTypeOrNull(ordinal: Int): LaunchableMissileType? {
         var var10000: MissileType = MissileType.Companion.getType(ordinal)
         if (var10000 !is LaunchableMissileType) {
            var10000 = null
         }

         return var10000 as LaunchableMissileType
      }
   }
}
