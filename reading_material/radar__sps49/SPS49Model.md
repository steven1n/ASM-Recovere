# 精读材料: SPS49Model
> 源文件: asm/radar/sps49/SPS49Model.kt  总行数: 60

## 类声明
```
public class SPS49Model : DirectionModelParallelLoad<TileSPS49> {
private final var res: ResourceLocation?
private final var SPS49: IModelCustom?

@Synchronized
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `protected override fun loadModels() {` (行20)
- `private fun renderB() {` (行28)
- `private fun renderU() {` (行36)
- `protected open fun render(TER: TileSPS49) {` (行49)
