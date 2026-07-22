# 精读材料: Link11Mode
> 源文件: asm/toolStruct/Link11Mode.kt  总行数: 38

## 算法密集方法（1个，建议逐行精读）

### `public enum class Link11Mode(debugTypeId: Int) {`  (行 4-37, 34行)
```kotlin
public enum class Link11Mode(debugTypeId: Int) {
   Open,
   Join,
   Single,
   NotConnect;

   public final val debugTypeId: Int
   @JvmStatic
   public Link11Mode.Companion Companion = Link11Mode.Companion(null);

   init {
      this.debugTypeId = debugTypeId
   }

   public companion object {
      public fun getDebugTypeFromInt(modeID: Int): Link11Mode {
         var var10000: Link11Mode
         when (modeID) {
            0 -> throw IllegalStateException(
                  "Link11Mode input 0".toString()
               ) as java.lang.Throwable
            1 -> var10000 = Link11Mode.Open
            2 -> var10000 = Link11Mode.Join
            3 -> var10000 = Link11Mode.Single
            4 -> var10000 = Link11Mode.NotConnect
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Link11Mode getType Argument is Illegal : ").append(modeID).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
