# 精读材料: AutoSizeGuiElement
> 源文件: asm/gui/newGui/AutoSizeGuiElement.kt  总行数: 47

## 类声明
```
public class AutoSizeGuiElement(minimalSize: Vec2D) : ContainerGuiElement {
public open var size: Vec2D
private set

public final var minimalSize: Vec2D
internal set

```

## 算法密集方法（1个，建议逐行精读）

### `public class AutoSizeGuiElement(minimalSize: Vec2D) : ContainerGuiElement {`  (行 6-46, 41行)
```kotlin
public class AutoSizeGuiElement(minimalSize: Vec2D) : ContainerGuiElement {
   public open var size: Vec2D
      private set

   public final var minimalSize: Vec2D
      internal set

   public operator fun <E : GuiElement> E.unaryPlus(): E {
      this.addElement(`$this$unaryPlus`)
      return (E)`$this$unaryPlus`
   }

   public final val elements: MutableList<GuiElement>
      public final get() {
         return this.getChildren()
      }


   protected override fun tickInternal(mouseAt: Vec2D?) {
      var maxWidth: Double = this.minimalSize.x
      var maxHeight: Double = this.minimalSize.y
      val var7: java.util.Iterator = this.getChildren().iterator()

      while (var7.hasNext()) {
         val child: GuiElement = var7.next() as GuiElement
         child.tick(mouseAt)
         val maxPos: Vec2D = child.getOffset().plus(child.getSize())
         maxWidth = Math.max(maxWidth, maxPos.x)
         maxHeight = Math.max(maxHeight, maxPos.y)
      }

      this.size = Vec2D(maxWidth, maxHeight)
   }

   init {
      Intrinsics.checkParameterIsNotNull(minimalSize, "minimalSize")
      super()
      this.minimalSize = minimalSize
      this.size = this.minimalSize
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
