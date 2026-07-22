# 精读材料: RecordingFrame
> 源文件: asm/radarEntity/recording/RecordingFrame.kt  总行数: 117

## 算法密集方法（1个，建议逐行精读）

### `public override fun hashCode(): Int {`  (行 65-101, 37行)
```kotlin
   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          if (this.removeEntities != null)
                                             this.removeEntities.hashCode()
                                             else
                                             0
                                       )
                                       * 31
                                    + (
                                       if (this.removePoints != null)
                                          this.removePoints.hashCode()
                                          else
                                          0
                                    )
                              )
                              * 31
                           + (
                              if (this.addEntities != null)
                                 this.addEntities.hashCode()
                                 else
                                 0
                           )
                     )
                     * 31
                  + (
                     if (this.updateEntities != null)
                        this.updateEntities.hashCode()
                        else
                        0
                  )
            )
            * 31
         + (if (this.updatePoints != null) this.updatePoints.hashCode() else 0)
      }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public operator fun component1(): List<Int> {` (行31)
- `public operator fun component2(): List<String> {` (行35)
- `public operator fun component3(): List<RecordingRadarEntity> {` (行39)
- `public operator fun component4(): List<RecordingRadarEntity> {` (行43)
- `public operator fun component5(): List<RecordingPoint> {` (行47)
- `public override fun toString(): String {` (行61)
- `public override operator fun equals(other: Any?): Boolean {` (行103)
