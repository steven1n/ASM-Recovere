# 精读材料: GLTool
> 源文件: asm/toolStruct/GLTool.kt  总行数: 225

## 算法密集方法（5个，建议逐行精读）

### `public fun drawCircle(x: Double, y: Double, r: Double, red: Float, green: Float, blue: Float, alpha: Float, filled: Boolean) {`  (行 35-63, 29行)
```kotlin
   public fun drawCircle(x: Double, y: Double, r: Double, red: Float, green: Float, blue: Float, alpha: Float, filled: Boolean) {
      val var25: Float = red / 255.0F
      val var26: Float = green / 255.0F
      val var27: Float = blue / 255.0F
      val var28: Float = alpha / 255.0F
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glColor4f(var25, var26, var27, var28)
      GL11.glBegin(if (filled) 6 else 2)
      val x2: Double = 0.0
      val y2: Double = 0.0
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var21: Short = 360
      while (true) {
         if (i <= var21) break
         GL11.glVertex2d(x + Math.sin((double)i * Math.PI / 180.0) * r, y + Math.cos((double)i * Math.PI / 180.0) * r)

         i++
      }

      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }
```

### `public fun drawCircle(x: Double, y: Double, r: Double, filled: Boolean) {`  (行 65-86, 22行)
```kotlin
   public fun drawCircle(x: Double, y: Double, r: Double, filled: Boolean) {
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(if (filled) 6 else 2)
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var9: Short = 360
      while (true) {
         if (i <= var9) break
         GL11.glVertex2d(x + Math.sin((double)i * Math.PI / 180.0) * r, y + Math.cos((double)i * Math.PI / 180.0) * r)

         i++
      }

      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
   }
```

### `private fun magnificationRateWidth(): Double {`  (行 152-174, 23行)
```kotlin
   private fun magnificationRateWidth(): Double {
      mc = Minecraft.func_71410_x()
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      val var10000: Double = mc.field_71443_c
      val var10001: ScaledResolution = ScaledResolution
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      var10001./* $VF: Unable to resugar constructor */<init>(mc, mc.field_71443_c, mc.field_71440_d)
      return var10000 / var10001.func_78326_a()
   }
```

### `private fun magnificationRateHeight(): Double {`  (行 176-198, 23行)
```kotlin
   private fun magnificationRateHeight(): Double {
      mc = Minecraft.func_71410_x()
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      val var10000: Double = mc.field_71440_d
      val var10001: ScaledResolution = ScaledResolution
      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      if (mc == null) {
         Intrinsics.throwNpe()
      }

      var10001./* $VF: Unable to resugar constructor */<init>(mc, mc.field_71443_c, mc.field_71440_d)
      return var10000 / var10001.func_78328_b()
   }
```

### `public fun drawTexturedModalRect(x: Double, y: Double, u: Double, v: Double, w: Double, h: Double) {`  (行 211-219, 9行)
```kotlin
   public fun drawTexturedModalRect(x: Double, y: Double, u: Double, v: Double, w: Double, h: Double) {
      val tessellator: Tessellator = Tessellator.field_78398_a
      Tessellator.field_78398_a.func_78382_b()
      tessellator.func_78374_a(x + (double)0, y + h, 0.0, (u + (double)0) * (double)0.00390625F, (v + h) * (double)0.00390625F)
      tessellator.func_78374_a(x + w, y + h, 0.0, (u + w) * (double)0.00390625F, (v + h) * (double)0.00390625F)
      tessellator.func_78374_a(x + w, y + (double)0, 0.0, (u + w) * (double)0.00390625F, (v + (double)0) * (double)0.00390625F)
      tessellator.func_78374_a(x + (double)0, y + (double)0, 0.0, (u + (double)0) * (double)0.00390625F, (v + (double)0) * (double)0.00390625F)
      tessellator.func_78381_a()
   }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public GLTool INSTANCE = GLTool();` (行17)
- `public fun glColorARGBWithAutoAlpha(color: Int) {` (行23)
- `public fun setOverlayBlending() {` (行88)
- `public fun line(x1: Int, y1: Int, x2: Int, y2: Int, lineWidth: Float) {` (行95)
- `public fun square2D(x1: Int, y1: Int, x2: Int, y2: Int, size: Float) {` (行108)
- `public fun squareFill2D(x1: Int, y1: Int, x2: Int, y2: Int) {` (行123)
- `public fun squareVertex(a: Vec2D, b: Vec2D) {` (行137)
- `public fun drawCenteredString(fontRenderer: FontRenderer, string: String, x: Int, y: Int, color: Int, shadow: Boolean = true, isUnicode: Boolean = true) {` (行144)
- `public fun glViewport(x: Int, y: Int, width: Int, height: Int) {` (行200)
- `public fun drawTexturedModalRect(x: Int, y: Int, u: Int, v: Int, w: Int, h: Int) {` (行221)
