# 精读材料: NRadarGuiElement
> 源文件: asm/gui/radarGui/NRadarGuiElement.kt  总行数: 691

## 类声明
```
public class NRadarGuiElement : GuiElement {
public open val size: Vec2D

public final var radarEnabled: Boolean
internal set

public final var trainingMode: Boolean
internal set
```

## 算法密集方法（13个，建议逐行精读）

### `protected override fun drawInternal() {`  (行 103-140, 38行)
```kotlin
   protected override fun drawInternal() {
      GL11.glTranslated(106.0, 106.0, 0.0)
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      this.drawRadarDisplayBackground()
      if (this.power) {
         if (this.radarEnabled) {
            GL11.glDisable(3553)
            GL11.glStencilMask(255)
            GL11.glEnable(2960)
            GL11.glClearStencil(0)
            GL11.glClear(1024)
            GL11.glStencilOp(7680, 7681, 7681)
            GL11.glColorMask(false, false, false, false)
            GL11.glDepthMask(false)
            GL11.glStencilFunc(519, 1, 255)
            GL11.glBegin(7)
            GLTool.INSTANCE.squareVertex(radarBodyAreaLU, radarBodyAreaRD)
            GL11.glEnd()
            GL11.glStencilMask(0)
            GL11.glColorMask(true, true, true, true)
            GL11.glDepthMask(true)
            GL11.glStencilOp(7680, 7680, 7680)
            GL11.glStencilFunc(514, 1, 255)
            GL11.glEnable(3553)
            this.drawRadarDisplayBody()
            GL11.glDisable(2960)
            KotlinUtil.drawCenteredString(this.getFontRenderer(), this.statusMessage, 0.0, 70.0, 0, false)
            if (this.trainingMode) {
               this.drawString("Training Mode", -110, 92, 16744704, false)
            }

            this.drawDirectionAndRadarInfo()
         } else {
            GL11.glScaled(1.3, 1.3, 1.3)
            this.drawString("Connect RadarSystem by Cable!!", -55, 0, 0, false)
         }
      }
   }
```

### `private fun drawRadarDisplayBody() {`  (行 153-195, 43行)
```kotlin
   private fun drawRadarDisplayBody() {
      GL11.glPushMatrix()
      GL11.glScaled((double)100 / (double)this.radarScale, (double)100 / (double)this.radarScale, 1.0)
      GL11.glTranslated(-this.rGuiViewCenter.x, -this.rGuiViewCenter.y, 0.0)
      GL11.glPushMatrix()
      GL11.glTranslated(this.radarCircleCenterPos.x, this.radarCircleCenterPos.y, 0.0)
      GL11.glLineWidth(2.0F)
      this.drawRadarBackground()
      GL11.glPopMatrix()
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      val `$this$run`: NRadarGuiElement = this
      GL11.glPushMatrix()
      `$this$run`.drawEntityIcons()
      GL11.glPopMatrix()
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      if (this.mouseTarget != null) {
         if (this.mouseTarget == null) {
            Intrinsics.throwNpe()
         }

         this.drawMarkAtEntity(this.mouseTarget, this.targetColor)
      }

      val var12: java.util.Iterator = this.radarElements.iterator()

      while (var12.hasNext()) {
         val var15: java.util.Iterator = var12.next() as java.util.List.iterator()

         while (var15.hasNext()) {
            val var14: IRadarElement = var15.next() as IRadarElement
            val var10000: Vec3D = var14.getPosition()
            if (var10000 != null) {
               GL11.glPushMatrix()
               GL11.glTranslated(var10000.x, var10000.z, 0.0)
               var14.render(this)
               GL11.glPopMatrix()
            }
         }
      }

      this.drawRadarPlayerTriangle()
      GL11.glPopMatrix()
   }
```

