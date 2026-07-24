# 精读材料: FCS2Model
> 源文件: asm/machineO/fcS2/FCS2Model.kt  总行数: 49

## 类声明
```
public class FCS2Model : DirectionModelParallelLoad<TileFCS2> {
private final lateinit var texture: ResourceLocation
private final lateinit var FCS2b: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行20)
- `protected open fun render(tile: TileFCS2) {` (行29)
- `private fun renderB() {` (行41)
- `private fun renderP() {` (行45)
