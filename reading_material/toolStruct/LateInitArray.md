# 精读材料: LateInitArray
> 源文件: asm/toolStruct/LateInitArray.kt  总行数: 93

## 类声明
```
public class LateInitArray<T> private constructor(vararg array: Any) : Serializable, java.lang.Iterable<T>, KMappedMarker {
@PublishedApi
internal final val array: Array<Any?>

```

## 算法密集方法（1个，建议逐行精读）

### `public class LateInitArray<T> private constructor(vararg array: Any) : Serializable, java.lang.Iterable<T>, KMappedMarker {`  (行 9-92, 84行)
```kotlin
public class LateInitArray<T> private constructor(vararg array: Any) : Serializable, java.lang.Iterable<T>, KMappedMarker {
   @PublishedApi
   internal final val array: Array<Any?>

   public operator fun get(index: Int): Any {
      var var10000: Any = this.array[index]
      if (this.array[index] !is Any) {
         var10000 = null
      }

      if (var10000 != null) {
         return (T)var10000
      } else {
         throw IllegalStateException(
            StringBuilder().append("array[").append(index).append("] not initialized").toString()
         ) as java.lang.Throwable
      }
   }

   public operator fun set(index: Int, value: Any) {
      this.array[index] = value
   }

   public final val size: Int
      public final get() {
         return this.array.length
      }


   public override inline operator fun iterator(): Iterator<Any> {
      val var4: Array<Any> = this.getArray()
      val var5: Int = var4.length
      var var6: Int = 0

      var var10000: Boolean
      while (true) {
         if (var6 >= var5) {
            var10000 = false
            break
         }

         if (var4[var6] == null) {
            var10000 = true
            break
         }

         var6++
      }

      if (var10000) {
         throw IllegalStateException("some array element not initialized") as java.lang.Throwable
      } else {
         val var10: java.util.Iterator = ArrayIteratorKt.iterator(this.getArray())
         if (var10 == null) {
            throw TypeCastException("null cannot be cast to non-null type kotlin.collections.Iterator<T>")
         } else {
            return var10
         }
      }
   }

   public fun isInited(index: Int): Boolean {
      return this.array[index] != null
   }

   public inline fun forEach(block: (Any) -> Unit) {
      val var5: Array<Any> = this.getArray()
      val var6: Int = var5.length

      repeat(var6) { var7 ->
         val it: Any = var5[var7]
         if (var5[var7] == null) {
            throw TypeCastException("null cannot be cast to non-null type T")
         }

         block.invoke(it)
      }
   }

   init {
      this.array = array
   }

   public constructor(size: Int) : this(arrayOfNulls(size))}
```

## 简单方法（0个，getter/setter/短方法，折叠）