### `private fun drawEntityIcons() {`  (行 197-248, 52行)
```kotlin
   private fun drawEntityIcons() {
      if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()) {
         val var4: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var4.hasNext()) {
            val drawEntityData: ClientRadarEntityData = var4.next() as ClientRadarEntityData
            if (drawEntityData is ComplexClientRadarEntityData) {
               this.drawComplex(drawEntityData as ComplexClientRadarEntityData)
            }
         }
      }

      var var9: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

      while (var9.hasNext()) {
         val var6: ClientRadarEntityData = var9.next() as ClientRadarEntityData
         if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
            || var6 !is SingleClientRadarEntityData
            || var6 as SingleClientRadarEntityData.getRegisterComplex()
               == null) {
            this.drawEntityIcon(var6)
         }
      }

      if (this.showNameTrNo) {
         var9 = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var9.hasNext()) {
            val var7: ClientRadarEntityData = var9.next() as ClientRadarEntityData
            if ((
                  ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
                     || var7 !is SingleClientRadarEntityData
                     || var7 as SingleClientRadarEntityData.getRegisterComplex()
                        == null
               )
               && (
                  var7.getStatus().isVisibleFromRadar()
                     || this.showLost
               )) {
               this.drawTrackNumber(var7)
            }
         }
      }

      val var12: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getAllDebugPoint().iterator()

      while (var12.hasNext()) {
         this.drawDebugPoint(
            var12.next() as DebugPointInfo
         )
      }
   }
```

### `private fun drawEntityIcon(drawEntityData: ClientRadarEntityData) {`  (行 257-295, 39行)
```kotlin
   private fun drawEntityIcon(drawEntityData: ClientRadarEntityData) {
      GL11.glPushMatrix()
      val `pos$iv`: Vec3D = drawEntityData.getEntityPos()
      GL11.glPushMatrix()
      GL11.glTranslated(`pos$iv`.x, `pos$iv`.z, 0.0)
      if (drawEntityData.getStatus().isVisibleFromRadar()) {
         GL11.glDisable(3553)
GL11.glLineWidth(2.5F)
         when (NRadarGuiElement$WhenMappings.$EnumSwitchMapping$0[drawEntityData.getAlly().ordinal()]) {
            1 -> GL11.glColor4f(0.0F, 0.0F, 1.0F, 1.0F)
            2 -> GL11.glColor4f(0.4F, 1.0F, 0.0F, 1.0F)
            3 -> GL11.glColor4f(1.0F, 0.0F, 0.0F, 1.0F)
            4 -> GL11.glColor4f(1.0F, 1.0F, 0.0F, 1.0F)
            else -> {}
         }

         GL11.glBegin(1)
         GL11.glVertex2d(drawEntityData.getMotionX() * 150.0, drawEntityData.getMotionZ() * 150.0)
         GL11.glVertex2d(0.0, 0.0)
         GL11.glEnd()
         GL11.glEnable(3553)
      }

      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glScaled((double)1 / (this.magnificationRate * (double)120), (double)1 / (this.magnificationRate * (double)120), 1.0)
      if (drawEntityData.getStatus().isVisibleFromRadar()) {
         this.getMinecraft().func_110434_K().func_110577_a(Companion.getRadarIcon(drawEntityData))
         GLTool.INSTANCE.drawTexturedModalRect(-128, -128, 0, 0, 255, 255)
      } else if (this.showLost) {
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
         this.drawCross()
         GL11.glTranslated(-128.0, 128.0, 0.0)
         GL11.glScaled(36.0, 36.0, 1.0)
         this.drawString("Lost", 0, 0, 16777215, false)
      }

      GL11.glPopMatrix()
      GL11.glPopMatrix()
   }
```

### `private fun drawTrackNumber(drawEntityData: ClientRadarEntityData) {`  (行 297-315, 19行)
```kotlin
   private fun drawTrackNumber(drawEntityData: ClientRadarEntityData) {
      val `pos$iv`: Vec3D = drawEntityData.getEntityPos()
      GL11.glPushMatrix()
      GL11.glTranslated(`pos$iv`.x, `pos$iv`.z, 0.0)
      GL11.glScaled(this.display2RadarRadio, this.display2RadarRadio, 1.0)
      val str: java.lang.String = String.valueOf(drawEntityData.getTrNo())
      this.drawString(
         str,
         -this.getMinecraft().field_71466_p.func_78256_a(str)
            / 2,
         -this.getMinecraft()
               .field_71466_p
               .field_78288_b
            - 2,
         0,
         false
      )
      GL11.glPopMatrix()
   }
```

