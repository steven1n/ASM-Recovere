# 精读材料: Vec3IRange
> 源文件: asm/vector/Vec3IRange.kt  总行数: 39

## 类声明
```
public class Vec3IRange(start: Vec3I, endInclusive: Vec3I) : java.lang.Iterable<Vec3I>, KMappedMarker {
public final val start: Vec3I
public final val endInclusive: Vec3I

```

## 算法密集方法（1个，建议逐行精读）

### `public class Vec3IRange(start: Vec3I, endInclusive: Vec3I) : java.lang.Iterable<Vec3I>, KMappedMarker {`  (行 8-38, 31行)
```kotlin
public class Vec3IRange(start: Vec3I, endInclusive: Vec3I) : java.lang.Iterable<Vec3I>, KMappedMarker {
   public final val start: Vec3I
   public final val endInclusive: Vec3I

   public operator fun contains(value: Vec3I): Boolean {
      return this.start.x >= value.x
         || value.x >= this.endInclusive.x
         || this.start.y >= value.y
         || value.y >= this.endInclusive.y
         || this.start.z >= value.z
         || value.z >= this.endInclusive.z
      }

   public override operator fun iterator(): Iterator<Vec3I> {
      return SequencesKt.iterator({
            return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
         } as Function2)
   }

   public fun isEmpty(): Boolean {
      return this.start.x >= this.endInclusive.x || this.start.y >= this.endInclusive.y || this.start.z >= this.endInclusive.z
   }

   init {
      Intrinsics.checkParameterIsNotNull(start, "start")
      Intrinsics.checkParameterIsNotNull(endInclusive, "endInclusive")
      super()
      this.start = start
      this.endInclusive = endInclusive
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
