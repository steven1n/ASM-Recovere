# 精读材料: Ally
> 源文件: asm/radarEntity/Ally.kt  总行数: 30

## 算法密集方法（1个，建议逐行精读）

### `public enum class Ally(memberID: Int) {`  (行 3-29, 27行)
```kotlin
public enum class Ally(memberID: Int) {
   Friend,
   Neutral,
   Enemy,
   Unknown;

   public final val memberID: Int
   @JvmStatic
   public Ally.Companion Companion = Ally.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getFFFromInt(ordinal: Int): Ally? {
         when (ordinal) {
            -2 -> return null
            -1 -> return Ally.Enemy
            0 -> return Ally.Unknown
            1 -> return Ally.Neutral
            2 -> return Ally.Friend
            else -> return Ally.Unknown
         }
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
