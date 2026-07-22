# 精读材料: GuiContainerGuiElement
> 源文件: asm/gui/newGui/GuiContainerGuiElement.kt  总行数: 143

## 类声明
```
public abstract class GuiContainerGuiElement : GuiContainer {
protected final val controllers: MutableList<GuiController?>
private final var offset: Vec2D
private final var prevMouse: Vec2D
private final var eventButton: Int
private final var lastMouseEvent: Long
private final var clickCnt: Int

```

## 算法密集方法（3个，建议逐行精读）

### `open fun func_73876_c() {`  (行 51-69, 19行)
```kotlin
   open fun func_73876_c() {
      val wheel: Int = Mouse.getDWheel()
      if (wheel != 0) {
         this.getContainerImpl().mouseScroll(this.prevMouse, (double)wheel)
      }

      this.tick()
      val var3: java.util.Iterator = this.controllers.iterator()

      while (var3.hasNext()) {
         val controller: GuiController = var3.next() as GuiController
         if (controller != null) {
            controller.tick()
         }
      }

      this.getContainerImpl().tick(this.prevMouse)
      super.func_73876_c()
   }
```

### `open fun func_146274_d() {`  (行 74-101, 28行)
```kotlin
   open fun func_146274_d() {
      val pos: Vec2D = this.getMousePos()
      val button: Int = Mouse.getEventButton()
      this.handleInputVanilla(pos, button)
      if (Mouse.getEventButtonState()) {
         this.getContainerImpl().mouseDown(pos, button)
      } else if (button == -1) {
         if (!this.getContainerImpl().getHovering()
            && this.getContainerImpl().convertPosFromOutToLocal(pos)
               != null) {
            this.getContainerImpl().mouseEnter(pos)
         }

         if (!this.getContainerImpl().mouseMoveAnywhere(this.prevMouse, pos.minus(this.prevMouse))) {
            this.getContainerImpl().mouseMove(this.prevMouse, pos.minus(this.prevMouse))
         }

         if (this.getContainerImpl().getHovering()
            && this.getContainerImpl().convertPosFromOutToLocal(pos)
               == null) {
            this.getContainerImpl().mouseLeave(this.prevMouse)
         }

         this.prevMouse = pos
      } else if (!this.getContainerImpl().mouseUpAnywhere(this.prevMouse, button)) {
         this.getContainerImpl().mouseUp(this.prevMouse, button)
      }
   }
```

### `private fun handleInputVanilla(posIn: Vec2D, button: Int) {`  (行 103-126, 24行)
```kotlin
   private fun handleInputVanilla(posIn: Vec2D, button: Int) {
      val pos: Vec2D = posIn.plus(this.offset)
      if (Mouse.getEventButtonState()) {
         if (this.field_146297_k.field_71474_y.field_85185_A && this.clickCnt++ > 0) {
            return
         }

         this.eventButton = button
         this.lastMouseEvent = Minecraft.func_71386_F()
         this.func_73864_a((int)pos.x, (int)pos.y, this.eventButton)
      } else if (button != -1) {
         if (this.field_146297_k.field_71474_y.field_85185_A) {
            this.clickCnt += -1
            if (this.clickCnt > 0) {
               return
            }
         }

         this.eventButton = -1
         this.func_146286_b((int)pos.x, (int)pos.y, button)
      } else if (this.eventButton != -1 && this.lastMouseEvent > 0L) {
         this.func_146273_a((int)pos.x, (int)pos.y, this.eventButton, Minecraft.func_71386_F() - this.lastMouseEvent)
      }
   }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `open fun func_146280_a(mc: Minecraft?, width: Int, height: Int) {` (行23)
- `open fun func_73866_w_() {` (行28)
- `private fun getMousePos(): Vec2D {` (行37)
- `protected open fun tick() {` (行71)
- `open fun func_146976_a(p_146976_1_: Float, p_146976_2_: Int, p_146976_3_: Int) {` (行128)
- `open fun GuiContainerGuiElement(container: Container) {` (行135)
