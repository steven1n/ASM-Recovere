# 精读材料: RadarEntityStatus
> 源文件: asm/radarEntity/RadarEntityStatus.kt  总行数: 32

## 算法密集方法（1个，建议逐行精读）

### `public enum class RadarEntityStatus(id: Int, isVisibleFromRadar: Boolean) {`  (行 3-31, 29行)
```kotlin
public enum class RadarEntityStatus(id: Int, isVisibleFromRadar: Boolean) {
   Found,
   NotFound,
   Lost;

   public final val id: Int
   public final val isVisibleFromRadar: Boolean
   @JvmStatic
   public RadarEntityStatus.Companion Companion = RadarEntityStatus.Companion(null);

   init {
      this.id = id
      this.isVisibleFromRadar = isVisibleFromRadar
   }

   public companion object {
      public fun getRadarEntityStatusFromInt(id: Int): RadarEntityStatus {
         var var10000: RadarEntityStatus
         when (id) {
            0 -> var10000 = RadarEntityStatus.Found
            1 -> var10000 = RadarEntityStatus.NotFound
            2 -> var10000 = RadarEntityStatus.Lost
            else -> throw IllegalArgumentException("RadarEntityStatus getType Argument is Illegal") as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
