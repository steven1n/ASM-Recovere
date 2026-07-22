# 精读材料: HitResult
> 源文件: asm/missile/entity/HitResult.kt  总行数: 63

## 算法密集方法（1个，建议逐行精读）

### `public data class HitResult(targetPos: Vec3D, missilePos: Vec3D, distanceToTheTarget: Double) {`  (行 6-62, 57行)
```kotlin
public data class HitResult(targetPos: Vec3D, missilePos: Vec3D, distanceToTheTarget: Double) {
   public final val targetPos: Vec3D
   public final val missilePos: Vec3D
   public final val distanceToTheTarget: Double

   init {
      Intrinsics.checkParameterIsNotNull(targetPos, "targetPos")
      Intrinsics.checkParameterIsNotNull(missilePos, "missilePos")
      super()
      this.targetPos = targetPos
      this.missilePos = missilePos
      this.distanceToTheTarget = distanceToTheTarget
   }

   public operator fun component1(): Vec3D {
      return this.targetPos
   }

   public operator fun component2(): Vec3D {
      return this.missilePos
   }

   public operator fun component3(): Double {
      return this.distanceToTheTarget
   }

   public fun copy(targetPos: Vec3D = this.targetPos, missilePos: Vec3D = this.missilePos, distanceToTheTarget: Double = this.distanceToTheTarget): HitResult {
      return HitResult(targetPos, missilePos, distanceToTheTarget)
   }

   public override fun toString(): String {
      return StringBuilder().append("HitResult(targetPos=").append(this.targetPos).append(", missilePos=").append(this.missilePos).append(", distanceToTheTarget=").append(this.distanceToTheTarget).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: Int = (
            (if (this.targetPos != null) this.targetPos.hashCode() else 0) * 31
               + (if (this.missilePos != null) this.missilePos.hashCode() else 0)
         )
         * 31
         val var10001: Long = Double.doubleToLongBits(this.distanceToTheTarget)
      return var10000 + (int)(var10001 xor var10001 ushr 32)
   }

   public override operator fun equals(other: Any?): Boolean {
      label25@
      if (this != var1) {
         return var1 is HitResult
            && Intrinsics.areEqual(this.targetPos, (var1 as HitResult).targetPos)
            && Intrinsics.areEqual(this.missilePos, (var1 as HitResult).missilePos)
            && Double.compare(this.distanceToTheTarget, (var1 as HitResult).distanceToTheTarget)
               == 0
            } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
