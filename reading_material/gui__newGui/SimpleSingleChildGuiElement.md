# 精读材料: SimpleSingleChildGuiElement
> 源文件: asm/gui/newGui/SimpleSingleChildGuiElement.kt  总行数: 28

## 类声明
```
public class SimpleSingleChildGuiElement(size: Vec2D) : SingleChildGuiElement {
public open var child: GuiElement?
internal final set

public open var size: Vec2D
internal final set

```

## 算法密集方法（1个，建议逐行精读）

### `public class SimpleSingleChildGuiElement(size: Vec2D) : SingleChildGuiElement {`  (行 6-27, 22行)
```kotlin
public class SimpleSingleChildGuiElement(size: Vec2D) : SingleChildGuiElement {
   public open var child: GuiElement?
      internal final set

   public open var size: Vec2D
      internal final set

   public override fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {
      return if (this.getBackGroundColor() == -1
            && this.getChild()
               == null)
         null
         else
         super.convertPosFromOutToLocal(pos)
      }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      super()
      this.size = size
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
