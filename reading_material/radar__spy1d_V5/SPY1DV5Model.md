# 精读材料: SPY1DV5Model
> 源文件: asm/radar/spy1d_V5/SPY1DV5Model.kt  总行数: 38

## 类声明
```
public class SPY1DV5Model : DirectionModelParallelLoad<TileSPY1DV5> {
private final lateinit var res: ResourceLocation
private final lateinit var SPY1D: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileSPY1DV5) {` (行28)
- `private fun renderS() {` (行34)
