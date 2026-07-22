# 精读材料: YawPitchPair
> 源文件: asm/toolStruct/YawPitchPair.kt  总行数: 65

## 算法密集方法（1个，建议逐行精读）

### `public data class YawPitchPair(yaw: Double, pitch: Double) {`  (行 6-64, 59行)
```kotlin
public data class YawPitchPair(yaw: Double, pitch: Double) {
   public final val yaw: Double
   public final val pitch: Double
   @JvmStatic
   public YawPitchPair.Companion Companion = YawPitchPair.Companion(null);

   init {
      this.yaw = yaw
      this.pitch = pitch
   }

   public operator fun component1(): Double {
      return this.yaw
   }

   public operator fun component2(): Double {
      return this.pitch
   }

   public fun copy(yaw: Double = this.yaw, pitch: Double = this.pitch): YawPitchPair {
      return YawPitchPair(yaw, pitch)
   }

   public override fun toString(): String {
      return StringBuilder().append("YawPitchPair(yaw=").append(this.yaw).append(", pitch=").append(this.pitch).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: Long = Double.doubleToLongBits(this.yaw)
      val var1: Int = (int)(var10000 xor var10000 ushr 32) * 31
      val var10001: Long = Double.doubleToLongBits(this.pitch)
      return var1 + (int)(var10001 xor var10001 ushr 32)
   }

   public override operator fun equals(other: Any?): Boolean {
      label23@
      if (this != var1) {
         return var1 is YawPitchPair
            && Double.compare(this.yaw, (var1 as YawPitchPair).yaw) == 0
            && Double.compare(this.pitch, (var1 as YawPitchPair).pitch)
               == 0
            } else {
         return true
      }
   }

   public companion object {
      public fun calculateFromVector(vec: Vec3D): YawPitchPair {
         return YawPitchPair(
            Math.toDegrees(Math.atan2(vec.z, vec.x)),
            -Math.toDegrees(Math.atan2(vec.y, Math.sqrt(vec.x * vec.x + vec.z * vec.z)))
         )
      }

      public fun calculateFromFromToPos(from: Vec3D, to: Vec3D): YawPitchPair {
         return this.calculateFromVector(to.minus(from))
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
