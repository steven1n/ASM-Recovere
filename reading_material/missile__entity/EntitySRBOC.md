# 精读材料: EntitySRBOC
> 源文件: asm/missile/entity/EntitySRBOC.kt  总行数: 54

## 类声明
```
public class EntitySRBOC : EntityMissileBase {
@JvmStatic
public EntitySRBOC.Companion Companion = EntitySRBOC.Companion(null);

```

## 算法密集方法（2个，建议逐行精读）

### `override fun func_70106_y() {`  (行 23-33, 11行)
```kotlin
   override fun func_70106_y() {
      if (this.field_70170_p.field_72995_K) {
         var i: Int = 0

         for (m in 30..i) {
            this.field_70170_p.func_72869_a("explode", this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70146_Z.nextGaussian() * (double)2 - (double)1, this.field_70146_Z.nextGaussian() * (double)2 - (double)1, this.field_70146_Z.nextGaussian() * (double)2 - (double)1)
         }
      }

      super.func_70106_y()
   }
```

### `fun EntitySRBOC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, Cell: Int, x: Double, y: Double, z: Double, pitch: Double, yaw: Double, missileID: Int) {`  (行 40-50, 11行)
```kotlin
   fun EntitySRBOC(tileSC: TileUYK43_CD, tileL: TileLauncherBase, Cell: Int, x: Double, y: Double, z: Double, pitch: Double, yaw: Double, missileID: Int) {
      super(tileSC, tileL, Cell, x, y, z, missileID, null)
      this.func_70105_a(0.4F, 0.4F)
      this.field_70125_A = (float)pitch
      this.field_70177_z = (float)yaw
      this.field_70181_x = 1.5 * Math.sin(Math.toRadians(pitch))
      val xz: Double = 1.5 * Math.cos(Math.toRadians(pitch))
      this.field_70159_w = xz * Math.cos(Math.toRadians(yaw))
      this.field_70179_y = xz * Math.sin(Math.toRadians(yaw))
      this.setTileNullCheck(false)
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public EntitySRBOC.Companion Companion = EntitySRBOC.Companion(null);` (行17)
- `public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {` (行35)
