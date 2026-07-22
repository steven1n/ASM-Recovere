# 精读材料: ComplexClientRadarEntityData
> 源文件: asm/radarEntity/client/ComplexClientRadarEntityData.kt  总行数: 193

## 类声明
```
public class ComplexClientRadarEntityData private constructor(entityName: String,
status: RadarEntityStatus,
trNo: Int,
posBuff0: Vec3D,
posBuff1: Vec3D,
timeBuff1: Int,
entityEntityTrackList: Set<Int>,
ally: Ally
```

## 算法密集方法（4个，建议逐行精读）

### `public ComplexClientRadarEntityData.Companion Companion = ComplexClientRadarEntityData.Companion(null);`  (行 45-85, 41行)
```kotlin
   public ComplexClientRadarEntityData.Companion Companion = ComplexClientRadarEntityData.Companion(null);

   protected override fun updateValuesFromERA() {
      if (this.entityList != null) {
         val `$this$filterIsInstanceTo$iv$iv`: java.util.Iterator = this.entityList.iterator()

         while (`$this$filterIsInstanceTo$iv$iv`.hasNext()) {
            `$this$filterIsInstanceTo$iv$iv`.next() as SingleClientRadarEntityData.setRegisterComplex$ASM__1_7_10_(null as ComplexClientRadarEntityData)
         }
      }

      var var22: java.lang.Iterable = this.entityEntityTrackList
      val var25: ClientEntityRadarAccess = this.getErAccess()
      val var32: java.util.Collection = ArrayList()
      val var9: java.util.Iterator = var22.iterator()

      while (var9.hasNext()) {
         val var10000: Any = var25.getEntityDataFromTrack(var9.next() as java.lang.Number.intValue())
         if (var10000 != null) {
            var32.add(var10000)
         }
      }

      var22 = var32 as java.util.List
      val `destination$iv$ivx`: java.util.Collection = ArrayList()
      val var35: java.util.Iterator = var22.iterator()

      while (var35.hasNext()) {
         val var36: Any = var35.next()
         if (var36 is SingleClientRadarEntityData) {
            `destination$iv$ivx`.add(var36)
         }
      }

      this.entityList = CollectionsKt.toSet(`destination$iv$ivx` as java.util.List)
      val var27: java.util.Iterator = this.entityList.iterator()

      while (var27.hasNext()) {
         var27.next() as SingleClientRadarEntityData.setRegisterComplex$ASM__1_7_10_(this)
      }
   }
```

### `public constructor(baseData: ComplexServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(baseData, "baseData") {`  (行 119-134, 16行)
```kotlin
   public constructor(baseData: ComplexServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(baseData, "baseData") {
      val var10001: java.lang.String = baseData.getEntityName()
      val var10002: RadarEntityStatus = baseData.getStatus()
      val var10003: Int = baseData.getTrNo()
      val var10004: Vec3D = baseData.getEntityPos()
      val var10005: Vec3D = baseData.getEntityPosBuff1()
      val `$this$map$iv`: java.lang.Iterable = baseData.entityList
      val var17: Int = baseData.getTimeBuff1()
      val `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10))

      for (`item$iv$iv` in `$this$map$iv`) {
         `destination$iv$iv`.add((`item$iv$iv` as SingleServerRadarEntityData).getTrNo())
      }

      this(var10001, var10002, var10003, var10004, var10005, var17, CollectionsKt.toSet(`destination$iv$iv`), baseData.ally)
   }
```

### `internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): ComplexClientRadarEntityData {`  (行 137-154, 18行)
```kotlin
      internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): ComplexClientRadarEntityData {
         val ally: DataInput = input
         val var23: java.util.Collection = LinkedHashSet()
         val `size$iv`: Int = input.readInt()
         var var24: Int = 0

         for (var15 in `size$iv`..var24) {
            var23.add(Integer.valueOf(ally.readInt()))
         }

         val entityEntityTrackList: java.util.Set = var23 as java.util.Set
         val var10000: Ally = Ally.Companion.getFFFromInt(input.readByte())
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return ComplexClientRadarEntityData(entityName, status, trNo, posBuff0, posBuff1, timeBuff1, entityEntityTrackList, var10000, null)
      }
```

### `internal fun fromRecording(from: RecordingRadarEntity): ComplexClientRadarEntityData {`  (行 156-190, 35行)
```kotlin
      internal fun fromRecording(from: RecordingRadarEntity): ComplexClientRadarEntityData {
         val var10000: ComplexClientRadarEntityData = ComplexClientRadarEntityData
         val var10002: java.lang.String = from.getName()
         val var10003: RadarEntityStatus = from.getStatus()
         val var10004: Int = from.getTrackNo()
         val var10005: Vec3D = Vec3D(
            from.getPosX(),
            from.getPosY(),
            from.getPosZ()
         )
         val var10006: Vec3D = Vec3D(
            from.getPosX()
               - from.getMotionX(),
            from.getPosY(),
            from.getPosZ()
               - from.getMotionZ()
         )
         val var10008: java.util.Set = from.getComplexElements()
         if (var10008 == null) {
            Intrinsics.throwNpe()
         }

         var10000./* $VF: Unable to resugar constructor */<init>(
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            1,
            var10008,
            from.getAlly(),
            null
         )
         return var10000
      }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public open set(value) {` (行30)
- `protected override fun updateCustomData(packet: ClientRadarEntityData) {` (行87)
- `public override fun toString(): String {` (行97)
- `internal fun writeThisData(out: DataOutput) {` (行101)
