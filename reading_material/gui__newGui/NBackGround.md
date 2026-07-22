# 精读材料: NBackGround
> 源文件: asm/gui/newGui/NBackGround.kt  总行数: 30

## 类声明
```
public class NBackGround(sizeX: Int, sizeY: Int) : GuiElement {
public open val size: Vec2D
private final val renderer: EdgeReactRenderer

```

## 算法密集方法（1个，建议逐行精读）

### `public class NBackGround(sizeX: Int, sizeY: Int) : GuiElement {`  (行 10-29, 20行)
```kotlin
public class NBackGround(sizeX: Int, sizeY: Int) : GuiElement {
   public open val size: Vec2D
   private final val renderer: EdgeReactRenderer

   protected override fun drawInternal() {
      GL11.glColor3d(1.0, 1.0, 1.0)
      val var10000: EdgeReactRenderer = this.renderer
      val var10001: TextureManager = this.getMinecraft().func_110434_K()
      var10000.draw(var10001)
   }

   init {
      this.size = Vec2D(sizeX, sizeY)
      this.renderer = EdgeReactRenderer(sizeX, sizeY, background, 13)
   }

   public companion object {
      private final val background: ResourceLocation
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
