# 精读材料: Vec3I
> 源文件: asm/vector/Vec3I.kt  总行数: 164

## 算法密集方法（1个，建议逐行精读）

### `public data class Vec3I(x: Int, y: Int, z: Int) : Serializable {`  (行 8-163, 156行)
```kotlin
public data class Vec3I(x: Int, y: Int, z: Int) : Serializable {
   public final val normPow2: Int
      public final get() {
         return this.normPow2$delegate.getValue() as java.lang.Number.intValue()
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
   public final val x: Int

   @JvmField
   public final val y: Int

   @JvmField
   public final val z: Int

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.vector.Vec3I")
      } else {
         return this.x == (other as Vec3I).x && this.y == (other as Vec3I).y && this.z == (other as Vec3I).z
      }
   }

   public override fun hashCode(): Int {
      return 31
            * (
               31
                     * Integer.valueOf(this.x).hashCode()
                  + Integer.valueOf(this.y).hashCode()
            )
         + Integer.valueOf(this.z).hashCode()
      }

   public override fun toString(): String {
      return StringBuilder().append('[').append(this.x).append(',').append(this.y).append(',').append(this.z).append(']').toString()
   }

   public infix fun cross(other: Vec3I): Vec3I {
      return Vec3I(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x)
   }

   public infix fun dot(other: Vec3I): Int {
      return this.x * other.x + this.y * other.y + this.z * other.z
   }

   public infix fun cross(other: Vec3D): Vec3D {
      return Vec3D(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x)
   }

   public infix fun dot(other: Vec3D): Double {
      return this.x * other.x + this.y * other.y + this.z * other.z
   }

   public fun toVec3(): Vec3 {
      val var10000: Vec3 = Vec3.func_72443_a((double)this.x, (double)this.y, (double)this.z)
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

   public operator fun plus(other: Vec3I): Vec3I {
      return Vec3I(this.x + other.x, this.y + other.y, this.z + other.z)
   }

   public operator fun minus(other: Vec3I): Vec3I {
      return Vec3I(this.x - other.x, this.y - other.y, this.z - other.z)
   }

   public operator fun times(other: Double): Vec3D {
      return Vec3D(this.x * other, this.y * other, this.z * other)
   }

   public operator fun div(other: Double): Vec3D {
      return Vec3D(this.x / other, this.y / other, this.z / other)
   }

   public operator fun times(other: Int): Vec3I {
      return Vec3I(this.x * other, this.y * other, this.z * other)
   }

   public operator fun div(other: Int): Vec3I {
      return Vec3I(this.x / other, this.y / other, this.z / other)
   }

   init {
      this.x = x
      this.y = y
      this.z = z
      this.normPow2$delegate = LazyKt.lazy(
         {
            return Vec3I.this.dot(Vec3I.this)
         } as Function0
      )
      this.norm$delegate = LazyKt.lazy(
         {
            return Math.sqrt((double)Vec3I.this.getNormPow2())
         } as Function0
      )
      this.normOnXZ$delegate = LazyKt.lazy(
         {
            return Math.sqrt((double)Vec3I.this.x * (double)Vec3I.this.x + (double)(Vec3I.this.z * Vec3I.this.z))
         } as Function0
      )
   }

   public operator fun component1(): Int {
      return this.x
   }

   public operator fun component2(): Int {
      return this.y
   }

   public operator fun component3(): Int {
      return this.z
   }

   public fun copy(x: Int = this.x, y: Int = this.y, z: Int = this.z): Vec3I {
      return Vec3I(x, y, z)
   }

   public companion object {
      public const val serialVersionUID: Long = 1L
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
