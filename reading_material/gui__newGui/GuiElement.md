# 精读材料: GuiElement
> 源文件: asm/gui/newGui/GuiElement.kt  总行数: 254

## 类声明
```
public abstract class GuiElement {
public final var offset: Vec2D = Vec2D(0.0, 0.0)
internal set

public final var visible: Boolean = true
```

## 算法密集方法（3个，建议逐行精读）

### `public final get() {`  (行 22-51, 30行)
```kotlin
      public final get() {
         if (this.visible) {
            val `$this$all$iv`: java.lang.Iterable = this.groups
            var var10000: Boolean
            if (this.groups is java.util.Collection
               && this.groups.isEmpty()) {
               var10000 = true
            } else {
               val var3: java.util.Iterator = `$this$all$iv`.iterator()

               while (true) {
                  if (!var3.hasNext()) {
                     var10000 = true
                     break
                  }

                  if (!var3.next() as GuiElementGroup.getVisible()) {
                     var10000 = false
                     break
                  }
               }
            }

            if (var10000) {
               return true
            }
         }

         return false
      }
```

### `private fun drawDebug(visiable: Boolean) {`  (行 96-117, 22行)
```kotlin
   private fun drawDebug(visiable: Boolean) {
      val var10000: java.lang.String = this.getClass().getName()
      val debugColor: Int = StringsKt.substringAfterLast$default(var10000, '.', null, 2, null).hashCode() and 4095
      val red: Int = debugColor ushr 6 and 63
      val blue: Int = debugColor and 63
      val alpha: Int = if (visiable) 255 else 127
      val fontRenderer: UnicodeFontRenderer = CommonVars.INSTANCE.getUnicodeFontRenderer()
      GL11.glPushMatrix()
      GL11.glEnable(3042)
      GL11.glTranslated(this.offset.x, this.offset.y, 100.0)
      GL11.glDisable(3553)
      GL11.glLineWidth(1.0F)
      GL11.glColor4ub((byte)red, (byte)255, (byte)blue, (byte)alpha)
      GL11.glBegin(2)
      GLTool.INSTANCE.squareVertex(Vec2D.Companion.getORIGIN(), this.getSize())
      GL11.glEnd()
      GL11.glEnable(3553)
      val var8: FontRenderer = fontRenderer
      val var10001: java.lang.String = this.getClass().getName()
      KotlinUtil.drawString$default(var8, StringsKt.replace$default(StringsKt.replace$default(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(var10001, '.', null, 2, null), '$', null, 2, null), "GuiElement", "", false, 4, null), "NCustomGuiButton", "Button", false, 4, null), 2.5, 1.5, alpha shl 24 or red shl 16 or 255 shl 8 or blue, false, 16, null)
      GL11.glPopMatrix()
   }
```

### `public open fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {`  (行 122-140, 19行)
```kotlin
   public open fun convertPosFromOutToLocal(pos: Vec2D): Vec2D? {
      label22@
      if (!this.getVisible()) {
         return null
      } else {
         val posInThis: Vec2D = pos.minus(this.offset)
         return if (posInThis.x >= 0.0
               && posInThis.x
                  <= this.getSize()
                     .x
               && posInThis.y >= 0.0
               && posInThis.y
                  <= this.getSize()
                     .y)
            posInThis
            else
            null
         }
   }
```

## 简单方法（23个，getter/setter/短方法，折叠）
- `protected final get() {` (行73)
- `public fun draw() {` (行83)
- `protected abstract fun drawInternal() {` (行119)
- `public inline fun mouseEvent(pos: Vec2D, block: (Vec2D) -> Unit) {` (行142)
- `public fun tick(mouseAt: Vec2D?) {` (行149)
- `protected open fun tickInternal(mouseAt: Vec2D?) {` (行161)
- `private inline fun mouseAnywhereEvent(pos: Vec2D, block: (Vec2D) -> Boolean): Boolean {` (行164)
- `public fun mouseUpAnywhere(mouseAt: Vec2D, button: Int): Boolean {` (行169)
- `protected open fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {` (行174)
- `public fun mouseMoveAnywhere(mouseAt: Vec2D, movement: Vec2D): Boolean {` (行178)
- `protected open fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {` (行183)
- `public fun mouseDown(mouseAt: Vec2D, button: Int) {` (行187)
- `protected open fun mouseDownInternal(mouseAt: Vec2D, button: Int) {` (行194)
- `public fun mouseUp(mouseAt: Vec2D, button: Int) {` (行197)
- `protected open fun mouseUpInternal(mouseAt: Vec2D, button: Int) {` (行204)
- `public fun mouseMove(mouseAt: Vec2D, movement: Vec2D) {` (行207)
- `protected open fun mouseMoveInternal(mouseAt: Vec2D, movement: Vec2D) {` (行214)
- `public fun mouseScroll(mouseAt: Vec2D, length: Double) {` (行217)
- `protected open fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {` (行224)
- `public fun mouseEnter(mouseAt: Vec2D) {` (行227)
- `protected open fun mouseEnterInternal(mouseAt: Vec2D) {` (行235)
- `public fun mouseLeave(mouseAt: Vec2D) {` (行238)
- `protected open fun mouseLeaveInternal(mouseAt: Vec2D) {` (行243)
