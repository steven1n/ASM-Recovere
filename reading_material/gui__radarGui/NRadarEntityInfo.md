# 精读材料: NRadarEntityInfo
> 源文件: asm/gui/radarGui/NRadarEntityInfo.kt  总行数: 182

## 类声明
```
public class NRadarEntityInfo : GuiElement {
public open val size: Vec2D = Vec2D(68, 80)

public final var entityData: ClientRadarEntityData?
```

## 算法密集方法（2个，建议逐行精读）

### `public open val size: Vec2D = Vec2D(68, 80)`  (行 20-38, 19行)
```kotlin
   public open val size: Vec2D = Vec2D(68, 80)

   public final var entityData: ClientRadarEntityData?
      public final set(value) {
         if (!Intrinsics.areEqual(this.entityData, value)
            || value != null
               && !Intrinsics.areEqual(this._position, value.getEntityPos())) {
            this.entityData = value
            if (value != null) {
               this._trNo = value.getTrNo()
               this._name = value.getEntityName()
               this._position = value.getEntityPos()
            } else {
               this._trNo = -1
               this._name = null as java.lang.String
               this._position = null as Vec3D
            }
         }
      }
```

### `protected override fun drawInternal() {`  (行 78-171, 94行)
```kotlin
   protected override fun drawInternal() {
      GL11.glColor4d(1.0, 1.0, 1.0, 1.0)
      this.getMinecraft().func_110434_K().func_110577_a(ResourceLocation("aegissystemmod", "textures/gui/entity-info-background.png"))
      GL11.glBegin(7)
      GL11.glTexCoord2d(0.0, 0.0)
      GL11.glVertex2d(0.0, 0.0)
      GL11.glTexCoord2d(0.0, 1.0)
      GL11.glVertex2d(0.0, this.getSize()
            .y)
      GL11.glTexCoord2d(1.0, 1.0)
      GL11.glVertex2d(this.getSize()
            .x, this.getSize()
            .y)
      GL11.glTexCoord2d(1.0, 0.0)
      GL11.glVertex2d(this.getSize()
            .x, 0.0)
      GL11.glEnd()
      if (this.getTrNo() != -1) {
         this.drawStringAlignBack(18, 3, 0, false, "TrNo")
         val position: Array<Any> = arrayOf(
            Integer.valueOf(this.getTrNo())
         )
         val var10000: java.lang.String = String.format("%4d", Arrays.copyOf(position, position.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 3, 0, false, var10000, 12, null)
      }

      val var30: java.lang.String = this.getName()
      if (var30 != null) {
         this.drawStringAlignBack(18, 19, 0, false, "Name")
         NRadarEntityInfo.drawString$default(this, 22, 19, 0, false, var30, 12, null)
      }

      val var31: Vec3D = this.getPosition()
      if (var31 != null) {
         this.drawStringAlignBack(18, 34, 0, false, "x")
         this.drawStringAlignBack(18, 50, 0, false, "y")
         this.drawStringAlignBack(18, 67, 0, false, "z")
         var `$i$f$complexDebugGui`: Array<Any> = arrayOf(
            Double.valueOf(var31.x)
         )
         var var62: java.lang.String = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 34, 0, false, var62, 12, null)
         `$i$f$complexDebugGui` = arrayOf(
            Double.valueOf(var31.y)
         )
         var62 = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 50, 0, false, var62, 12, null)
         `$i$f$complexDebugGui` = arrayOf(
            Double.valueOf(var31.z)
         )
         var62 = String.format("%.2f", Arrays.copyOf(`$i$f$complexDebugGui`, `$i$f$complexDebugGui`.length))
         NRadarEntityInfo.drawStringAlignBack$default(this, 64, 67, 0, false, var62, 12, null)
      }

      if (ASMDebug.INSTANCE.getComplexDebugGuiEnabled()) {
         if (this.entityData == null) {
            return
         }

         if (this.entityData is SingleClientRadarEntityData) {
            val var65: ComplexClientRadarEntityData = this.entityData as SingleClientRadarEntityData.getRegisterComplex()
            if (var65 == null) {
               return
            }

            this.drawString(
               6,
               -13,
               0,
               false,
               StringBuilder().append("in complex: ").append(var65.getTrNo()).toString()
            )
         } else if (this.entityData is ComplexClientRadarEntityData) {
            val `$this$map$iv`: java.lang.Iterable = this.entityData as ComplexClientRadarEntityData.getEntityList()
            val `destination$iv$iv`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
            )
            val var18: java.util.Iterator = `$this$map$iv`.iterator()

            while (var18.hasNext()) {
               `destination$iv$iv`.add(Integer.valueOf(var18.next() as SingleClientRadarEntityData.getTrNo()))
            }

            this.drawString(
               6,
               -27,
               16777215,
               false,
               CollectionsKt.joinToString$default(`destination$iv$iv` as java.util.List, null, null, null, 0, null, null, 63, null)
            )
            this.drawString(6, -13, 0, false, "a complex")
         }
      }
   }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `public final get() {` (行46)
- `public final set(value) {` (行50)
- `public final get() {` (行57)
- `public final set(value) {` (行61)
- `public final get() {` (行68)
- `public final set(value) {` (行72)
- `private fun drawString(x: Int, y: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {` (行173)
- `private fun drawStringAlignBack(x: Int, y: Int, color: Int = 14737632, shadow: Boolean = false, str: String) {` (行177)
