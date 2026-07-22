# 精读材料: EntityWeaponBase
> 源文件: asm/weapon/base/EntityWeaponBase.kt  总行数: 103

## 类声明
```
public abstract class EntityWeaponBase : Entity {
```

## 算法密集方法（1个，建议逐行精读）

### `open fun func_70016_h(p_70016_1_: Double, p_70016_3_: Double, p_70016_5_: Double) {`  (行 31-47, 17行)
```kotlin
   open fun func_70016_h(p_70016_1_: Double, p_70016_3_: Double, p_70016_5_: Double) {
      this.field_70159_w = p_70016_1_
      this.field_70181_x = p_70016_3_
      this.field_70179_y = p_70016_5_
      if (this.field_70127_C == 0.0F && this.field_70126_B == 0.0F) {
         val f: Float = MathHelper.func_76133_a(p_70016_1_ * p_70016_1_ + p_70016_5_ * p_70016_5_)
         this.field_70177_z = (float)(
            Math.atan2(p_70016_5_, p_70016_1_) * 180.0 / Math.PI
         )
         this.field_70126_B = this.field_70177_z
         this.field_70125_A = (float)(
            Math.atan2(p_70016_3_, (double)f) * 180.0 / Math.PI
         )
         this.field_70127_C = this.field_70125_A
         this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A)
      }
   }
```

## 简单方法（11个，getter/setter/短方法，折叠）
- `open fun func_70088_a() {` (行15)
- `open fun func_70112_a(p_70112_1_: Double): Boolean {` (行20)
- `open fun func_70056_a(p_70056_1_: Double, p_70056_3_: Double, p_70056_5_: Double, p_70056_7_: Float, p_70056_8_: Float, p_70056_9_: Int) {` (行25)
- `public fun firstUpdate(num: Int) {` (行49)
- `open fun func_70097_a(source: DamageSource?, damage: Float): Boolean {` (行63)
- `public final get() {` (行77)
- `public final set(health) {` (行81)
- `public open fun getMaxHealth(): Float {` (行86)
- `open fun func_70037_a(p_70037_1_: NBTTagCompound) {` (行90)
- `open fun func_70014_b(p_70014_1_: NBTTagCompound) {` (行94)
- `open fun EntityWeaponBase(p_i1582_1_: World) {` (行98)
