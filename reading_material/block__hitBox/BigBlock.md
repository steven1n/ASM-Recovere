# 精读材料: BigBlock
> 源文件: asm/block/hitBox/BigBlock.kt  总行数: 31

## 类声明
```
public abstract class BigBlock : Block, IBigBlock {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `public abstract override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {` (行13)
- `open fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {` (行16)
- `open fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {` (行21)
- `open fun BigBlock(material: Material) {` (行26)
