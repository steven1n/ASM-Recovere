# 精读材料: PosSpeed
> 源文件: asm/machineI/uyk43/PosSpeed.kt  总行数: 68

## 算法密集方法（1个，建议逐行精读）

### `public data class PosSpeed(targetPosX: Double, targetPosY: Double, targetPosZ: Double, speed: Double) {`  (行 4-67, 64行)
```kotlin
public data class PosSpeed(targetPosX: Double, targetPosY: Double, targetPosZ: Double, speed: Double) {
   public final val targetPosX: Double
   public final val targetPosY: Double
   public final val targetPosZ: Double
   public final val speed: Double

   init {
      this.targetPosX = targetPosX
      this.targetPosY = targetPosY
      this.targetPosZ = targetPosZ
      this.speed = speed
   }

   public operator fun component1(): Double {
      return this.targetPosX
   }

   public operator fun component2(): Double {
      return this.targetPosY
   }

   public operator fun component3(): Double {
      return this.targetPosZ
   }

   public operator fun component4(): Double {
      return this.speed
   }

   public fun copy(targetPosX: Double = this.targetPosX, targetPosY: Double = this.targetPosY, targetPosZ: Double = this.targetPosZ, speed: Double = this.speed): PosSpeed {
      return PosSpeed(targetPosX, targetPosY, targetPosZ, speed)
   }

   public override fun toString(): String {
      return StringBuilder().append("PosSpeed(targetPosX=").append(this.targetPosX).append(", targetPosY=").append(this.targetPosY).append(", targetPosZ=").append(this.targetPosZ).append(", speed=").append(this.speed).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: Long = Double.doubleToLongBits(this.targetPosX)
      val var1: Int = (int)(var10000 xor var10000 ushr 32) * 31
      var var10001: Long = Double.doubleToLongBits(this.targetPosY)
      val var2: Int = (var1 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.targetPosZ)
      val var3: Int = (var2 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.speed)
      return var3 + (int)(var10001 xor var10001 ushr 32)
   }

   public override operator fun equals(other: Any?): Boolean {
      label27@
      if (this != var1) {
         return var1 is PosSpeed
            && Double.compare(this.targetPosX, (var1 as PosSpeed).targetPosX)
               == 0
            && Double.compare(this.targetPosY, (var1 as PosSpeed).targetPosY)
               == 0
            && Double.compare(this.targetPosZ, (var1 as PosSpeed).targetPosZ)
               == 0
            && Double.compare(this.speed, (var1 as PosSpeed).speed) == 0
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
