# 精读材料: TargetKind
> 源文件: asm/radarEntity/TargetKind.kt  总行数: 35

## 算法密集方法（1个，建议逐行精读）

### `public enum class TargetKind(memberID: Int) {`  (行 3-34, 32行)
```kotlin
public enum class TargetKind(memberID: Int) {
   Planes,
   Surface,
   Submarine;

   public final val memberID: Int
   @JvmStatic
   public TargetKind.Companion Companion = TargetKind.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getByYPos(yPos: Double): TargetKind {
         return if (yPos > 70) TargetKind.Planes else (if (yPos >= 60) TargetKind.Surface else TargetKind.Submarine)
      }

      public fun getFromId(memberID: Int): TargetKind {
         var var10000: TargetKind
         when (memberID) {
            2 -> var10000 = TargetKind.Planes
            3 -> var10000 = TargetKind.Surface
            4 -> throw IllegalArgumentException("invalid memberID") as java.lang.Throwable
            5 -> var10000 = TargetKind.Submarine
            else -> throw IllegalArgumentException("invalid memberID") as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
