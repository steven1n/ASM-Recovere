# 精读材料: TileSPS49
> 源文件: asm/radar/sps49/TileSPS49.kt  总行数: 53

## 类声明
```
public class TileSPS49 : TileSurfaceRadarBase {
public open val radarType: RadarType

public open val info: CableConnectableInfo
```

## 算法密集方法（1个，建议逐行精读）

### `public override fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean {`  (行 31-51, 21行)
```kotlin
   public override fun canSeeEntityAt(pos: Vec3D, entity: Entity): Boolean {
      if (!this.getRotateONOFF()) {
         return false
      } else {
         var maxlongOPS: Double = (26.06 + 4.12 * Math.sqrt(pos.y - (double)62))
            * 1000
            if (maxlongOPS > 30000) {
            maxlongOPS = 30000.0
         }

         val entlong: Int = (int)KotlinUtil.getVec(this).minus(pos).getNorm()
         label28@
         if (entlong < 20) {
            return false
         } else {
            return entlong <= maxlongOPS
               && this.field_145850_b.func_72933_a(KotlinUtil.getCenterPos(this).plus(Vec3D(0, 1.25, 0)).toVec3(), pos.toVec3())
                  == null
               }
      }
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public open get() {` (行20)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行26)
