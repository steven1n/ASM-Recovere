# 精读材料: BMDRModel
> 源文件: asm/machineO/bmdRUHF/BMDRModel.kt  总行数: 38

## 类声明
```
public class BMDRModel : DirectionModelParallelLoad<TileBMDR> {
private final lateinit var texture: ResourceLocation
private final lateinit var FCS2b: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileBMDR) {` (行28)
- `private fun renderB() {` (行34)
