# 精读材料: BigBlockContainer
> 源文件: asm/block/hitBox/BigBlockContainer.kt  总行数: 32

## 类声明
```
public abstract class BigBlockContainer : BlockContainer, IBigBlock {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `public abstract override fun getHitBoxes(stack: ItemStack, base: Vec3I, player: EntityLivingBase): Sequence<AxisAlignedBB> {` (行14)
- `open fun func_149689_a(world: World, x: Int, y: Int, z: Int, player: EntityLivingBase, stack: ItemStack) {` (行17)
- `open fun func_149749_a(world: World, x: Int, y: Int, z: Int, p_149749_5_: Block?, meta: Int) {` (行22)
- `open fun BigBlockContainer(material: Material) {` (行27)
