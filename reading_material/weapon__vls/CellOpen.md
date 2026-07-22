# 精读材料: CellOpen
> 源文件: asm/weapon/vls/CellOpen.kt  总行数: 58

## 算法密集方法（1个，建议逐行精读）

### `public enum class CellOpen(memberID: Int) {`  (行 5-57, 53行)
```kotlin
public enum class CellOpen(memberID: Int) {
   Opened,
   Open,
   Close,
   Closed;

   public final val memberID: Int
   @JvmStatic
   public CellOpen.Companion Companion = CellOpen.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getType(ordinal: Int): CellOpen {
         var var10000: CellOpen
         when (ordinal) {
            0 -> var10000 = CellOpen.Closed
            1 -> var10000 = CellOpen.Close
            2 -> var10000 = CellOpen.Open
            3 -> var10000 = CellOpen.Opened
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Your input date : ").append(ordinal).append("is not Support").toString()
               ) as java.lang.Throwable
         }

         return var10000
      }

      public fun getTypeList(array: ByteArray): Array<CellOpen> {
         val var2: Int = array.length
         val var3: Array<CellOpen> = arrayOfNulls(array.length)

         repeat(var2) { var4 ->
            var3[var4] = CellOpen.Companion.getType(array[var4])
         }

         return var3
      }

      public fun getByteArray(array: Array<CellOpen>): ByteArray {
         val var2: Int = array.length
         val var3: ByteArray = ByteArray(array.length)

         repeat(var2) { var4 ->
            var3[var4] = (byte)array[var4].getMemberID()
         }

         return var3
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
