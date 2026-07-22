# 精读材料: OPS20Model
> 源文件: asm/radar/ops20/OPS20Model.kt  总行数: 38

## 类声明
```
public class OPS20Model : DirectionModelParallelLoad<TileOPS20> {
private final lateinit var res: ResourceLocation
private final lateinit var OPS20b: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileOPS20) {` (行28)
- `private fun renderB() {` (行34)
