# 精读材料: CellMissileStatus
> 源文件: asm/weapon/vls/CellMissileStatus.kt  总行数: 30

## 算法密集方法（1个，建议逐行精读）

### `public enum class CellMissileStatus(memberID: Int) {`  (行 3-29, 27行)
```kotlin
public enum class CellMissileStatus(memberID: Int) {
   NONE,
   Lunch,
   Lunched,
   STARE,
   Explode;

   public final val memberID: Int
   @JvmStatic
   public CellMissileStatus.Companion Companion = CellMissileStatus.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun newCellMissileStatus(size: Int): Array<CellMissileStatus> {
         val var2: Array<CellMissileStatus> = arrayOfNulls(size)

         repeat(size) { var3 ->
            var2[var3] = CellMissileStatus.NONE
         }

         return var2
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
