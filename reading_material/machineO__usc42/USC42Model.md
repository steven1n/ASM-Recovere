# 精读材料: USC42Model
> 源文件: asm/machineO/usc42/USC42Model.kt  总行数: 34

## 类声明
```
public class USC42Model : DirectionModelParallelLoad<TileUSC42> {
private final lateinit var res: ResourceLocation
private final lateinit var NORA1: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（2个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行19)
- `protected open fun render(tile: TileUSC42) {` (行28)
