# 精读材料: CustomParticleFlueGas
> 源文件: asm/particle/CustomParticleFlueGas.kt  总行数: 125

## 类声明
```
public class CustomParticleFlueGas(renderer: TextureManager,
p_i1226_1_: World?,
p_i1226_2_: Double,
p_i1226_4_: Double,
p_i1226_6_: Double,
p_i1226_8_: Double,
p_i1226_10_: Double,
p_i1226_12_: Double,
```

## 算法密集方法（2个，建议逐行精读）

### `fun func_70070_b(p_70070_1_: Float): Int {`  (行 38-57, 20行)
```kotlin
   fun func_70070_b(p_70070_1_: Float): Int {
      var f1: Float = this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_)
      if (this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_) < 0.0F) {
         f1 = 0.0F
      }

      if (f1 > 1.0F) {
         f1 = 1.0F
      }

      val i: Int = super.func_70070_b(p_70070_1_)
      var j: Int = i and 255
      val k: Int = i shr 16 and 255
      j = j + (int)(f1 * 15.0F * 16.0F)
      if (j + (int)(f1 * 15.0F * 16.0F) > 240) {
         j = 240
      }

      (j or k) shl 7
   }
```

### `fun func_70071_h_() {`  (行 59-89, 31行)
```kotlin
   fun func_70071_h_() {
      this.field_70169_q = this.field_70165_t
      this.field_70167_r = this.field_70163_u
      this.field_70166_s = this.field_70161_v
      if (this.field_70546_d++ >= this.field_70547_e) {
         this.func_70106_y()
      }

      if (this.deadPosY != 0.0 && this.field_70163_u > this.deadPosY) {
         this.func_70106_y()
      }

      this.func_70536_a(7 - (this.field_70547_e - this.field_70546_d) * 8 / this.field_70547_e)
      this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y)
      this.field_70181_x += 0.005
      if (Math.abs(this.field_70159_w) > 0.01) {
         this.field_70159_w *= 0.8
      }

      if (this.field_70181_x > 0.2) {
         this.field_70181_x *= 0.9
      }

      if (Math.abs(this.field_70179_y) > 0.01) {
         this.field_70179_y *= 0.8
      }

      if (this.field_70122_E && this.field_70547_e > 5) {
         this.field_70546_d = 5
      }
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `fun func_70537_b(): Int {` (行25)
- `fun func_110125_a(p_110125_1_: IIcon) {` (行29)
- `fun func_70536_a(p_70536_1_: Int) {` (行33)
