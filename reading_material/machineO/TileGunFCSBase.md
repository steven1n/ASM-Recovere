# 精读材料: TileGunFCSBase
> 源文件: asm/machineO/TileGunFCSBase.kt  总行数: 91

## 类声明
```
public abstract class TileGunFCSBase : RotateModelTile2, ICableConnectableTile, ICableUpdateTile {
private final var target: WeaponEntityData?
public open val portContainer: PortsContainer

```

## 算法密集方法（1个，建议逐行精读）

### `override fun func_145845_h() {`  (行 50-76, 27行)
```kotlin
   override fun func_145845_h() {
      super.func_145845_h()
      label36@
      if (!this.field_145850_b.field_72995_K) {
         if (this.target != null) {
            if (this.target.isDead()) {
               break@label36
            }
         }

         this.target = null as WeaponEntityData
      }

      if (this.target != null) {
         if (this.target.isDead()) {
            this.target = null as WeaponEntityData
         }
      }

      if (this.target != null) {
         val diff: Vec3D = this.target.getPos().minus(KotlinUtil.getCenterPos(this))
         this.setTYP(Math.toDegrees(Math.atan2(diff.z, diff.x)), -Math.toDegrees(Math.atan2(diff.y, Math.sqrt(Math.pow(diff.x, (double)2)
                        + Math.pow(diff.z, (double)2)))))
      } else if (ModAegisSystem.Companion.getAsmEnabled()) {
         this.setTYP(0.0, 0.0)
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public fun addTerm(term: WeaponEntityData): Boolean {` (行21)
- `public fun removeTargetEntity(): Boolean {` (行34)
- `public override fun initEntity() {` (行39)
- `open fun func_145843_s() {` (行45)
- `open fun TileGunFCSBase() {` (行78)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行83)
- `override fun doSomethingPhase() {` (行87)
