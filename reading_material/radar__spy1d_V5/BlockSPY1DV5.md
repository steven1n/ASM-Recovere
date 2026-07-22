# 精读材料: BlockSPY1DV5
> 源文件: asm/radar/spy1d_V5/BlockSPY1DV5.kt  总行数: 174

## 算法密集方法（2个，建议逐行精读）

### `public fun getBoxes(x: Int, y: Int, z: Int, facing: EnumFacing): Sequence<AxisAlignedBB> {`  (行 80-89, 10行)
```kotlin
   public fun getBoxes(x: Int, y: Int, z: Int, facing: EnumFacing): Sequence<AxisAlignedBB> {
      return SequencesKt.map(CollectionsKt.asSequence(boxes), { it: AxisAlignedBB ->
            val var10000: AxisAlignedBB = KotlinUtil.convertSouthFrontAABBWithFetchingForBlockCollision(it, facing).func_72329_c().func_72317_d((double)x, (double)y, (double)z)
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            return var10000
         } as Function1)
   }
```

### `public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {`  (行 103-117, 15行)
```kotlin
   public override fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {
val facing: EnumFacing = Tool.INSTANCE.getFacingFromMeta(this.calculateMetaFromPlayer(player))
var var10000: Vec3I
      when (BlockSPY1DV5$WhenMappings.$EnumSwitchMapping$0[facing.ordinal()]) {
         1 -> var10000 = Vec3I(-1, 2, -1)
         2 -> var10000 = Vec3I(1, 2, 1)
         3 -> var10000 = Vec3I(-1, 2, 1)
         4 -> var10000 = Vec3I(1, 2, -1)
         else -> throw IllegalStateException(
               "invalid facing".toString()
            ) as java.lang.Throwable
      }

      return TuplesKt.to(this.getBoxes(0, 0, 0, facing), var10000)
   }
```

## 简单方法（13个，getter/setter/短方法，折叠）
- `public override fun getInfo(world: IBlockAccess, x: Int, y: Int, z: Int): CableConnectableInfo {` (行76)
- `public fun calculateMetaFromPlayer(player: EntityLivingBase): Int {` (行91)
- `public override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {` (行95)
- `public override fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {` (行99)
- `override fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {` (行119)
- `fun func_149743_a(world: World, x: Int, y: Int, z: Int, p_149743_5_: AxisAlignedBB?, p_149743_6_: MutableList<Any>, p_149743_7_: Entity?) {` (行125)
- `fun func_149633_g(world: World, x: Int, y: Int, z: Int): AxisAlignedBB {` (行134)
- `public open fun hasTileEntity(metadata: Int): Boolean {` (行139)
- `fun func_149686_d(): Boolean {` (行143)
- `fun func_149662_c(): Boolean {` (行147)
- `fun func_149915_a(world: World, metadata: Int): TileEntity {` (行151)
- `fun func_149645_b(): Int {` (行155)
- `fun {` (行166)
