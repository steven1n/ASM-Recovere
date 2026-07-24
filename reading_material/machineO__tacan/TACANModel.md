# 精读材料: TACANModel
> 源文件: asm/machineO/tacan/TACANModel.kt  总行数: 34

## 类声明
```
public class TACANModel : DirectionModelParallelLoad<TileTACAN> {
private final lateinit var res: ResourceLocation
private final lateinit var NORA1: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（2个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileTACAN) {` (行28)
