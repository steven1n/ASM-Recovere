# 精读材料: ClearBoardModel
> 源文件: asm/machineI/cicClearBoard/ClearBoardModel.kt  总行数: 43

## 类声明
```
public class ClearBoardModel : DirectionModelParallelLoad<TileClearBoard> {
private final var tON: ResourceLocation?
private final lateinit var control: Array<MetasequoiaObject>

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（2个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行20)
- `protected open fun render(tile: TileClearBoard) {` (行32)
