# 精读材料: Vec2D
> 源文件: asm/vector/Vec2D.kt  总行数: 122

## 算法密集方法（1个，建议逐行精读）

### `public data class Vec2D(x: Double, y: Double) : Serializable {`  (行 7-121, 115行)
```kotlin
public data class Vec2D(x: Double, y: Double) : Serializable {
   public final val normPow2: Double
      public final get() {
         return this.normPow2$delegate.getValue() as java.lang.Number.doubleValue()
      }


   public final val norm: Double
      public final get() {
         return this.norm$delegate.getValue() as java.lang.Number.doubleValue()
      }


   @JvmField
   public final val x: Double

   @JvmField
   public final val y: Double

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.vector.Vec2D")
      } else {
         return this.x == (other as Vec2D).x && this.y == (other as Vec2D).y
      }
   }

   public override fun hashCode(): Int {
      return 31
            * Double.valueOf(this.x).hashCode()
         + Double.valueOf(this.y).hashCode()
      }

   public override fun toString(): String {
      return StringBuilder().append('[').append(this.x).append(',').append(this.y).append(']').toString()
   }

   public infix fun dot(other: Vec2D): Double {
      return this.x * other.x + this.y * other.y
   }

   public fun normalized(): Vec2D {
      return this.div(this.getNorm())
   }

   public operator fun plus(other: Vec2D): Vec2D {
      return Vec2D(this.x + other.x, this.y + other.y)
   }

   public operator fun minus(other: Vec2D): Vec2D {
      return Vec2D(this.x - other.x, this.y - other.y)
   }

   public operator fun times(other: Double): Vec2D {
      return Vec2D(this.x * other, this.y * other)
   }

   public operator fun div(other: Double): Vec2D {
      return Vec2D(this.x / other, this.y / other)
   }

   public operator fun times(other: Int): Vec2D {
      return Vec2D(this.x * other, this.y * other)
   }

   public operator fun div(other: Int): Vec2D {
      return Vec2D(this.x / other, this.y / other)
   }

   init {
      this.x = x
      this.y = y
      this.normPow2$delegate = LazyKt.lazy(
         {
            return Vec2D.this.dot(Vec2D.this)
         } as Function0
      )
      this.norm$delegate = LazyKt.lazy(
         {
            return Math.sqrt(Vec2D.this.getNormPow2())
         } as Function0
      )
   }

   public constructor(x: Double, y: Int) : this(x, (double)y)
   public constructor(x: Double, y: Float) : this(x, (double)y)
   public constructor(x: Int, y: Double) : this((double)x, y)
   public constructor(x: Int, y: Int) : this((double)x, (double)y)
   public constructor(x: Int, y: Float) : this((double)x, (double)y)
   public constructor(x: Float, y: Double) : this((double)x, y)
   public constructor(x: Float, y: Int) : this((double)x, (double)y)
   public constructor(x: Float, y: Float) : this((double)x, (double)y)
   public operator fun component1(): Double {
      return this.x
   }

   public operator fun component2(): Double {
      return this.y
   }

   public fun copy(x: Double = this.x, y: Double = this.y): Vec2D {
      return Vec2D(x, y)
   }

   public companion object {
      @JvmStatic
      public final val ORIGIN: Vec2D

      public const val serialVersionUID: Long = 1L
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
