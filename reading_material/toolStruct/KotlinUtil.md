# 精读材料: KotlinUtil
> 源文件: asm/toolStruct/KotlinUtil.kt  总行数: 295

## 算法密集方法（3个，建议逐行精读）

### `public fun AxisAlignedBB.convertSouthFrontAABBWithFetchingForBlockCollision(facing: EnumFacing): AxisAlignedBB {`  (行 132-147, 16行)
```kotlin
public fun AxisAlignedBB.convertSouthFrontAABBWithFetchingForBlockCollision(facing: EnumFacing): AxisAlignedBB {
   var minVec: Vec3D = Vec3D(
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72340_a,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72338_b,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72339_c
   )
   var maxVec: Vec3D = Vec3D(
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72336_d,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72337_e,
      `$this$convertSouthFrontAABBWithFetchingForBlockCollision`.field_72334_f
   )
   minVec = UtilKt.rotateFromSouthAroundBlockCenter(minVec, facing)
   maxVec = UtilKt.rotateFromSouthAroundBlockCenter(maxVec, facing)
   val var10000: AxisAlignedBB = AxisAlignedBB.func_72330_a(minVec.x, minVec.y, minVec.z, maxVec.x, maxVec.y, maxVec.z)
   return KotlinUtil.normalization(var10000)
}
```

### `public fun AxisAlignedBB.normalization(): AxisAlignedBB {`  (行 149-170, 22行)
```kotlin
public fun AxisAlignedBB.normalization(): AxisAlignedBB {
   var mintemp: Double = 0.0
   if (`$this$normalization`.field_72336_d < `$this$normalization`.field_72340_a) {
      mintemp = `$this$normalization`.field_72336_d
      `$this$normalization`.field_72336_d = `$this$normalization`.field_72340_a
      `$this$normalization`.field_72340_a = mintemp
   }

   if (`$this$normalization`.field_72337_e < `$this$normalization`.field_72338_b) {
      mintemp = `$this$normalization`.field_72337_e
      `$this$normalization`.field_72337_e = `$this$normalization`.field_72338_b
      `$this$normalization`.field_72338_b = mintemp
   }

   if (`$this$normalization`.field_72334_f < `$this$normalization`.field_72339_c) {
      mintemp = `$this$normalization`.field_72334_f
      `$this$normalization`.field_72334_f = `$this$normalization`.field_72339_c
      `$this$normalization`.field_72339_c = mintemp
   }

   return `$this$normalization`
}
```

### `public final get() {`  (行 229-250, 22行)
```kotlin
   public final get() {
      if (`$this$currentWorld`.side == null) {
         Intrinsics.throwNpe()
      }

      var var1: World
      when (KotlinUtil$WhenMappings.$EnumSwitchMapping$0[`$this$currentWorld`.side.ordinal()]) {
         1 -> {
            var1 = `$this$currentWorld`.getServerHandler()
               .field_147369_b
               .field_70170_p
         }
         2 -> {
            val var10000: WorldClient = Minecraft.func_71410_x()
               .field_71441_e
            var1 = var10000 as World
         }
         else -> throw NoWhenBranchMatchedException()
      }

      return var1
   }
```

## 简单方法（29个，getter/setter/短方法，折叠）
- `public fun World.getEntitiesWithinAABBExcludingTheEntity(theEntity: Entity, box: AxisAlignedBB): List<Entity> {` (行37)
- `public fun World.getLoadedEntitiesList(): List<Entity> {` (行46)
- `public fun AxisAlignedBB.expand(size: Double): AxisAlignedBB {` (行54)
- `public final get() {` (行60)
- `public final get() {` (行66)
- `public final get() {` (行72)
- `public final get() {` (行78)
- `public fun IBlockAccess.getTileEntity(vec: Vec3I): TileEntity? {` (行83)
- `public fun IBlockAccess.getBlock(vec: Vec3I): Block {` (行87)
- `public fun World.setTileEntity(vec: Vec3I, te: TileEntity?) {` (行92)
- `public fun World.setBlock(vec: Vec3I, block: Block): Boolean {` (行96)
- `public fun <T> T.getNearCable(): Sequence<TileCable> where T : TileEntity, T : ICableConnectableTile {` (行100)
- `public fun ICableConnectableTile.canConnect(update: ICableConnectableTile): Boolean {` (行106)
- `public fun ICableConnectableTile.getConnectableSignal(update: ICableConnectableTile): Sequence<SignalKind> {` (行111)
- `public final get() {` (行118)
- `public fun ICableConnectableBlock.getInfo(tileEntity: TileEntity): CableConnectableInfo {` (行127)
- `public fun Block.setBlockBounds(minX: Double, minY: Double, minZ: Double, maxX: Double, maxY: Double, maxZ: Double) {` (行172)
- `public fun Block.setBlockBounds(aabb: AxisAlignedBB) {` (行176)
- `public final get() {` (行181)
- `public final get() {` (行187)
- `public fun AxisAlignedBB(minX: Double, minY: Double, minZ: Double, maxX: Double, maxY: Double, maxZ: Double): AxisAlignedBB {` (行192)
- `public fun AxisAlignedBB(min: Vec3D, max: Vec3D): AxisAlignedBB {` (行201)
- `public fun Any?.shortHashStr(): String {` (行210)
- `internal fun EntityPlayer.openGui(id: GuiId, world: World, x: Int, y: Int, z: Int) {` (行224)
- `public infix fun ClosedFloatingPointRange<Double>.expand(expand: Double): ClosedFloatingPointRange<Double> {` (行253)
- `public fun Sequence<Int>.bitSetFromIndices(): BitSet {` (行259)
- `public fun FontRenderer.drawCenteredString(string: String, centerX: Double, y: Double, color: Int, shadow: Boolean = true) {` (行271)
- `public fun FontRenderer.drawString(string: String, x: Double, y: Double, color: Int, shadow: Boolean = true) {` (行277)
- `fun {` (行284)
