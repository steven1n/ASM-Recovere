# 精读材料: ProgressBar
> 源文件: asm/gui/newGui/ProgressBar.kt  总行数: 74

## 类声明
```
public class ProgressBar(size: Vec2D, radioGetter: () -> Double, fromLeft: Boolean = false) : GuiElement {
public final var zeroFillColor: Int
internal set

public final var progressBarColor: Int
internal set

public final var borderColor: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class ProgressBar(size: Vec2D, radioGetter: () -> Double, fromLeft: Boolean = false) : GuiElement {`  (行 9-73, 65行)
```kotlin
public class ProgressBar(size: Vec2D, radioGetter: () -> Double, fromLeft: Boolean = false) : GuiElement {
   public final var zeroFillColor: Int
      internal set

   public final var progressBarColor: Int
      internal set

   public final var borderColor: Int
      internal set

   public open val size: Vec2D

   public final var radioGetter: () -> Double
      internal set

   public final var fromLeft: Boolean
      internal set

   protected override fun drawInternal() {
      val barSize: Double = this.radioGetter.invoke() as java.lang.Number.doubleValue()
         * this.getSize()
            .x
         GL11.glDisable(3553)
      GL11.glBegin(7)
      if (barSize == 0.0) {
         GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.zeroFillColor)
         GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      } else if (this.fromLeft) {
         GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.progressBarColor)
         GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), Vec2D(
               barSize,
               this.getSize()
                  .y
            ))
      } else {
         GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.progressBarColor)
         GLTool.INSTANCE.squareVertex(Vec2D(
               this.getSize()
                     .x
                  - barSize,
               0.0
            ), this.getSize())
      }

      GL11.glEnd()
      GL11.glLineWidth(1.0F * (float)GuiElement.Companion.getGuiScale())
      GL11.glBegin(2)
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.borderColor)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      Intrinsics.checkParameterIsNotNull(radioGetter, "radioGetter")
      super()
      this.size = size
      this.radioGetter = radioGetter
      this.fromLeft = fromLeft
      this.zeroFillColor = 16777215
      this.progressBarColor = 16777215
      this.borderColor = 16777215
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
