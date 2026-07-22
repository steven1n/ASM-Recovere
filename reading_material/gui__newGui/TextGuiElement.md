# 精读材料: TextGuiElement
> 源文件: asm/gui/newGui/TextGuiElement.kt  总行数: 119

## 类声明
```
public class TextGuiElement(getText: () -> String, color: Int, align: TextAlign = TextAlign.Left) : GuiElement {
public final var getText: () -> String
internal set

public final var color: Int
internal set

public final val align: TextAlign
```

## 算法密集方法（1个，建议逐行精读）

### `public class TextGuiElement(getText: () -> String, color: Int, align: TextAlign = TextAlign.Left) : GuiElement {`  (行 9-118, 110行)
```kotlin
public class TextGuiElement(getText: () -> String, color: Int, align: TextAlign = TextAlign.Left) : GuiElement {
   public final var getText: () -> String
      internal set

   public final var color: Int
      internal set

   public final val align: TextAlign

   public final var text: String
      public final get() {
         return this.getText.invoke() as java.lang.String
      }

      public final set(value) {
         this.getText = {
            return value
         } as () -> java.lang.String
      }


   public fun getStringWidth(): Int {
      return this.getFontRenderer().func_78256_a(this.getText())
   }

   public open val size: Vec2D
      public open get() {
         return Vec2D.Companion.getORIGIN()
      }


   protected override fun drawInternal() {
      val text: Sequence = StringsKt.lineSequence(this.getText.invoke() as java.lang.CharSequence)
      when (TextGuiElement$WhenMappings.$EnumSwitchMapping$0[this.align.ordinal()]) {
         1 -> {
            var var18: Int = 0
            val var20: java.util.Iterator = text.iterator()

            while (var20.hasNext()) {
               val var22: Any = var20.next()
               val var24: Int = var18++
               if (var24 < 0) {
                  CollectionsKt.throwIndexOverflow()
               }

               this.getFontRenderer().func_78276_b(var22 as java.lang.String, 0, var24 * 9, this.color)
            }
            break
         }
         2 -> {
            var var17: Int = 0
            val var19: java.util.Iterator = text.iterator()

            while (var19.hasNext()) {
               val var21: Any = var19.next()
               val var23: Int = var17++
               if (var23 < 0) {
                  CollectionsKt.throwIndexOverflow()
               }

               KotlinUtil.drawCenteredString$default(this.getFontRenderer(), var21 as java.lang.String, 0.0, (double)var23 * 9.0, this.color, false, 16, null)
            }
            break
         }
         3 -> {
            var `index$iv`: Int = 0
            val var5: java.util.Iterator = text.iterator()

            while (var5.hasNext()) {
               val `item$iv`: Any = var5.next()
               val var7: Int = `index$iv`++
               if (var7 < 0) {
                  CollectionsKt.throwIndexOverflow()
               }

               this.getFontRenderer().func_78276_b(`item$iv` as java.lang.String, -this.getFontRenderer().func_78256_a(`item$iv` as java.lang.String), var7 * 9, this.color)
            }
         }
         else -> {}
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(getText, "getText")
      Intrinsics.checkParameterIsNotNull(align, "align")
      super()
      this.getText = getText
      this.color = color
      this.align = align
      this.setHideDebug(true)
   }

   public constructor(getText: () -> String, color: Int, offset: Vec2D, align: TextAlign = TextAlign.Left) : Intrinsics.checkParameterIsNotNull(
         getText, "getText"
      ) {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(align, "align")
      this(getText, color, align)
      this.setOffset(offset)
   }

   public constructor(text: String, color: Int, offset: Vec2D, align: TextAlign = TextAlign.Left) : Intrinsics.checkParameterIsNotNull(text, "text") {
      Intrinsics.checkParameterIsNotNull(offset, "offset")
      Intrinsics.checkParameterIsNotNull(align, "align")
      this({
         return text
      } as () -> java.lang.String, color, align)
      this.setOffset(offset)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
