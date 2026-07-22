# 精读材料: UtilKt
> 源文件: asm/vector/UtilKt.kt  总行数: 164

## 算法密集方法（1个，建议逐行精读）

### `private final val Vec3IOrgin: Vec3I = Vec3I(0, 0, 0)`  (行 12-29, 18行)
```kotlin
private final val Vec3IOrgin: Vec3I = Vec3I(0, 0, 0)

public fun List<Vec3D>.average(): Vec3D {
   var totalX: Double = 0.0
   var totalY: Double = 0.0
   var totalZ: Double = 0.0
   val thisSize: Int = `$this$average`.size()
   val var9: java.util.Iterator = `$this$average`.iterator()

   while (var9.hasNext()) {
      val pos: Vec3D = var9.next() as Vec3D
      totalX += pos.x / thisSize
      totalY += pos.y / thisSize
      totalZ += pos.z / thisSize
   }

   return Vec3D(totalX, totalY, totalZ)
}
```

## 简单方法（23个，getter/setter/短方法，折叠）
- `public fun Vec3D.rotateFromSouthAroundBlockCenter(fetching: EnumFacing): Vec3D {` (行31)
- `public final get() {` (行46)
- `public fun Vec3I.up(): Vec3I {` (行51)
- `public fun Vec3I.down(): Vec3I {` (行55)
- `public fun Vec3I.south(): Vec3I {` (行59)
- `public fun Vec3I.north(): Vec3I {` (行63)
- `public fun Vec3I.east(): Vec3I {` (行67)
- `public fun Vec3I.west(): Vec3I {` (行71)
- `public final get() {` (行76)
- `public operator fun AxisAlignedBB.plus(other: Vec3I): AxisAlignedBB {` (行81)
- `public operator fun AxisAlignedBB.plus(other: Vec3D): AxisAlignedBB {` (行85)
- `public operator fun Vec3I.plus(other: AxisAlignedBB): AxisAlignedBB {` (行89)
- `public operator fun Vec3D.plus(other: AxisAlignedBB): AxisAlignedBB {` (行93)
- `public fun DataInput.readVec3D(): Vec3D {` (行97)
- `public fun DataOutput.writeVec3D(vec: Vec3D) {` (行105)
- `public fun DataInput.readVec3I(): Vec3I {` (行111)
- `public fun DataOutput.writeVec3I(vec: Vec3I) {` (行119)
- `public fun ByteBuf.readVec3D(): Vec3D {` (行125)
- `public fun ByteBuf.writeVec3D(vec: Vec3D) {` (行133)
- `public fun ByteBuf.readVec3I(): Vec3I {` (行139)
- `public fun ByteBuf.writeVec3I(vec: Vec3I) {` (行147)
- `public fun ByteBuf.readUUID(): UUID {` (行153)
- `public fun ByteBuf.writeUUID(vec: UUID) {` (行160)
