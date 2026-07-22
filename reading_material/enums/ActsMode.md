# 精读材料: ActsMode
> 源文件: asm/enums/ActsMode.kt  总行数: 31

## 算法密集方法（1个，建议逐行精读）

### `public enum class ActsMode(memberID: Int) {`  (行 4-30, 27行)
```kotlin
public enum class ActsMode(memberID: Int) {
   Normal,
   ACTS;

   public final val memberID: Int
   @JvmStatic
   public ActsMode.Companion Companion = ActsMode.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getModeFromID(id: Int): ActsMode {
         var var10000: ActsMode
         when (id) {
            1 -> var10000 = ActsMode.Normal
            2 -> var10000 = ActsMode.ACTS
            else -> throw IllegalArgumentException(
                  StringBuilder().append("ActsMode getType Argument is Illegal : ").append(id).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
