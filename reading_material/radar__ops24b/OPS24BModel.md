# 精读材料: OPS24BModel
> 源文件: asm/radar/ops24b/OPS24BModel.kt  总行数: 38

## 类声明
```
public class OPS24BModel : DirectionModelParallelLoad<TileOPS24B> {
private final lateinit var res: ResourceLocation
private final lateinit var OPS24b: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileOPS24B) {` (行28)
- `private fun renderB() {` (行34)
