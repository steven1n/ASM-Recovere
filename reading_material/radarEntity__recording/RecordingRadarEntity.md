# 精读材料: RecordingRadarEntity
> 源文件: asm/radarEntity/recording/RecordingRadarEntity.kt  总行数: 288

## 算法密集方法（3个，建议逐行精读）

### `public constructor(data: ServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(data, "data") {`  (行 63-141, 79行)
```kotlin
   public constructor(data: ServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(data, "data") {
      var `$this$mapTo$iv`: java.lang.Double = data.entityPos.x
      val var12: Int = data.trNo
      val var13: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10002: Double = var13 ?: 0.0
      `$this$mapTo$iv` = data.entityPos.y
      val var15: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10003: Double = var15 ?: 0.0
      `$this$mapTo$iv` = data.entityPos.z
      val var17: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10004: Double = var17 ?: 0.0
      `$this$mapTo$iv` = data.motion.x
      val var19: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10005: Double = var19 ?: 0.0
      `$this$mapTo$iv` = data.motion.z
      val var21: java.lang.Double = if (!java.lang.Double.isNaN(`$this$mapTo$iv`.doubleValue())) `$this$mapTo$iv` else null
      var var10000: RecordingRadarEntity = this
      var var10001: Int = var12
      var10002 = var10002
      var10003 = var10003
      var10004 = var10004
      var10005 = var10005
      val var10006: Double = var21 ?: 0.0
      val var10007: java.lang.String = data.entityName
      val var10008: Ally = data.ally
      val var10009: RadarEntityStatus = data.status
      var var10010: SingleServerRadarEntityData = data
      if (data !is SingleServerRadarEntityData) {
         var10010 = null
      }

      run label105@{
         var10010 = var10010
         if (var10010 != null) {
            val var107: ComplexServerRadarEntityData = var10010.registerComplex
            if (var107 != null) {
               var108 = var107.getTrNo()
               return@label105
            }
         }

         var108 = null
      }

      var var10011: ComplexServerRadarEntityData = data
      if (data !is ComplexServerRadarEntityData) {
         var10011 = null
      }

      run label111@{
         var10011 = var10011
         if (var10011 != null) {
            val var110: java.util.Set = var10011.entityList
            if (var110 != null) {
               val var33: java.lang.Iterable = var110
               val var39: java.util.Collection = LinkedHashSet()

               for (`item$iv` in var33) {
                  var39.add((`item$iv` as SingleServerRadarEntityData).getTrNo())
               }

               var10000 = this
               var10001 = var12
               var10002 = var10002
               var10003 = var10003
               var10004 = var10004
               var10005 = var10005
               var111 = var39 as java.util.Set
               return@label111
            }
         }

         var111 = null
      }

      var10000./* $VF: Unable to resugar constructor */<init>(
         var10001, var10002, var10003, var10004, var10005, var10006, var10007, var10008, var10009, var108, var111
      )
   }
```

### `public override fun hashCode(): Int {`  (行 207-261, 55行)
```kotlin
   public override fun hashCode(): Int {
      var var10000: Int = this.trackNo * 31
      var var10001: Long = Double.doubleToLongBits(this.posX)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.posY)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.posZ)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.motionX)
      var10000 = (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
      var10001 = Double.doubleToLongBits(this.motionZ)
      return (
               (
                        (
                                 (
                                          (var10000 + (int)(var10001 xor var10001 ushr 32)) * 31
                                             + (
                                                if (this.name != null)
                                                   this.name.hashCode()
                                                   else
                                                   0
                                             )
                                       )
                                       * 31
                                    + (
                                       if (this.ally != null)
                                          this.ally.hashCode()
                                          else
                                          0
                                    )
                              )
                              * 31
                           + (
                              if (this.status != null)
                                 this.status.hashCode()
                                 else
                                 0
                           )
                     )
                     * 31
                  + (
                     if (this.complexTrNo != null)
                        this.complexTrNo.hashCode()
                        else
                        0
                  )
            )
            * 31
         + (
            if (this.complexElements != null)
               this.complexElements.hashCode()
               else
               0
         )
      }
```

### `public override operator fun equals(other: Any?): Boolean {`  (行 263-286, 24行)
```kotlin
   public override operator fun equals(other: Any?): Boolean {
      label41@
      if (this != var1) {
         return var1 is RecordingRadarEntity
            && this.trackNo == (var1 as RecordingRadarEntity).trackNo
            && Double.compare(this.posX, (var1 as RecordingRadarEntity).posX)
               == 0
            && Double.compare(this.posY, (var1 as RecordingRadarEntity).posY)
               == 0
            && Double.compare(this.posZ, (var1 as RecordingRadarEntity).posZ)
               == 0
            && Double.compare(this.motionX, (var1 as RecordingRadarEntity).motionX)
               == 0
            && Double.compare(this.motionZ, (var1 as RecordingRadarEntity).motionZ)
               == 0
            && Intrinsics.areEqual(this.name, (var1 as RecordingRadarEntity).name)
            && Intrinsics.areEqual(this.ally, (var1 as RecordingRadarEntity).ally)
            && Intrinsics.areEqual(this.status, (var1 as RecordingRadarEntity).status)
            && Intrinsics.areEqual(this.complexTrNo, (var1 as RecordingRadarEntity).complexTrNo)
            && Intrinsics.areEqual(this.complexElements, (var1 as RecordingRadarEntity).complexElements)
         } else {
         return true
      }
   }
```

## 简单方法（13个，getter/setter/短方法，折叠）
- `public fun toRadarEntity(): ClientRadarEntityData {` (行38)
- `public operator fun component1(): Int {` (行143)
- `public operator fun component2(): Double {` (行147)
- `public operator fun component3(): Double {` (行151)
- `public operator fun component4(): Double {` (行155)
- `public operator fun component5(): Double {` (行159)
- `public operator fun component6(): Double {` (行163)
- `public operator fun component7(): String {` (行167)
- `public operator fun component8(): Ally {` (行171)
- `public operator fun component9(): RadarEntityStatus {` (行175)
- `public operator fun component10(): Int? {` (行179)
- `public operator fun component11(): Set<Int>? {` (行183)
- `public override fun toString(): String {` (行203)