### `private fun drawComplex(complexEntityData: ComplexClientRadarEntityData) {`  (行 317-332, 16行)
```kotlin
   private fun drawComplex(complexEntityData: ComplexClientRadarEntityData) {
      GL11.glDisable(3553)
      GL11.glLineWidth(2.5F)
      GL11.glColor4f(1.0F, 0.0F, 1.0F, 1.0F)
      GL11.glBegin(1)
      val var3: java.util.Iterator = complexEntityData.getEntityList().iterator()

      while (var3.hasNext()) {
         val elementEntityData: SingleClientRadarEntityData = var3.next() as SingleClientRadarEntityData
         GL11.glVertex2d(complexEntityData.getEntityX(), complexEntityData.getEntityZ())
         GL11.glVertex2d(elementEntityData.getEntityX(), elementEntityData.getEntityZ())
      }

      GL11.glEnd()
      GL11.glEnable(3553)
   }
```

### `private fun drawRadarBackground() {`  (行 359-408, 50行)
```kotlin
   private fun drawRadarBackground() {
      if (this.radarScale < 50000) {
         GLTool.INSTANCE.drawCircle(0.0, 0.0, 2740.0, 255.0F, 150.0F, 100.0F, 80.0F, true)
      }

      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      var radarSize: Double = 5.0

      while (radarSize < this.radarScale / 3) {
         radarSize *= 10.0
      }

      val d: Double = this.radarScale * 1.6970562748
      val dPosX: Double = Math.abs(this.rGuiViewCenter.x - this.playerPos.x)
      val var19: Double = Math.abs(this.rGuiViewCenter.y - this.playerPos.y)
      var var21: Double = Math.sqrt(dPosX * dPosX + var19 * var19)
      val var24: Double = var21 - d
      var21 = var21 + d
      GL11.glLineWidth(2.0F)
      GL11.glDisable(3553)
      GL11.glBegin(1)
      GL11.glVertex2d(0.0, -var21)
      GL11.glVertex2d(0.0, var21)
      GL11.glVertex2d(-var21, 0.0)
      GL11.glVertex2d(var21, 0.0)
      val var25: Double = var21 * A_30
      val sinR2: Double = var21 * A_60
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F)
      GL11.glVertex2d(-sinR2, -var25)
      GL11.glVertex2d(sinR2, var25)
      GL11.glVertex2d(-sinR2, var25)
      GL11.glVertex2d(sinR2, -var25)
      GL11.glVertex2d(-var25, -sinR2)
      GL11.glVertex2d(var25, sinR2)
      GL11.glVertex2d(-var25, sinR2)
      GL11.glVertex2d(var25, -sinR2)
      GL11.glEnd()
      GL11.glEnable(3553)
      var i: Int = (int)(var24 * 5 / radarSize)

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val m: Int = (int)(var21 * 5 / radarSize) + 15
      while (true) {
         if (i <= m) break
         GL11.glLineWidth(if (i % 10 == 0) 3.0F else 2.0F)
         GLTool.INSTANCE.drawCircle(0.0, 0.0, radarSize * (double)i * 0.2, 255.0F, 255.0F, 255.0F, if (i % 10 == 0) 255.0F else (if (i % 5 == 0) 150.0F else 50.0F), false)

         i++
      }
   }
```

