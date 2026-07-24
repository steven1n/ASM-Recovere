# 精读材料: BMDLModel
> 源文件: asm/machineO/bmdL/BMDLModel.kt  总行数: 38

## 类声明
```
public class BMDLModel : DirectionModelParallelLoad<TileBMDL> {
private final lateinit var texture: ResourceLocation
private final lateinit var FCS2b: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileBMDL) {` (行28)
- `private fun renderB() {` (行34)
