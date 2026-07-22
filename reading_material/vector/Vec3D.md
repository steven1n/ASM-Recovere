# 精读材料: Vec3D
> 源文件: asm/vector/Vec3D.kt  总行数: 260

## 算法密集方法（1个，建议逐行精读）

### `public data class Vec3D(x: Double, y: Double, z: Double) : Serializable {`  (行 8-259, 252行)
```kotlin
public data class Vec3D(x: Double, y: Double, z: Double) : Serializable {
   public final val normPow2: Double
      public final get() {
         return this.normPow2$delegate.getValue() as java.lang.Number.doubleValue()
      }


   public final val norm: Double
      public final get() {
         return this.norm$delegate.getValue() as java.lang.Number.doubleValue()
      }


   public final val normOnXZ: Double
      public final get() {
         return this.normOnXZ$delegate.getValue() as java.lang.Number.doubleValue()
      }


   @JvmField
   public final val x: Double

   @JvmField
   public final val y: Double

   @JvmField
   public final val z: Double

   public fun copy(x: Double = this.x, y: Double = this.y, z: Int): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Double = this.y, z: Float): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Int, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Int, z: Int): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Int, z: Float): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Float, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Float, z: Int): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Double = this.x, y: Float, z: Float): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Int, y: Double = this.y, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Int, y: Double = this.y, z: Int): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Int, y: Double = this.y, z: Float): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Int, y: Int, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Int, y: Float, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Float, y: Double = this.y, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Float, y: Double = this.y, z: Int): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Float, y: Double = this.y, z: Float): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Float, y: Int, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public fun copy(x: Float, y: Float, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.vector.Vec3D")
      } else {
         return this.x == (other as Vec3D).x && this.y == (other as Vec3D).y && this.z == (other as Vec3D).z
      }
   }

   public override fun hashCode(): Int {
      return 31
            * (
               31
                     * Double.valueOf(this.x).hashCode()
                  + Double.valueOf(this.y).hashCode()
            )
         + Double.valueOf(this.z).hashCode()
      }

   public override fun toString(): String {
      return StringBuilder().append('[').append(this.x).append(',').append(this.y).append(',').append(this.z).append(']').toString()
   }

   public infix fun cross(other: Vec3D): Vec3D {
      return Vec3D(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x)
   }

   public infix fun dot(other: Vec3D): Double {
      return this.x * other.x + this.y * other.y + this.z * other.z
   }

   public infix fun cross(other: Vec3I): Vec3D {
      return Vec3D(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x)
   }

   public infix fun dot(other: Vec3I): Double {
      return this.x * other.x + this.y * other.y + this.z * other.z
   }

   public fun toVec3(): Vec3 {
      val var10000: Vec3 = Vec3.func_72443_a(this.x, this.y, this.z)
      if (var10000 == null) {
         Intrinsics.throwNpe()
      }

      return var10000
   }

   public fun normalized(): Vec3D {
      return this.div(this.getNorm())
   }

   public operator fun plus(other: Vec3D): Vec3D {
      return Vec3D(this.x + other.x, this.y + other.y, this.z + other.z)
   }

   public operator fun minus(other: Vec3D): Vec3D {
      return Vec3D(this.x - other.x, this.y - other.y, this.z - other.z)
   }

   public operator fun plus(other: Vec3I): Vec3D {
      return Vec3D(this.x + other.x, this.y + other.y, this.z + other.z)
   }

   public operator fun minus(other: Vec3I): Vec3D {
      return Vec3D(this.x - other.x, this.y - other.y, this.z - other.z)
   }

   public operator fun times(other: Double): Vec3D {
      return Vec3D(this.x * other, this.y * other, this.z * other)
   }

   public operator fun div(other: Double): Vec3D {
      return Vec3D(this.x / other, this.y / other, this.z / other)
   }

   public operator fun times(other: Int): Vec3D {
      return Vec3D(this.x * other, this.y * other, this.z * other)
   }

   public operator fun div(other: Int): Vec3D {
      return Vec3D(this.x / other, this.y / other, this.z / other)
   }

   init {
      this.x = x
      this.y = y
      this.z = z
      this.normPow2$delegate = LazyKt.lazy(
         {
            return Vec3D.this.dot(Vec3D.this)
         } as Function0
      )
      this.norm$delegate = LazyKt.lazy(
         {
            return Math.sqrt(Vec3D.this.getNormPow2())
         } as Function0
      )
      this.normOnXZ$delegate = LazyKt.lazy({
         return Math.sqrt(Vec3D.this.x * Vec3D.this.x + Vec3D.this.z * Vec3D.this.z)
      } as Function0)
   }

   public constructor(x: Double, y: Double, z: Int) : this(x, y, (double)z)
   public constructor(x: Double, y: Double, z: Float) : this(x, y, (double)z)
   public constructor(x: Double, y: Int, z: Double) : this(x, (double)y, z)
   public constructor(x: Double, y: Int, z: Int) : this(x, (double)y, (double)z)
   public constructor(x: Double, y: Int, z: Float) : this(x, (double)y, (double)z)
   public constructor(x: Double, y: Float, z: Double) : this(x, (double)y, z)
   public constructor(x: Double, y: Float, z: Int) : this(x, (double)y, (double)z)
   public constructor(x: Double, y: Float, z: Float) : this(x, (double)y, (double)z)
   public constructor(x: Int, y: Double, z: Double) : this((double)x, y, z)
   public constructor(x: Int, y: Double, z: Int) : this((double)x, y, (double)z)
   public constructor(x: Int, y: Double, z: Float) : this((double)x, y, (double)z)
   public constructor(x: Int, y: Int, z: Double) : this((double)x, (double)y, z)
   public constructor(x: Int, y: Int, z: Int) : this((double)x, (double)y, (double)z)
   public constructor(x: Int, y: Int, z: Float) : this((double)x, (double)y, (double)z)
   public constructor(x: Int, y: Float, z: Double) : this((double)x, (double)y, z)
   public constructor(x: Int, y: Float, z: Int) : this((double)x, (double)y, (double)z)
   public constructor(x: Int, y: Float, z: Float) : this((double)x, (double)y, (double)z)
   public constructor(x: Float, y: Double, z: Double) : this((double)x, y, z)
   public constructor(x: Float, y: Double, z: Int) : this((double)x, y, (double)z)
   public constructor(x: Float, y: Double, z: Float) : this((double)x, y, (double)z)
   public constructor(x: Float, y: Int, z: Double) : this((double)x, (double)y, z)
   public constructor(x: Float, y: Int, z: Int) : this((double)x, (double)y, (double)z)
   public constructor(x: Float, y: Int, z: Float) : this((double)x, (double)y, (double)z)
   public constructor(x: Float, y: Float, z: Double) : this((double)x, (double)y, z)
   public constructor(x: Float, y: Float, z: Int) : this((double)x, (double)y, (double)z)
   public constructor(x: Float, y: Float, z: Float) : this((double)x, (double)y, (double)z)
   public operator fun component1(): Double {
      return this.x
   }

   public operator fun component2(): Double {
      return this.y
   }

   public operator fun component3(): Double {
      return this.z
   }

   public fun copy(x: Double = this.x, y: Double = this.y, z: Double = this.z): Vec3D {
      return Vec3D(x, y, z)
   }

   public companion object {
      public const val serialVersionUID: Long = 1L
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
