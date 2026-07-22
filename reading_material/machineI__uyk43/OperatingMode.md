# 精读材料: OperatingMode
> 源文件: asm/machineI/uyk43/OperatingMode.kt  总行数: 43

## 算法密集方法（1个，建议逐行精读）

### `public enum class OperatingMode(memberID: Int, modeName: String) {`  (行 4-42, 39行)
```kotlin
public enum class OperatingMode(memberID: Int, modeName: String) {
   Manual,
   ManualTarget,
   HalfAuto,
   FullAuto,
   BMD;

   public final val memberID: Int
   public final val modeName: String
   @JvmStatic
   public OperatingMode.Companion Companion = OperatingMode.Companion(null);

   public fun isAuto(): Boolean {
      return this === FullAuto || this === HalfAuto
   }

   init {
      this.memberID = memberID
      this.modeName = modeName
   }

   public companion object {
      public fun getOperatingModeFromInt(memberID: Int): OperatingMode {
         var var10000: OperatingMode
         when (memberID) {
            0 -> var10000 = OperatingMode.Manual
            1 -> var10000 = OperatingMode.ManualTarget
            2 -> var10000 = OperatingMode.HalfAuto
            3 -> var10000 = OperatingMode.FullAuto
            4 -> var10000 = OperatingMode.BMD
            else -> throw IllegalArgumentException(
                  StringBuilder().append("Exception  OperatingMode getFromInt : ").append(memberID).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
