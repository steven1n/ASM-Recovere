# 精读材料: SingleClientRadarEntityData
> 源文件: asm/radarEntity/client/SingleClientRadarEntityData.kt  总行数: 152

## 类声明
```
public class SingleClientRadarEntityData private constructor(entityName: String,
status: RadarEntityStatus,
trNo: Int,
posBuff0: Vec3D,
posBuff1: Vec3D,
timeBuff1: Int,
ally: Ally,
registerComplexTrackNo: Int?
```

## 算法密集方法（2个，建议逐行精读）

### `internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): SingleClientRadarEntityData {`  (行 107-125, 19行)
```kotlin
      internal fun readThisData(input: DataInput, entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int): SingleClientRadarEntityData {
         val var10000: Ally = Ally.Companion.getFFFromInt(input.readByte())
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val var10: Int = Integer.valueOf(input.readInt())
         return SingleClientRadarEntityData(
            entityName,
            status,
            trNo,
            posBuff0,
            posBuff1,
            timeBuff1,
            var10000,
            if (var10.intValue() != -1) var10 else null,
            null
         )
      }
```

### `public fun fromRecording(from: RecordingRadarEntity): SingleClientRadarEntityData {`  (行 127-149, 23行)
```kotlin
      public fun fromRecording(from: RecordingRadarEntity): SingleClientRadarEntityData {
         return SingleClientRadarEntityData(
            from.getName(),
            from.getStatus(),
            from.getTrackNo(),
            Vec3D(
               from.getPosX(),
               from.getPosY(),
               from.getPosZ()
            ),
            Vec3D(
               from.getPosX()
                  - from.getMotionX(),
               from.getPosY(),
               from.getPosZ()
                  - from.getMotionZ()
            ),
            1,
            from.getAlly(),
            from.getComplexTrNo(),
            null
         )
      }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `public open set(value) {` (行25)
- `protected override fun updateValuesFromERA() {` (行48)
- `public override fun toString(): String {` (行59)
- `protected override fun updateCustomData(packet: ClientRadarEntityData) {` (行63)
- `internal fun writeThisData(out: DataOutput) {` (行73)
- `public constructor(baseData: SingleServerRadarEntityData) : Intrinsics.checkParameterIsNotNull(baseData, "baseData") {` (行92)
