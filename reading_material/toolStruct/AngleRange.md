# 精读材料: AngleRange
> 源文件: asm/toolStruct/AngleRange.kt  总行数: 49

## 类声明
```
public class AngleRange(min: Double, max: Double) {
public final val min: Double
public final val max: Double

```

## 算法密集方法（1个，建议逐行精读）

### `public class AngleRange(min: Double, max: Double) {`  (行 5-48, 44行)
```kotlin
public class AngleRange(min: Double, max: Double) {
   public final val min: Double
   public final val max: Double

   public operator fun contains(double: Double): Boolean {
      val other: Double = CMath.wrapAngleTo360180Double(var1)
      return if (this.max < this.min) other <= this.max || this.min <= other else other >= this.min && other <= this.max
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRange")
      } else {
         return this.min == (other as AngleRange).min && this.max == (other as AngleRange).max
      }
   }

   public operator fun plus(double: Double): AngleRange {
      return AngleRange(this.min + var1, this.max + var1)
   }

   public operator fun minus(double: Double): AngleRange {
      return AngleRange(this.min - var1, this.max - var1)
   }

   public override fun hashCode(): Int {
      return 31
            * Double.valueOf(this.min).hashCode()
         + Double.valueOf(this.max).hashCode()
      }

   public override fun toString(): String {
      return StringBuilder().append('[').append(this.min).append(" -> ").append(this.max).append(']').toString()
   }

   init {
      this.min = CMath.wrapAngleTo360180Double(min)
      this.max = CMath.wrapAngleTo360180Double(max)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
