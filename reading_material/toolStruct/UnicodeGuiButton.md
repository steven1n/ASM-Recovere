# 精读材料: UnicodeGuiButton
> 源文件: asm/toolStruct/UnicodeGuiButton.kt  总行数: 32

## 类声明
```
public open class UnicodeGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : GuiButton {
```

## 算法密集方法（1个，建议逐行精读）

### `public open class UnicodeGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : GuiButton {`  (行 8-31, 24行)
```kotlin
public open class UnicodeGuiButton(id: Int, xPosition: Int, yPosition: Int, width: Int, height: Int, displayString: String) : GuiButton {
   open fun func_73732_a(p_73732_1_: FontRenderer, p_73732_2_: java.lang.String, p_73732_3_: Int, p_73732_4_: Int, p_73732_5_: Int) {
      this.drawCenteredString(p_73732_2_, p_73732_3_, p_73732_4_, p_73732_5_)
   }

   public fun drawCenteredString(p_73732_2_: String, p_73732_3_: Int, p_73732_4_: Int, p_73732_5_: Int) {
      CommonVars.INSTANCE.getUnicodeFontRenderer().func_78261_a(p_73732_2_, p_73732_3_
            - CommonVars.INSTANCE.getUnicodeFontRenderer().func_78256_a(p_73732_2_)
               / 2, p_73732_4_, p_73732_5_)
   }

   open fun func_73731_b(p_73731_1_: FontRenderer, p_73731_2_: java.lang.String, p_73731_3_: Int, p_73731_4_: Int, p_73731_5_: Int) {
      this.drawString(p_73731_2_, p_73731_3_, p_73731_4_, p_73731_5_)
   }

   public fun drawString(p_73731_2_: String, p_73731_3_: Int, p_73731_4_: Int, p_73731_5_: Int) {
      CommonVars.INSTANCE.getUnicodeFontRenderer().func_78261_a(p_73731_2_, p_73731_3_, p_73731_4_, p_73731_5_)
   }

   init {
      Intrinsics.checkParameterIsNotNull(displayString, "displayString")
      super(id, xPosition, yPosition, width, height, displayString)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
