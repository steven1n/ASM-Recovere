# 精读材料: ContainerGuiElement
> 源文件: asm/gui/newGui/ContainerGuiElement.kt  总行数: 199

## 类声明
```
public abstract class ContainerGuiElement : GuiElement {
protected final val children: MutableList<GuiElement> = ArrayList() as java.util.List

public final var backGroundColor: Int = -1
internal set

public final var borderColor: Int
internal set
```

## 算法密集方法（5个，建议逐行精读）

### `private fun drawBackGround() {`  (行 27-44, 18行)
```kotlin
   private fun drawBackGround() {
      GL11.glPushMatrix()
      GL11.glDisable(3553)
      GL11.glLineWidth(1.0F)
      GL11.glColor3ub((byte)(this.backGroundColor ushr 16 and 255), (byte)(this.backGroundColor ushr 8 and 255), (byte)(this.backGroundColor ushr 0 and 255))
      GL11.glBegin(7)
      GL11.glVertex3d(0.0, 0.0, 0.0)
      GL11.glVertex3d(0.0, this.getSize()
            .y, 0.0)
      GL11.glVertex3d(this.getSize()
            .x, this.getSize()
            .y, 0.0)
      GL11.glVertex3d(this.getSize()
            .x, 0.0, 0.0)
      GL11.glEnd()
      GL11.glEnable(3553)
      GL11.glPopMatrix()
   }
```

### `protected override fun drawInternal() {`  (行 59-73, 15行)
```kotlin
   protected override fun drawInternal() {
      if (this.backGroundColor != -1) {
         this.drawBackGround()
      }

      if (this.borderWidth != 0.0F) {
         this.drawBorder()
      }

      val var2: java.util.Iterator = this.children.iterator()

      while (var2.hasNext()) {
         var2.next() as GuiElement.draw()
      }
   }
```

### `protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {`  (行 83-106, 24行)
```kotlin
   protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.children
      var var10000: Boolean
      if (this.children is java.util.Collection
         && this.children.isEmpty()) {
         var10000 = false
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false
               break
            }

            if (var5.next() as GuiElement.mouseUpAnywhere(mouseAt, button)) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }
```

### `protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {`  (行 108-131, 24行)
```kotlin
   protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.children
      var var10000: Boolean
      if (this.children is java.util.Collection
         && this.children.isEmpty()) {
         var10000 = false
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator()

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false
               break
            }

            if (var5.next() as GuiElement.mouseMoveAnywhere(mouseAt, movement)) {
               var10000 = true
               break
            }
         }
      }

      return var10000
   }
```

### `protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {`  (行 145-183, 39行)
```kotlin
   protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {
      var willEnter: GuiElement = null as GuiElement
      val var5: java.util.Iterator = CollectionsKt.asReversedMutable(this.children).iterator()

      while (var5.hasNext()) {
         val child: GuiElement = var5.next() as GuiElement
         val movedPos: Vec2D = mouseAt.plus(movement)
         if (child.convertPosFromOutToLocal(movedPos)
            != null) {
            if (this.hoveringElement != child) {
               if (this.hoveringElement != null) {
                  this.hoveringElement.mouseLeave(mouseAt)
               }

               child.mouseEnter(movedPos)
               willEnter = child
               this.hoveringElement = null as GuiElement
            }
            break
         }
      }

      if (this.hoveringElement != null) {
         val var14: GuiElement = this.hoveringElement
         if (this.hoveringElement.convertPosFromOutToLocal(mouseAt.plus(movement))
            == null) {
            var14.mouseLeave(mouseAt)
            this.hoveringElement = null as GuiElement
         }
      }

      if (this.hoveringElement != null) {
         this.hoveringElement.mouseMove(mouseAt, movement)
      }

      if (willEnter != null) {
         this.hoveringElement = willEnter
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `protected fun addElement(element: GuiElement) {` (行23)
- `private fun drawBorder() {` (行46)
- `protected override fun tickInternal(mouseAt: Vec2D?) {` (行75)
- `protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {` (行133)
- `protected override fun mouseUpInternal(mouseAt: Vec2D, button: Int) {` (行139)
- `protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {` (行185)
- `protected override fun mouseLeaveInternal(mouseAt: Vec2D) {` (行191)
