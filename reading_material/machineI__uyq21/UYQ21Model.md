# 精读材料: UYQ21Model
> 源文件: asm/machineI/uyq21/UYQ21Model.kt  总行数: 45

## 类声明
```
public class UYQ21Model : DirectionModelParallelLoad<TileUYQ21> {
private final lateinit var tON: ResourceLocation
private final lateinit var tOFF: ResourceLocation
private final lateinit var control: MetasequoiaObject

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（2个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行21)
- `protected open fun render(tile: TileUYQ21) {` (行30)
