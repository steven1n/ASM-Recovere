# 精读材料: IBigBlock
> 源文件: asm/block/hitBox/IBigBlock.kt  总行数: 19

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public abstract fun getHitBoxes(stack: ItemStack, player: EntityLivingBase): Pair<Sequence<AxisAlignedBB>, Vec3I> {` (行10)
- `public abstract fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {` (行13)
- `public abstract fun getHitBoxes(world: World, base: Vec3I, meta: Int): Sequence<AxisAlignedBB> {` (行16)
