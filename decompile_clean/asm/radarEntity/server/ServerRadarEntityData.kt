package com.gitlab.minecraft_defense_force.asm.radarEntity.server

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.TargetKind
import com.gitlab.minecraft_defense_force.asm.toolStruct.Coefficients
import com.gitlab.minecraft_defense_force.asm.toolStruct.LateInitArray
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.World

public sealed class ServerRadarEntityData private constructor(TrNo: Int, EntityName: String, entPosXYZ: Vec3D, worldTime: Long, era: ServerEntityRadarAccess) :
   IRadarEntityData {
   public final lateinit var visibleSystems: Set<Vec3I>
      internal set

   public final val entityName: String

   public final var status: RadarEntityStatus
      private final set(value) {
         if (value === RadarEntityStatus.Found) {
            this.notFoundAt = -1L
         }

         this.status = value
      }


   public final var buffMaxHeight: Double
      internal set

   public final var underCnt: Int
      internal set

   public final val entityRadarAccess: ServerEntityRadarAccess

   public final var lostCnt: Int
      private final set(value) {
         this.lostCnt = value
         this.status = if (value >= 2) RadarEntityStatus.NotFound else RadarEntityStatus.Found
      }


   public open val trNo: Int

   protected final var lastUpdateTime: Long
      private set

   private final var updateCnt: Long
   private final var cntUPFirst: Boolean
   private final var cntUP: Byte
   private final var buffEnabledLength: Byte
   private final var posBuff: LateInitArray<Vec3D>
   private final var spdBuff: DoubleArray
   private final var timeBuff: IntArray

   public final var notFoundAt: Long
      internal set

   public final var usingDataSize: Int
      internal set

   public abstract val entityHeight: Float

   public open val entityPos: Vec3D
      public open get() {
         return this.posBuff.get(0) as Vec3D
      }


   public final val entityPosBuff1: Vec3D
      public final get() {
         return this.posBuff.get(1) as Vec3D
      }


   @Deprecated(message = "only used by ServerRadarEntityData", level = DeprecationLevel.ERROR)
   public final val timeBuff1: Int
      public final get() {
         return this.timeBuff[1]
      }


   public final val prevTickPos: Vec3D
      public final get() {
         return this.posBuff.get(0) as Vec3D.plus(this.posBuff.get(0) as Vec3D.minus(this.posBuff.get(1) as Vec3D).div(this.timeBuff[1]))
      }


   public final val entityX: Double
      public final get() {
         return this.getEntityPos()
            .x
      }


   public final val entityY: Double
      public final get() {
         return this.getEntityPos()
            .y
      }


   public final val entityZ: Double
      public final get() {
         return this.getEntityPos()
            .z
      }


   public final val motion: Vec3D
      public final get() {
         return this.posBuff.get(0) as Vec3D.minus(this.posBuff.get(1) as Vec3D).div(this.timeBuff[1])
      }


   public final val motionX: Double
      public final get() {
         return this.getMotion()
            .x
      }


   public final val motionY: Double
      public final get() {
         return this.getMotion()
            .y
      }


   public final val motionZ: Double
      public final get() {
         return this.getMotion()
            .z
      }


   public final val motionAve: Vec3D
      public final get() {
         return this.posBuff.get(0) as Vec3D.minus(this.posBuff.get(3) as Vec3D).div(this.timeBuff[3])
      }


   public final val motionXAve: Double
      public final get() {
         return this.getMotionAve()
            .x
      }


   public final val motionYAve: Double
      public final get() {
         return this.getMotionAve()
            .y
      }


   public final val motionZAve: Double
      public final get() {
         return this.getMotionAve()
            .z
      }


   public fun upLost(time: Long): Int {
      val isFound: Boolean = this.status === RadarEntityStatus.Found
      val var4: Int = this.lostCnt
      this.lostCnt = this.lostCnt + 1
      if (isFound && this.status != RadarEntityStatus.Found) {
         this.notFoundAt = time
      }

      return this.lostCnt
   }

   public fun update(current: Vec3D, time: Long, config: SREDUpdateConfig) {
      this.lostCnt = 0
      if (time != this.lastUpdateTime) {
         this.updateCnt = time - this.lastUpdateTime
         this.lastUpdateTime = time
         if (config.getSurveillanceMaxHeight()) {
            if (this.buffMaxHeight < current.y) {
               this.buffMaxHeight = current.y
               this.underCnt = 0
            } else if (this.underCnt < 9) {
               val spd: Int = this.underCnt++
               if (this.underCnt == 10) {
                  this.posBuffClear(10)
               }
            }
         }

         if (this.cntUP % 5 == 0 && this.cntUP != 0) {
            if (this.cntUP % 30 == 0) {
               this.posBuff.set(9, this.posBuff.get(8))
               this.spdBuff[9] = this.spdBuff[8]
               this.timeBuff[9] = this.timeBuff[8]
               this.cntUP = 1
               if (this.buffEnabledLength < 10) {
                  val var13: Byte = this.buffEnabledLength++
               }
            }

            var var14: Int = 8

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var22: Byte = 5
            while (true) {
               if (var14 >= var22) break
               if (this.posBuff.isInited(var14 - 1)) {
                  this.posBuff.set(var14, this.posBuff.get(var14 - 1))
               }

               this.spdBuff[var14] = this.spdBuff[var14 - 1]

               var14--
            }

            var14 = 9

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var23: Byte = 1
            while (true) {
               if (var14 >= var23) break
               this.timeBuff[var14] = (int)(this.timeBuff[var14 - 1] + this.updateCnt)

               var14--
            }

            this.timeBuff[0] = 0
            if (this.buffEnabledLength < 9) {
               val var16: Byte = this.buffEnabledLength++
            }

            val var17: Byte = this.cntUP++
         } else if (this.cntUPFirst) {
            var var7: Int = this.cntUP++
            var7 = 4

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var6: Byte = 1
            while (true) {
               if (var7 >= var6) break
               this.timeBuff[var7] = (int)(this.timeBuff[var7 - 1] + this.updateCnt)

               var7--
            }

            this.timeBuff[0] = 0
            if (this.cntUP >= 5) {
               this.cntUPFirst = false
            } else {
               val var9: Byte = this.buffEnabledLength++
            }
         } else {
            var var10: Int = this.cntUP++
            this.timeBuff[9] = this.timeBuff[9] + (int)this.updateCnt
            var10 = 8

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var20: Byte = 5
            while (true) {
               if (var10 >= var20) break
               this.timeBuff[var10] = (int)(this.timeBuff[var10] + this.updateCnt)

               var10--
            }

            var10 = 4

            // $VF: Unable to resugar Kotlin loop from Java for loop
            val var21: Byte = 1
            while (true) {
               if (var10 >= var21) break
               this.timeBuff[var10] = (int)(this.timeBuff[var10 - 1] + this.updateCnt)

               var10--
            }

            this.timeBuff[0] = 0
         }

         var var18: Int = 4

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var24: Byte = 1
         while (true) {
            if (var18 >= var24) break
            if (this.posBuff.isInited(var18 - 1)) {
               this.posBuff.set(var18, this.posBuff.get(var18 - 1))
            }

            this.spdBuff[var18] = this.spdBuff[var18 - 1]

            var18--
         }

         this.posBuff.set(0, current)
         this.spdBuff[0] = this.posBuff.get(0) as Vec3D.minus(this.posBuff.get(1) as Vec3D).getNorm()
            / this.updateCnt
         }
   }

   public fun posBuffClear(clearTime: Int) {
      var i: Int = 0
      val var5: IntArray = this.timeBuff
      val var6: Int = this.timeBuff.length

      repeat(var6) { index ->
         if (clearTime < var5[index]) {
            i = index
            break
         }
      }

      this.buffEnabledLength = (byte)i
      var var7: Int = i
      val var8: Int = this.posBuff.getSize()
      if (i <= var8) {
         while (true) {
            this.timeBuff[i] = 0
            this.posBuff.set(i, Vec3D(0, 0, 0))
            if (var7 == var8) {
               break
            }

            var7++
         }
      }

      this.lostCnt = 0
      this.updateCnt = 1L
      this.cntUP = 0
   }

   public fun getCoefficientsOfNThDegreeFunctionOfY(degree: Int, totalWorldTime: Long, entityAge: Int): Coefficients? {
      val var19: Int = Math.min(this.buffEnabledLength, this.usingDataSize) - 1
      val var20: Long = totalWorldTime - this.lastUpdateTime
      val yAxisYPosition: DoubleArray = DoubleArray(var19)

      repeat(var19) { var11 ->
         yAxisYPosition[var11] = entityAge - (this.timeBuff[var19 - var11] + var20)
      }

      val var22: DoubleArray = DoubleArray(var19)

      repeat(var19) { var23 ->
         var22[var23] = (this.posBuff.get(var19 - var23) as Vec3D)
            .y
      }

      return Coefficients.Companion.calculateByLeastSquaresMethod(degree, yAxisYPosition, var22)
   }

   public fun getCoefficientsOfNThDegreeFunctionOfX(degree: Int, totalWorldTime: Long, entityAge: Int): Coefficients? {
      val var19: Int = Math.min(this.buffEnabledLength, this.usingDataSize) - 1
      val var20: Long = totalWorldTime - this.lastUpdateTime
      val yAxisYPosition: DoubleArray = DoubleArray(var19)

      repeat(var19) { var11 ->
         yAxisYPosition[var11] = entityAge - (this.timeBuff[var19 - var11] + var20)
      }

      val var22: DoubleArray = DoubleArray(var19)

      repeat(var19) { var23 ->
         var22[var23] = (this.posBuff.get(var19 - var23) as Vec3D)
            .x
      }

      return Coefficients.Companion.calculateByLeastSquaresMethod(degree, yAxisYPosition, var22)
   }

   public fun getCoefficientsOfNThDegreeFunctionOfZ(degree: Int, totalWorldTime: Long, entityAge: Int): Coefficients? {
      val var19: Int = Math.min(this.buffEnabledLength, this.usingDataSize) - 1
      val var20: Long = totalWorldTime - this.lastUpdateTime
      val yAxisYPosition: DoubleArray = DoubleArray(var19)

      repeat(var19) { var11 ->
         yAxisYPosition[var11] = entityAge - (this.timeBuff[var19 - var11] + var20)
      }

      val var22: DoubleArray = DoubleArray(var19)

      repeat(var19) { var23 ->
         var22[var23] = (this.posBuff.get(var19 - var23) as Vec3D)
            .z
      }

      return Coefficients.Companion.calculateByLeastSquaresMethod(degree, yAxisYPosition, var22)
   }

   public fun getCoefficientsOfNThDegreeFunctionOfXZ(degree: Int): Coefficients? {
      val var14: Int = Math.min(this.buffEnabledLength, this.usingDataSize) - 1
      val var16: DoubleArray = DoubleArray(var14)

      repeat(var14) { var6 ->
         var16[var6] = (this.posBuff.get(var14 - var6) as Vec3D)
            .x
      }

      val var18: DoubleArray = DoubleArray(var14)

      repeat(var14) { var19 ->
         var18[var19] = (this.posBuff.get(var14 - var19) as Vec3D)
            .z
      }

      return Coefficients.Companion.calculateByLeastSquaresMethod(degree, var16, var18)
   }

   public fun getCoefficientsOfNThDegreeFunctionOfZX(degree: Int): Coefficients? {
      val var14: Int = Math.min(this.buffEnabledLength, this.usingDataSize) - 1
      val var16: DoubleArray = DoubleArray(var14)

      repeat(var14) { var6 ->
         var16[var6] = (this.posBuff.get(var14 - var6) as Vec3D)
            .z
      }

      val var18: DoubleArray = DoubleArray(var14)

      repeat(var14) { var19 ->
         var18[var19] = (this.posBuff.get(var14 - var19) as Vec3D)
            .x
      }

      return Coefficients.Companion.calculateByLeastSquaresMethod(degree, var16, var18)
   }

   public fun getXSpeedAverage(): Double {
      val `this_$iv`: ServerRadarEntityData = this
      val `pointCount$iv`: Int = Math.min(ServerRadarEntityData.access$getBuffEnabledLength$p(this), this.getUsingDataSize())
      var `sumSpd$iv`: Double = 0.0
      var var19: Int = 1

      for (var9 in `pointCount$iv`..var19) {
         `sumSpd$iv` += (
               (ServerRadarEntityData.access$getPosBuff$p(`this_$iv`).get(var19 - 1) as Vec3D)
                     .x
                  - (ServerRadarEntityData.access$getPosBuff$p(`this_$iv`).get(var19) as Vec3D)
                     .x
            )
            / (
               ServerRadarEntityData.access$getTimeBuff$p(`this_$iv`)[var19]
                  - ServerRadarEntityData.access$getTimeBuff$p(`this_$iv`)[var19 - 1]
            )
         }

      return `sumSpd$iv` / (`pointCount$iv` - 1)
   }

   public fun getZSpeedAverage(): Double {
      val `this_$iv`: ServerRadarEntityData = this
      val `pointCount$iv`: Int = Math.min(ServerRadarEntityData.access$getBuffEnabledLength$p(this), this.getUsingDataSize())
      var `sumSpd$iv`: Double = 0.0
      var var19: Int = 1

      for (var9 in `pointCount$iv`..var19) {
         `sumSpd$iv` += (
               (ServerRadarEntityData.access$getPosBuff$p(`this_$iv`).get(var19 - 1) as Vec3D)
                     .z
                  - (ServerRadarEntityData.access$getPosBuff$p(`this_$iv`).get(var19) as Vec3D)
                     .z
            )
            / (
               ServerRadarEntityData.access$getTimeBuff$p(`this_$iv`)[var19]
                  - ServerRadarEntityData.access$getTimeBuff$p(`this_$iv`)[var19 - 1]
            )
         }

      return `sumSpd$iv` / (`pointCount$iv` - 1)
   }

   private inline fun getSpeedAverage(xz: (Vec3D) -> Double): Double {
      val pointCount: Int = Math.min(ServerRadarEntityData.access$getBuffEnabledLength$p(this), this.getUsingDataSize())
      var var8: Double = 0.0
      var var9: Int = 1

      for (var7 in pointCount..var9) {
         var8 += (
               xz.invoke(ServerRadarEntityData.access$getPosBuff$p(this).get(var9 - 1)) as java.lang.Number.doubleValue()
                  - xz.invoke(ServerRadarEntityData.access$getPosBuff$p(this).get(var9)) as java.lang.Number.doubleValue()
            )
            / (
               ServerRadarEntityData.access$getTimeBuff$p(this)[var9]
                  - ServerRadarEntityData.access$getTimeBuff$p(this)[var9 - 1]
            )
         }

      return var8 / (pointCount - 1)
   }

   public override fun toString(): String {
      return StringBuilder().append(this.entityName).append(" ( TrNo=").append(this.getTrNo()).append(", status=").append(this.status).append(" )").toString()
   }

   public fun lost() {
      this.status = RadarEntityStatus.Lost
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData")
      } else {
         return this.getTrNo()
            == other as ServerRadarEntityData.getTrNo()
         }
   }

   public override fun hashCode(): Int {
      return this.getTrNo()
   }

   public abstract var ally: Ally
      internal final set

   public abstract fun realEntityPos(world: World): Vec3D {
   }

   public abstract fun realEntityMotion(world: World): Vec3D {
   }

   public abstract fun realEntities(world: World): List<Entity> {
   }

   public abstract fun sync(radarData: ServerEntityRadarAccess) {
   }

   public open fun onRemove() {
   }

   init {
      this.entityName = EntityName
      this.status = RadarEntityStatus.Found
      this.entityRadarAccess = era
      this.trNo = TrNo
      this.lastUpdateTime = worldTime
      this.cntUPFirst = true
      this.buffEnabledLength = 1
      this.posBuff = LateInitArray<>(10)
      this.spdBuff = DoubleArray(10)
      this.timeBuff = IntArray(10)
      this.posBuff.set(0, entPosXYZ)
      this.posBuff.set(1, entPosXYZ)
      this.lostCnt = 0
      this.updateCnt = 1L
      this.cntUP = 0
      this.notFoundAt = -1L
      this.usingDataSize = 7
   }

   override fun getKind(): TargetKind {
      DefaultImpls.getKind(this)
   }
}
