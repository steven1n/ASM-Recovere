# 精读材料: ClientRadarEntityData
> 源文件: asm/radarEntity/client/ClientRadarEntityData.kt  总行数: 195

## 算法密集方法（3个，建议逐行精读）

### `public fun update(packet: ClientRadarEntityData) {`  (行 111-125, 15行)
```kotlin
   public fun update(packet: ClientRadarEntityData) {
      if (packet.trNo != this.trNo) {
         throw IllegalArgumentException(
            "invalid packet.trNo".toString()
         ) as java.lang.Throwable
      } else {
         this.entityName = packet.entityName
         this.posBuff0 = packet.posBuff0
         this.posBuff1 = packet.posBuff1
         this.timeBuff1 = packet.timeBuff1
         this.status = packet.status
         this.updateCustomData(packet)
         this.updateValuesFromERA()
      }
   }
```

### `public fun writeData(out: DataOutput) {`  (行 130-144, 15行)
```kotlin
   public fun writeData(out: DataOutput) {
      out.writeUTF(this.entityName)
      out.writeByte(this.status.getId())
      out.writeInt(this.trNo)
      UtilKt.writeVec3D(out, this.posBuff0)
      UtilKt.writeVec3D(out, this.posBuff1)
      out.writeInt(this.timeBuff1)
      if (this is ComplexClientRadarEntityData) {
         out.writeByte(0)
         this as ComplexClientRadarEntityData.writeThisData$ASM__1_7_10_(out)
      } else if (this is SingleClientRadarEntityData) {
         out.writeByte(1)
         this as SingleClientRadarEntityData.writeThisData$ASM__1_7_10_(out)
      }
   }
```

### `public fun readData(input: DataInput): ClientRadarEntityData {`  (行 169-192, 24行)
```kotlin
      public fun readData(input: DataInput): ClientRadarEntityData {
val entityName: java.lang.String = input.readUTF()
val status: RadarEntityStatus = RadarEntityStatus.Companion.getRadarEntityStatusFromInt(input.readByte())
val trNo: Int = input.readInt()
val posBuff0: Vec3D = UtilKt.readVec3D(input)
val posBuff1: Vec3D = UtilKt.readVec3D(input)
val timeBuff1: Int = input.readInt()
var var10: ClientRadarEntityData
         when (input.readByte()) {
            0 -> {
               val var11: ComplexClientRadarEntityData.Companion = ComplexClientRadarEntityData.Companion
               var10 = var11.readThisData$ASM__1_7_10_(input, entityName, status, trNo, posBuff0, posBuff1, timeBuff1)
            }
            1 -> {
               val var10000: SingleClientRadarEntityData.Companion = SingleClientRadarEntityData.Companion
               var10 = var10000.readThisData$ASM__1_7_10_(input, entityName, status, trNo, posBuff0, posBuff1, timeBuff1)
            }
            else -> throw IllegalStateException(
                  "invalid tag".toString()
               ) as java.lang.Throwable
         }

         return var10
      }
```

## 简单方法（16个，getter/setter/短方法，折叠）
- `public ClientRadarEntityData.Companion Companion = ClientRadarEntityData.Companion(null);` (行35)
- `public final get() {` (行44)
- `public final get() {` (行51)
- `public final get() {` (行58)
- `public final get() {` (行65)
- `public final get() {` (行71)
- `public final get() {` (行77)
- `public abstract override fun toString(): String {` (行82)
- `public override operator fun equals(other: Any?): Boolean {` (行85)
- `public override fun hashCode(): Int {` (行97)
- `public fun bindFor(era: ClientEntityRadarAccess) {` (行104)
- `protected abstract fun updateValuesFromERA() {` (行108)
- `protected abstract fun updateCustomData(packet: ClientRadarEntityData) {` (行127)
- `private constructor(baseData: ServerRadarEntityData, dummy1: Int)  {` (行146)
- `private constructor(entityName: String, status: RadarEntityStatus, trNo: Int, posBuff0: Vec3D, posBuff1: Vec3D, timeBuff1: Int)  {` (行155)
- `override fun getKind(): TargetKind {` (行164)
