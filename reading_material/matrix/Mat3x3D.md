# 精读材料: Mat3x3D
> 源文件: asm/matrix/Mat3x3D.kt  总行数: 417

## 类声明
```
public class Mat3x3D(v11: Double, v12: Double, v13: Double, v21: Double, v22: Double, v23: Double, v31: Double, v32: Double, v33: Double) {
public final val row1: Vec3D
```

## 算法密集方法（1个，建议逐行精读）

### `public class Mat3x3D(v11: Double, v12: Double, v13: Double, v21: Double, v22: Double, v23: Double, v31: Double, v32: Double, v33: Double) {`  (行 9-416, 408行)
```kotlin
public class Mat3x3D(v11: Double, v12: Double, v13: Double, v21: Double, v22: Double, v23: Double, v31: Double, v32: Double, v33: Double) {
   public final val row1: Vec3D
      public final get() {
         return this.row1$delegate.getValue() as Vec3D
      }


   public final val row2: Vec3D
      public final get() {
         return this.row2$delegate.getValue() as Vec3D
      }


   public final val row3: Vec3D
      public final get() {
         return this.row3$delegate.getValue() as Vec3D
      }


   public final val col1: Vec3D
      public final get() {
         return this.col1$delegate.getValue() as Vec3D
      }


   public final val col2: Vec3D
      public final get() {
         return this.col2$delegate.getValue() as Vec3D
      }


   public final val col3: Vec3D
      public final get() {
         return this.col3$delegate.getValue() as Vec3D
      }


   public final val v11: Double
   public final val v12: Double
   public final val v13: Double
   public final val v21: Double
   public final val v22: Double
   public final val v23: Double
   public final val v31: Double
   public final val v32: Double
   public final val v33: Double
   @JvmStatic
   private Mat3x3D identity = Mat3x3D(1, 0, 0, 0, 1, 0, 0, 0, 1);
   @JvmStatic
   public Mat3x3D.Companion Companion = Mat3x3D.Companion(null);

   public final val rows: Array<Vec3D>
      public final get() {
         return arrayOf(
            this.getRow1(),
            this.getRow2(),
            this.getRow3()
         )
      }


   public final val cols: Array<Vec3D>
      public final get() {
         return arrayOf(
            this.getCol1(),
            this.getCol2(),
            this.getCol3()
         )
      }


   public operator fun get(i: Int, j: Int): Double {
      if (0 <= j) {
         if (2 >= j) {
            var var10000: Vec3D
            when (i) {
               0 -> var10000 = this.getRow1()
               1 -> var10000 = this.getRow2()
               2 -> var10000 = this.getRow3()
               else -> throw IndexOutOfBoundsException("i") as java.lang.Throwable
            }

            var var5: Double
            when (j) {
               0 -> var5 = var10000.x
               1 -> var5 = var10000.y
               2 -> var5 = var10000.z
               else -> throw IndexOutOfBoundsException("i") as java.lang.Throwable
            }

            return var5
         }
      }

      throw IndexOutOfBoundsException("j") as java.lang.Throwable
   }

   public operator fun plus(other: Mat3x3D): Mat3x3D {
      return Mat3x3D(
         this.v11 + other.v11,
         this.v12 + other.v12,
         this.v13 + other.v13,
         this.v21 + other.v21,
         this.v22 + other.v22,
         this.v23 + other.v23,
         this.v31 + other.v31,
         this.v32 + other.v32,
         this.v33 + other.v33
      )
   }

   public operator fun minus(other: Mat3x3D): Mat3x3D {
      return Mat3x3D(
         this.v11 - other.v11,
         this.v12 - other.v12,
         this.v13 - other.v13,
         this.v21 - other.v21,
         this.v22 - other.v22,
         this.v23 - other.v23,
         this.v31 - other.v31,
         this.v32 - other.v32,
         this.v33 - other.v33
      )
   }

   public operator fun times(other: Double): Mat3x3D {
      return Mat3x3D(
         this.v11 * other,
         this.v12 * other,
         this.v13 * other,
         this.v21 * other,
         this.v22 * other,
         this.v23 * other,
         this.v31 * other,
         this.v32 * other,
         this.v33 * other
      )
   }

   public operator fun div(other: Double): Mat3x3D {
      return Mat3x3D(
         this.v11 / other,
         this.v12 / other,
         this.v13 / other,
         this.v21 / other,
         this.v22 / other,
         this.v23 / other,
         this.v31 / other,
         this.v32 / other,
         this.v33 / other
      )
   }

   public operator fun times(other: Mat3x3D): Mat3x3D {
      return Mat3x3D(
         this.getRow1().dot(other.getCol1()),
         this.getRow1().dot(other.getCol2()),
         this.getRow1().dot(other.getCol3()),
         this.getRow2().dot(other.getCol1()),
         this.getRow2().dot(other.getCol2()),
         this.getRow2().dot(other.getCol3()),
         this.getRow3().dot(other.getCol1()),
         this.getRow3().dot(other.getCol2()),
         this.getRow3().dot(other.getCol3())
      )
   }

   public operator fun times(other: Vec3D): Vec3D {
      return Vec3D(
         this.getRow1().dot(other),
         this.getRow2().dot(other),
         this.getRow3().dot(other)
      )
   }

   public operator fun times(other: Vec3I): Vec3D {
      return Vec3D(
         this.getRow1().dot(other),
         this.getRow2().dot(other),
         this.getRow3().dot(other)
      )
   }

   public infix fun pow(times: Int): Mat3x3D {
      var tv11: Double = this.v11
      var tv12: Double = this.v12
      var tv13: Double = this.v13
      var tv21: Double = this.v21
      var tv22: Double = this.v22
      var tv23: Double = this.v23
      var tv31: Double = this.v31
      var tv32: Double = this.v32
      var tv33: Double = this.v33
      var var28: Int = 0

      for (var4 in times..var28) {
         val row1: Vec3D = Vec3D(tv11, tv12, tv13)
         val row2: Vec3D = Vec3D(tv21, tv22, tv23)
         val row3: Vec3D = Vec3D(tv31, tv32, tv33)
         tv11 = row1.dot(this.getCol1())
         tv12 = row1.dot(this.getCol2())
         tv13 = row1.dot(this.getCol3())
         tv21 = row2.dot(this.getCol1())
         tv22 = row2.dot(this.getCol2())
         tv23 = row2.dot(this.getCol3())
         tv31 = row3.dot(this.getCol1())
         tv32 = row3.dot(this.getCol2())
         tv33 = row3.dot(this.getCol3())
      }

      return Mat3x3D(tv11, tv12, tv13, tv21, tv22, tv23, tv31, tv32, tv33)
   }

   public fun transposed(): Mat3x3D {
      return Mat3x3D(this.v11, this.v21, this.v31, this.v12, this.v22, this.v32, this.v13, this.v23, this.v33)
   }

   public fun determinant(): Double {
      return this.v11 * this.v22 * this.v33
         + this.v12 * this.v23 * this.v31
         + this.v13 * this.v21 * this.v32
         - this.v13 * this.v22 * this.v31
         - this.v12 * this.v21 * this.v33
         - this.v11 * this.v23 * this.v32
      }

   public fun inverse(): Mat3x3D {
      val v22_33_23_32: Double = this.v22 * this.v33 - this.v23 * this.v32
      val v21_33_23_31: Double = this.v21 * this.v33 - this.v23 * this.v31
      val v12_23_13_22: Double = this.v12 * this.v23 - this.v13 * this.v22
      val v12_33_13_32: Double = this.v12 * this.v33 - this.v13 * this.v32
      val v11_33_13_31: Double = this.v11 * this.v33 - this.v13 * this.v31
      val v11_32_12_31: Double = this.v11 * this.v32 - this.v12 * this.v31
      val v21_32_22_31: Double = this.v21 * this.v32 - this.v22 * this.v31
      val v11_23_13_21: Double = this.v11 * this.v23 - this.v13 * this.v21
      val v11_22_12_21: Double = this.v11 * this.v22 - this.v12 * this.v21
      val detA: Double = this.determinant()
      return Mat3x3D(
         v22_33_23_32 / detA,
         -v12_33_13_32 / detA,
         v12_23_13_22 / detA,
         -v21_33_23_31 / detA,
         v11_33_13_31 / detA,
         -v11_23_13_21 / detA,
         v21_32_22_31 / detA,
         -v11_32_12_31 / detA,
         v11_22_12_21 / detA
      )
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.matrix.Mat3x3D")
      } else {
         return this.v11 == (other as Mat3x3D).v11
            && this.v12 == (other as Mat3x3D).v12
            && this.v13 == (other as Mat3x3D).v13
            && this.v21 == (other as Mat3x3D).v21
            && this.v22 == (other as Mat3x3D).v22
            && this.v23 == (other as Mat3x3D).v23
            && this.v31 == (other as Mat3x3D).v31
            && this.v32 == (other as Mat3x3D).v32
            && this.v33 == (other as Mat3x3D).v33
         }
   }

   public override fun hashCode(): Int {
      return 31
            * (
               31
                     * (
                        31
                              * (
                                 31
                                       * (
                                          31
                                                * (
                                                   31
                                                         * (
                                                            31
                                                                  * (
                                                                     31
                                                                           * Double.valueOf(this.v11).hashCode()
                                                                        + Double.valueOf(this.v12).hashCode()
                                                                  )
                                                               + Double.valueOf(this.v13).hashCode()
                                                         )
                                                      + Double.valueOf(this.v21).hashCode()
                                                )
                                             + Double.valueOf(this.v22).hashCode()
                                       )
                                    + Double.valueOf(this.v23).hashCode()
                              )
                           + Double.valueOf(this.v31).hashCode()
                     )
                  + Double.valueOf(this.v32).hashCode()
            )
         + Double.valueOf(this.v33).hashCode()
      }

   public override fun toString(): String {
      return StringBuilder().append("Mat3x3D(").append(this.v11).append(", ").append(this.v12).append(", ").append(this.v13).append(", ").append(this.v21).append(", ").append(this.v22).append(", ").append(this.v23).append(", ").append(this.v31).append(", ").append(this.v32).append(", ").append(this.v33).append(')').toString()
   }

   init {
      this.v11 = v11
      this.v12 = v12
      this.v13 = v13
      this.v21 = v21
      this.v22 = v22
      this.v23 = v23
      this.v31 = v31
      this.v32 = v32
      this.v33 = v33
      this.row1$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV11(),
               Mat3x3D.this.getV12(),
               Mat3x3D.this.getV13()
            )
         } as Function0
      )
      this.row2$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV21(),
               Mat3x3D.this.getV22(),
               Mat3x3D.this.getV23()
            )
         } as Function0
      )
      this.row3$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV31(),
               Mat3x3D.this.getV32(),
               Mat3x3D.this.getV33()
            )
         } as Function0
      )
      this.col1$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV11(),
               Mat3x3D.this.getV21(),
               Mat3x3D.this.getV31()
            )
         } as Function0
      )
      this.col2$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV12(),
               Mat3x3D.this.getV22(),
               Mat3x3D.this.getV32()
            )
         } as Function0
      )
      this.col3$delegate = LazyKt.lazy(
         {
            return Vec3D(
               Mat3x3D.this.getV13(),
               Mat3x3D.this.getV23(),
               Mat3x3D.this.getV33()
            )
         } as Function0
      )
   }

   public constructor(v1: Vec3D, v2: Vec3D, v3: Vec3D) : Intrinsics.checkParameterIsNotNull(v1, "v1") {
      Intrinsics.checkParameterIsNotNull(v2, "v2")
      Intrinsics.checkParameterIsNotNull(v3, "v3")
      this(v1.x, v1.y, v1.z, v2.x, v2.y, v2.z, v3.x, v3.y, v3.z)
   }

   public constructor(v11: Int, v12: Int, v13: Int, v21: Int, v22: Int, v23: Int, v31: Int, v32: Int, v33: Int) : this(
         (double)v11, (double)v12, (double)v13, (double)v21, (double)v22, (double)v23, (double)v31, (double)v32, (double)v33
      )
   public companion object {
      public fun rotateMatrix(phi: Double, vector: Vec3D): Mat3x3D {
         val v: Vec3D = vector.normalized()
         val cosPhi: Double = CMath.cos(phi)
         val sinPhi: Double = CMath.sin(phi)
         return Mat3x3D(
            cosPhi + v.x * v.x * (1 - cosPhi),
            v.x * v.y * (1 - cosPhi) - v.z * sinPhi,
            v.x * v.z * (1 - cosPhi) + v.y * sinPhi,
            v.y * v.x * (1 - cosPhi) + v.z * sinPhi,
            cosPhi + v.y * v.y * (1 - cosPhi),
            v.y * v.z * (1 - cosPhi) - v.x * sinPhi,
            v.z * v.x * (1 - cosPhi) - v.y * sinPhi,
            v.z * v.y * (1 - cosPhi) + v.x * sinPhi,
            cosPhi + v.z * v.z * (1 - cosPhi)
         )
      }

      public fun rotateMatrix(phi: Double, x: Double, y: Double, z: Double): Mat3x3D {
         return this.rotateMatrix(phi, Vec3D(x, y, z))
      }

      public final val identity: Mat3x3D
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
