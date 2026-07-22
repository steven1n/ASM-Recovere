# 精读材料: SmallGuiButton
> 源文件: asm/toolStruct/SmallGuiButton.kt  总行数: 54

## 类声明
```
public class SmallGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : UnicodeGuiButton {
public final var halfHeight: Int
internal set

public final var halfWidth: Int
internal set

```

## 算法密集方法（1个，建议逐行精读）

### `public class SmallGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : UnicodeGuiButton {`  (行 9-53, 45行)
```kotlin
public class SmallGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : UnicodeGuiButton {
   public final var halfHeight: Int
      internal set

   public final var halfWidth: Int
      internal set

   fun func_146112_a(p_146112_1_: Minecraft, p_146112_2_: Int, p_146112_3_: Int) {
      if (this.field_146125_m) {
         p_146112_1_.func_110434_K().func_110577_a(SmallGuiButton.access$getButtonTextures$p$s-1030116307())
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
         this.field_146123_n = p_146112_2_ >= this.field_146128_h
            && p_146112_3_ >= this.field_146129_i
            && p_146112_2_ < this.field_146128_h + this.field_146120_f
            && p_146112_3_ < this.field_146129_i + this.field_146121_g
            val k: Int = this.func_146114_a(this.field_146123_n)
         GL11.glEnable(3042)
         OpenGlHelper.func_148821_a(770, 771, 1, 0)
         GL11.glBlendFunc(770, 771)
         this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46 + k * 20, this.halfWidth, this.halfHeight)
         this.func_73729_b(this.field_146128_h, this.field_146129_i + this.halfHeight, 0, 46 + k * 20 + 20 - this.halfHeight, this.halfWidth, this.halfHeight)
         this.func_73729_b(this.field_146128_h + this.halfWidth, this.field_146129_i, 200 - this.halfWidth, 46 + k * 20, this.halfWidth, this.halfHeight)
         this.func_73729_b(this.field_146128_h + this.halfWidth, this.field_146129_i + this.halfHeight, 200 - this.halfWidth, 46 + k * 20 + 20 - this.halfHeight, this.halfWidth, this.halfHeight)
         this.func_146119_b(p_146112_1_, p_146112_2_, p_146112_3_)
         var l: Int = 14737632
         if (this.packedFGColour != 0) {
            l = this.packedFGColour
         } else if (!this.field_146124_l) {
            l = 10526880
         } else if (this.field_146123_n) {
            l = 16777120
         }

         val var10001: java.lang.String = this.field_146126_j
         this.drawCenteredString(var10001, this.field_146128_h + this.halfWidth, this.field_146129_i + (this.field_146121_g - 8) / 2, l)
      }
   }

   init {
      Intrinsics.checkParameterIsNotNull(displayString, "displayString")
      super(id, xPosition, yPosition, width, height, displayString)
      this.halfHeight = this.field_146121_g / 2
      this.halfWidth = this.field_146120_f / 2
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
