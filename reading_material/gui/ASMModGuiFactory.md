# 精读材料: ASMModGuiFactory
> 源文件: asm/gui/ASMModGuiFactory.kt  总行数: 25

## 类声明
```
public class ASMModGuiFactory : IModGuiFactory {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `public open fun initialize(minecraftInstance: Minecraft?) {` (行10)
- `public open fun mainConfigGuiClass(): Class<out GuiScreen> {` (行13)
- `public open fun runtimeGuiCategories(): MutableSet<RuntimeOptionCategoryElement>? {` (行17)
- `public open fun getHandlerFor(element: RuntimeOptionCategoryElement?): RuntimeOptionGuiHandler? {` (行21)