### `private fun drawRadarPlayerTriangle() {`  (行 421-443, 23行)
```kotlin
   private fun drawRadarPlayerTriangle() {
      val yaw: Float = Minecraft.func_71410_x()
         .field_71439_g
         .field_70177_z
      GL11.glPushMatrix()
      GL11.glTranslated(this.playerPos.x, this.playerPos.y, 0.0)
      GL11.glRotatef(yaw, 0.0F, 0.0F, 1.0F)
      GL11.glScaled((double)1 / this.magnificationRate, (double)1 / this.magnificationRate, 1.0)
      GL11.glColor4f(255.0F, 0.0F, 0.0F, 255.0F)
      GL11.glEnable(3042)
      GL11.glDisable(3553)
      GL11.glEnable(2848)
      GL11.glBlendFunc(770, 771)
      GL11.glBegin(4)
      GL11.glVertex2d(0.0, 1.0)
      GL11.glVertex2d(0.6, -0.8)
      GL11.glVertex2d(-0.6, -0.8)
      GL11.glEnd()
      GL11.glDisable(2848)
      GL11.glEnable(3553)
      GL11.glDisable(3042)
      GL11.glPopMatrix()
   }
```

### `private fun drawDirectionAndRadarInfo() {`  (行 445-471, 27行)
```kotlin
   private fun drawDirectionAndRadarInfo() {
      this.drawString("z-/N", -6, -100, 16777215, false)
      this.drawString("z+/S", -6, 90, 16777215, false)
      this.drawString("x-/W", -97, -4, 16777215, false)
      this.drawString("x+/E", 84, -4, 16777215, false)
      this.drawString(
         -98,
         -100,
         16777215,
         false,
         StringBuilder().append("PlayerPos:[").append(this.playerPos.x).append(',').append(this.playerPos.y).append(']').toString()
      )
      this.drawString(
         -98,
         -92,
         16777215,
         false,
         StringBuilder().append("ViewCenter:[").append((int)this.rGuiViewCenter.x).append(',').append((int)this.rGuiViewCenter.y).append(']').toString()
      )
      this.drawString(
         -98,
         -84,
         16777215,
         false,
         StringBuilder().append("Scale:").append((double)this.radarScale * 0.8333333333333334).toString()
      )
   }
```

### `protected override fun tickInternal(mouseAt: Vec2D?) {`  (行 517-535, 19行)
```kotlin
   protected override fun tickInternal(mouseAt: Vec2D?) {
      this.moveWhereTheSelectedEntityIsVisible()
      val var10000: ClientRadarEntityData = this.hoveringTarget = if (mouseAt != null) this.searchMouseTarget(mouseAt) else null
      if (var10000 != null) {
         if (this.clickedTarget != null) {
            if (Intrinsics.areEqual(this.clickedTarget, var10000)) {
               this.leftTime = 0
            }
         } else {
            this.mouseTarget = var10000
            this.leftTime = 0
         }
      } else {
         val var8: Int = this.leftTime++
         if (this.leftTime >= 100 && this.clickedTarget == null) {
            this.mouseTarget = null as ClientRadarEntityData
         }
      }
   }
```

### `private fun searchMouseTarget(mouse: Vec2D): ClientRadarEntityData? {`  (行 537-567, 31行)
```kotlin
   private fun searchMouseTarget(mouse: Vec2D): ClientRadarEntityData? {
      val d: Double = 1 / this.magnificationRate / 2
      val pos: Vec2D = mouse.minus(rGuiDisplayCenter)
      if (Math.abs(pos.x) <= 100
         && Math.abs(pos.y) <= 100) {
         val var13: Vec2D = pos.times(this.display2RadarRadio).plus(this.rGuiViewCenter)
         val var15: java.util.Iterator = ModAegisSystem.Companion.getProxy().getRadarData().getEntityList().iterator()

         while (var15.hasNext()) {
            val entityData: ClientRadarEntityData = var15.next() as ClientRadarEntityData
            if ((
                  ASMDebug.INSTANCE.getComplexDebugGuiEnabled()
                     || entityData !is SingleClientRadarEntityData
                     || entityData as SingleClientRadarEntityData.getRegisterComplex()
                        == null
               )
               && (
                  this.showLost
                     || entityData.getStatus().isVisibleFromRadar()
               )) {
               val lp: Vec2D = this.xzVec.minus(var13)
               if (Math.abs(lp.x) <= d
                  && Math.abs(lp.y) <= d) {
                  return entityData
               }
            }
         }
      }

      return null
   }
```

