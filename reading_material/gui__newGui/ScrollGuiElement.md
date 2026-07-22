# 精读材料: ScrollGuiElement
> 源文件: asm/gui/newGui/ScrollGuiElement.kt  总行数: 258

## 类声明
```
public class ScrollGuiElement(size: Vec2D) : SingleChildGuiElement {
public final var scrollSpeed: Double
internal set

public final var scrollBarWidth: Double
internal set

public final var scrollBarSeparatorColor: Int
```

## 算法密集方法（1个，建议逐行精读）

### `public class ScrollGuiElement(size: Vec2D) : SingleChildGuiElement {`  (行 9-257, 249行)
```kotlin
public class ScrollGuiElement(size: Vec2D) : SingleChildGuiElement {
   public final var scrollSpeed: Double
      internal set

   public final var scrollBarWidth: Double
      internal set

   public final var scrollBarSeparatorColor: Int
      internal set

   public final var scrollBarColor: Int
      internal set

   protected open val child: AutoSizeGuiElement
   private final var dragStartRadio: Double
   public open val size: Vec2D

   public operator fun <T : GuiElement> T.unaryPlus(): T {
      this.getChild().unaryPlus(`$this$unaryPlus`)
      return (T)`$this$unaryPlus`
   }

   public final val elements: MutableList<GuiElement>
      public final get() {
         return this.getChild().getElements()
      }


   protected override fun drawInternal() {
      val cornerLU: Vec2D = Vec2D.Companion.getORIGIN()
      val cornerRD: Vec2D = Vec2D(
         this.getSize()
               .x
            - this.scrollBarWidth,
         this.getSize()
            .y
      )
      GL11.glDisable(3553)
      GL11.glStencilMask(255)
      GL11.glEnable(2960)
      GL11.glClear(1024)
      GL11.glStencilOp(7680, 7681, 7681)
      GL11.glColorMask(false, false, false, false)
      GL11.glDepthMask(false)
      GL11.glStencilFunc(519, 1, 255)
      GL11.glBegin(7)
      GLTool.INSTANCE.squareVertex(cornerLU, cornerRD)
      GL11.glEnd()
      GL11.glStencilMask(0)
      GL11.glColorMask(true, true, true, true)
      GL11.glDepthMask(true)
      GL11.glStencilOp(7680, 7680, 7680)
      GL11.glStencilFunc(514, 1, 255)
      GL11.glEnable(3553)
      super.drawInternal()
      GL11.glDisable(2960)
      if (this.scrollBarWidth != 0.0) {
         this.drawScrollBar()
      }
   }

   private fun drawScrollBar() {
      GL11.glDisable(3553)
      val scrollMax: Double = this.getChild().getSize()
            .y
         - this.getSize()
            .y
         val barRatio: Double = RangesKt.coerceAtMost(this.getSize()
               .y
            / this.getChild().getSize()
               .y, 1.0)
      var topSpaceRatio: Double = -(1 - barRatio)
         * (
            this.getChild().getOffset()
                  .y
               / scrollMax
         )
         if (this.getChild().getOffset()
               .y
            == scrollMax
         && scrollMax == 0.0) {
         topSpaceRatio = 0.0
      }

      GL11.glTranslated(this.getSize()
               .x
            - this.scrollBarWidth, 0.0, 0.0)
      var drawBarWidth: Double = 0.0
      if (this.scrollBarWidth < 3.0) {
         drawBarWidth = this.scrollBarWidth
      } else {
         drawBarWidth = this.scrollBarWidth - 1
         GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.scrollBarSeparatorColor)
         GL11.glTranslated(1.0, 0.0, 0.0)
         GL11.glBegin(7)
         GLTool.INSTANCE.squareVertex(Vec2D(-1, 0), Vec2D(
               0,
               this.getSize()
                  .y
            ))
         GL11.glEnd()
      }

      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.scrollBarColor)
      GL11.glBegin(7)
      GLTool.INSTANCE.squareVertex(Vec2D(
            0,
            topSpaceRatio
               * this.getSize()
                  .y
         ), Vec2D(
            drawBarWidth,
            (topSpaceRatio + barRatio)
               * this.getSize()
                  .y
         ))
      GL11.glEnd()
      GL11.glEnable(3553)
   }

   protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {
      var yOffset: Double = this.getChild().getOffset()
            .y
         + length * this.scrollSpeed
         val scrollMax: Double = this.getChild().getSize()
            .y
         - this.getSize()
            .y
         if (-yOffset > RangesKt.coerceAtLeast(scrollMax, 0.0)) {
         yOffset = -scrollMax
      }

      if (-yOffset < 0) {
         yOffset = 0.0
      }

      this.getChild().setOffset(Vec2D(
            this.getChild().getOffset()
               .x,
            yOffset
         ))
      this.getChild().mouseMove(mouseAt, Vec2D.Companion.getORIGIN())
   }

   protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {
      if (button == 0
         && this.getSize()
                  .x
               - this.scrollBarWidth
            < mouseAt.x) {
         val scrollMax: Double = this.getChild().getSize()
               .y
            - this.getSize()
               .y
            val barRatio: Double = RangesKt.coerceAtMost(this.getSize()
                  .y
               / this.getChild().getSize()
                  .y, 1.0)
         var topSpaceRatio: Double = -(1 - barRatio)
            * (
               this.getChild().getOffset()
                     .y
                  / scrollMax
            )
            if (this.getChild().getOffset()
                  .y
               == scrollMax
            && scrollMax == 0.0) {
            topSpaceRatio = 0.0
         }

         val cursor: Double = mouseAt.y
            / this.getSize()
               .y
            if (cursor >= topSpaceRatio && cursor <= topSpaceRatio + barRatio) {
            this.dragStartRadio = cursor - topSpaceRatio
         } else {
            this.dragStartRadio = barRatio / 2
            this.mouseMoveAnywhereInternal(mouseAt, Vec2D.Companion.getORIGIN())
         }
      } else {
         super.mouseDownInternal(mouseAt, button)
      }
   }

   protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      if (Double.isNaN(this.dragStartRadio)) {
         return super.mouseMoveAnywhereInternal(mouseAt, movement)
      } else {
         val var20: Double = this.getChild().getSize()
               .y
            - this.getSize()
               .y
            val var11: java.lang.Double = Double.valueOf(RangesKt.coerceIn((
                     (mouseAt.y + movement.y)
                           / this.getSize()
                              .y
                        - this.dragStartRadio
                  )
                  / (
                     (double)1
                        - RangesKt.coerceAtMost(this.getSize()
                                 .y
                              / this.getChild().getSize()
                                 .y, 1.0)
                  ), 0.0, 1.0))
         val var10000: java.lang.Double = if (!Double.isNaN(var11.doubleValue()))
            var11
            else
            null
            this.getChild().setOffset(Vec2D(
               this.getChild().getOffset()
                  .x,
               -(
                  (
                        if (var10000 != null)
                           var10000.doubleValue()
                           else
                           0.0
                     )
                     * var20
               )
            ))
         return true
      }
   }

   protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      if (button == 0 && !Double.isNaN(this.dragStartRadio)) {
         this.mouseMoveAnywhereInternal(mouseAt, Vec2D.Companion.getORIGIN())
         this.dragStartRadio = DoubleCompanionObject.INSTANCE.getNaN()
         return true
      } else {
         return super.mouseUpAnywhereInternal(mouseAt, button)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(size, "size")
      super()
      this.size = size
      this.scrollSpeed = 0.01
      this.scrollBarWidth = 5.0
      this.scrollBarSeparatorColor = 13421772
      this.scrollBarColor = 8947848
      this.child = AutoSizeGuiElement(this.size)
      this.dragStartRadio = DoubleCompanionObject.INSTANCE.getNaN()
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
