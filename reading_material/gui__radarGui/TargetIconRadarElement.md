# 精读材料: TargetIconRadarElement
> 源文件: asm/gui/radarGui/TargetIconRadarElement.kt  总行数: 60

## 类声明
```
public class TargetIconRadarElement private constructor(target: ClientRadarEntityData?, pos: Vec3D) : IRadarElement {
public final var color: Int
internal set

public open var position: Vec3D
```

## 算法密集方法（1个，建议逐行精读）

### `public class TargetIconRadarElement private constructor(target: ClientRadarEntityData?, pos: Vec3D) : IRadarElement {`  (行 12-59, 48行)
```kotlin
public class TargetIconRadarElement private constructor(target: ClientRadarEntityData?, pos: Vec3D) : IRadarElement {
   public final var color: Int
      internal set

   public open var position: Vec3D
      public open get() {
         if (this.target != null) {
            val var10000: Vec3D = this.target.getEntityPos()
            if (var10000 != null) {
               return var10000
            }
         }

         return this.position
      }

      public open set(value) {
         this.target = null as ClientRadarEntityData
         this.position = value
      }


   public final var target: ClientRadarEntityData?
      internal set

   public override fun render(on: NRadarGuiElement) {
      GL11.glScaled((double)1 / (on.getMagnificationRate() * (double)120), (double)1 / (on.getMagnificationRate() * (double)120), 1.0)
      val var10000: Minecraft = Minecraft.func_71410_x()
      var10000.func_110434_K().func_110577_a(targetTexture)
      GLTool.INSTANCE.glColorARGBWithAutoAlpha(this.color)
      GLTool.INSTANCE.drawTexturedModalRect(-128, -128, 0, 0, 255, 255)
   }

   init {
      this.target = target
      this.color = 16711680
      this.position = pos
   }

   public constructor(target: ClientRadarEntityData?) : this(target, Vec3D(0, 0, 0))
   public constructor(pos: Vec3D) : Intrinsics.checkParameterIsNotNull(pos, "pos") {
      this(null, pos)
   }

   public companion object {
      private final val targetTexture: ResourceLocation
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
