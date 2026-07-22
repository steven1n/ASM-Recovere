# 精读材料: ModelBaseParallelLoad
> 源文件: asm/modelLoader/ModelBaseParallelLoad.kt  总行数: 36

## 类声明
```
public abstract class ModelBaseParallelLoad<T extends TileEntity> : ModelBase {
@JvmField
protected final var flagLoadedModel: Boolean
private set

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `public fun render(tile: Any, x: Double, y: Double, z: Double) {` (行13)
- `protected abstract fun loadModels() {` (行25)
- `public fun loadModels_and_setFlag() {` (行28)
- `protected abstract fun render(tile: Any) {` (行33)
