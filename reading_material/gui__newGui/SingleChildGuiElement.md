# 精读材料: SingleChildGuiElement
> 源文件: asm/gui/newGui/SingleChildGuiElement.kt  总行数: 143

## 类声明
```
public abstract class SingleChildGuiElement : GuiElement {
public final var backGroundColor: Int = -1
internal set

protected abstract val child: GuiElement?

```

## 算法密集方法（1个，建议逐行精读）

### `protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {`  (行 70-117, 48行)
```kotlin
   protected override fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {
      var var10000: GuiElement = this.getChild()
      if (var10000 != null) {
         if (!var10000.getHovering()) {
            val movedPos: Vec2D = mouseAt.plus(movement)
            var10000 = this.getChild()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.convertPosFromOutToLocal(movedPos)
               != null) {
               var10000 = this.getChild()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.mouseEnter(movedPos)
            }
         }
      }

      var10000 = this.getChild()
      if (var10000 != null) {
         var10000.mouseMove(mouseAt, movement)
      }

      var10000 = this.getChild()
      if (var10000 != null) {
         if (var10000.getHovering()) {
            val var5: Vec2D = mouseAt.plus(movement)
            var10000 = this.getChild()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            if (var10000.convertPosFromOutToLocal(var5)
               == null) {
               var10000 = this.getChild()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.mouseLeave(mouseAt)
            }
         }
      }
   }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `private fun drawBackGround() {` (行14)
- `protected override fun drawInternal() {` (行26)
- `protected override fun tickInternal(mouseAt: Vec2D?) {` (行37)
- `protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {` (行44)
- `protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {` (行50)
- `protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {` (行56)
- `protected override fun mouseUpInternal(mouseAt: Vec2D, button: Int) {` (行63)
- `protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {` (行119)
- `protected override fun mouseLeaveInternal(mouseAt: Vec2D) {` (行131)
