# 精读材料: HMLauncherModel
> 源文件: asm/weapon/mk141HMLauncher/HMLauncherModel.kt  总行数: 40

## 类声明
```
public class HMLauncherModel : DirectionModelParallelLoad<TileHMLauncher> {
private final lateinit var texture: ResourceLocation
private final lateinit var model: IModelCustom

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行20)
- `private fun renderB() {` (行29)
- `protected open fun render(tileHMLauncher: TileHMLauncher) {` (行33)
