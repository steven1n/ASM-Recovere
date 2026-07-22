# 精读材料: SimpleContainerGuiElement
> 源文件: asm/gui/newGui/SimpleContainerGuiElement.kt  总行数: 21

## 类声明
```
public class SimpleContainerGuiElement(size: Vec2D) : ContainerGuiElement {
public open var size: Vec2D
internal final set

```

## 算法密集方法（1个，建议逐行精读）

### `public class SimpleContainerGuiElement(size: Vec2D) : ContainerGuiElement {`  (行 6-20, 15行)
```kotlin
public class SimpleContainerGuiElement(size: Vec2D) : ContainerGuiElement {
   public open var size: Vec2D
      internal final set

   public operator fun <T : GuiElement> T.unaryPlus(): T {
      this.addElement(`$this$unaryPlus`)
      return (T)`$this$unaryPlus`
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      super()
      this.size = size
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