### `private fun moveWhereTheSelectedEntityIsVisible() {`  (行 569-590, 22行)
```kotlin
   private fun moveWhereTheSelectedEntityIsVisible() {
      val clickedTarget: ClientRadarEntityData = this.clickedTarget
      if (this.clickedTarget != null) {
         val dPos: Vec2D = this.rGuiViewCenter.minus(this.xzVec)
         var centerX: Double = this.rGuiViewCenter.x
         var centerY: Double = this.rGuiViewCenter.y
         val acceptRange: Double = this.radarScale * 0.8333333333333334 - 1
         if (dPos.x > this.radarScale * 0.8333333333333334 - 1) {
            centerX = this.xzVec.x + acceptRange
         } else if (-dPos.x > acceptRange) {
            centerX = this.xzVec.x - acceptRange
         }

         if (dPos.y > acceptRange) {
            centerY = this.xzVec.y + acceptRange
         } else if (-dPos.y > acceptRange) {
            centerY = this.xzVec.y - acceptRange
         }

         this.rGuiViewCenter = Vec2D(centerX, centerY)
      }
   }
```

### `public inner class RadarElementProp<T extends IRadarElement>(default: Any) {`  (行 638-662, 25行)
```kotlin
   public inner class RadarElementProp<T extends IRadarElement>(default: Any) {
      private final val index: Int = NRadarGuiElement.this.radarElements.size()

      public final var propImpl: Any
         public final get() {
            return (T)CollectionsKt.singleOrNull(NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).get(this.index) as java.util.List)
         }

         public final set(value) {
            NRadarGuiElement.access$getRadarElements$p(NRadarGuiElement.this).set(this.index, CollectionsKt.listOfNotNull(value))
         }


      public inline operator fun <A> getValue(thisRef: A, property: KProperty<*>): Any {
         return (T)this.getPropImpl()
      }

      public inline operator fun <A> setValue(thisRef: A, property: KProperty<*>, value: Any) {
         this.setPropImpl(value)
      }

      init {
         NRadarGuiElement.this.radarElements.add(CollectionsKt.listOfNotNull(var2))
      }
   }
```

## 简单方法（21个，getter/setter/短方法，折叠）
- `public final set(value) {` (行52)
- `public fun setScale(scaleCenter: Vec2D, scale: Int) {` (行89)
- `public fun <T : IRadarElement?> radarElementProp(default: T): com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement.RadarElementProp<T> {` (行95)
- `public fun <T : IRadarElement> radarElementsProp(): com.gitlab.minecraft_defense_force.asm.gui.radarGui.NRadarGuiElement.RadarElementsProp<T> {` (行99)
- `private fun drawRadarDisplayBackground() {` (行142)
- `private inline fun drawRadarElement(pos: Vec3D, draw: () -> Unit) {` (行250)
- `private fun drawDebugPoint(debugPointInfo: DebugPointInfo) {` (行334)
- `private fun drawCross() {` (行347)
- `private fun drawMarkAtEntity(markAt: ClientRadarEntityData, color: Int) {` (行410)
- `protected override fun mouseScrollInternal(mouseAt: Vec2D, length: Double) {` (行473)
- `protected override fun mouseDownInternal(mouseAt: Vec2D, button: Int) {` (行484)
- `protected override fun mouseUpAnywhereInternal(mouseAt: Vec2D, button: Int): Boolean {` (行497)
- `protected override fun mouseMoveAnywhereInternal(mouseAt: Vec2D, movement: Vec2D): Boolean {` (行508)
- `private fun drawString(st: String, x: Int, z: Int, color: Int = 14737632, shadow: Boolean = false) {` (行592)
- `private fun drawString(x: Int, z: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {` (行596)
- `private final get() {` (行601)
- `public fun getRadarIcon(target: ClientRadarEntityData): ResourceLocation {` (行633)
- `private final val index: Int = NRadarGuiElement.this.radarElements.size()` (行665)
- `public final set(value) {` (行677)
- `public inline operator fun <A> getValue(thisRef: A, property: KProperty<*>): List<Any> {` (行682)
- `public inline operator fun <A> setValue(thisRef: A, property: KProperty<*>, value: List<Any>) {` (行686)
