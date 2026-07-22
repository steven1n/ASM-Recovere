# 精读材料: CustomParticleDarkSmoke
> 源文件: asm/particle/CustomParticleDarkSmoke.kt  总行数: 161

## 类声明
```
public class CustomParticleDarkSmoke(renderer: TextureManager,
p_i1226_1_: World?,
p_i1226_2_: Double,
p_i1226_4_: Double,
p_i1226_6_: Double,
p_i1226_8_: Double,
p_i1226_10_: Double,
p_i1226_12_: Double,
```

## 算法密集方法（3个，建议逐行精读）

### `fun func_70070_b(p_70070_1_: Float): Int {`  (行 33-54, 22行)
```kotlin
   fun func_70070_b(p_70070_1_: Float): Int {
      var brightByTime: Float = this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_)
      if (this.field_70547_e / ((float)this.field_70546_d * 2 + p_70070_1_) < 0.0F) {
         brightByTime = 0.0F
      }

      if (brightByTime > 1.0F) {
         brightByTime = 1.0F
      }

      this.field_82339_as = brightByTime * 0.2F
      brightByTime = brightByTime * 0.2F
      val i: Int = super.func_70070_b(p_70070_1_)
      var j: Int = i and 120
      val k: Int = i shr 14 and 120
      j = (int)((j + (int)(brightByTime * 5.0F * 16.0F)) * 0.5)
      if ((int)((j + (int)(brightByTime * 5.0F * 16.0F)) * 0.5) > 85) {
         j = 85
      }

      (j or k) shl 7
   }
```

### `override fun func_70539_a(`  (行 56-94, 39行)
```kotlin
   override fun func_70539_a(
      tessellator: Tessellator, partialTickTime: Float, rotationX: Float, rotationXZ: Float, rotationZ: Float, rotationYZ: Float, rotationXY: Float
   ) {
      this.field_70550_a = FireParticleIIconManager.INSTANCE.getCustomIcon(this.field_70146_Z.nextInt(4))
      var scaleByTimes: Float = this.field_70547_e / (this.field_70546_d + partialTickTime) * 32.0F
      if (this.field_70547_e / (this.field_70546_d + partialTickTime) * 32.0F < 0.0F) {
         scaleByTimes = 0.0F
      }

      if (scaleByTimes > 1.0F) {
         scaleByTimes = 1.0F
      }

      this.field_70544_f = this.getSmokeParticleScale()
         * scaleByTimes
         * 3.0F
         * 1.5F
         var minU: Float = 0.0F
      var maxU: Float = 0.0F + 0.015609375F
      var minV: Float = 0.0F
      var maxV: Float = 0.0F + 0.015609375F
      val vertexScale: Float = 0.1F * this.field_70544_f
      if (this.field_70550_a != null) {
         minU = this.field_70550_a.func_94214_a((double)0)
         maxU = this.field_70550_a.func_94214_a((double)16)
         minV = this.field_70550_a.func_94207_b((double)0)
         maxV = this.field_70550_a.func_94207_b((double)16.0F)
      }

      GL11.glBlendFunc(770, 1)
      val x: Float = (float)(this.field_70169_q + (this.field_70165_t - this.field_70169_q) * partialTickTime - EntityFX.field_70556_an)
      val y: Float = (float)(this.field_70167_r + (this.field_70163_u - this.field_70167_r) * partialTickTime - EntityFX.field_70554_ao)
      val z: Float = (float)(this.field_70166_s + (this.field_70161_v - this.field_70166_s) * partialTickTime - EntityFX.field_70555_ap)
      tessellator.func_78369_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as)
      tessellator.func_78374_a((double)(x - rotationX * vertexScale - rotationYZ * vertexScale), (double)(y - rotationXZ * vertexScale), (double)(z - rotationZ * vertexScale - rotationXY * vertexScale), (double)minU, (double)maxV)
      tessellator.func_78374_a((double)(x - rotationX * vertexScale + rotationYZ * vertexScale), (double)(y + rotationXZ * vertexScale), (double)(z - rotationZ * vertexScale + rotationXY * vertexScale), (double)minU, (double)minV)
      tessellator.func_78374_a((double)(x + rotationX * vertexScale + rotationYZ * vertexScale), (double)(y + rotationXZ * vertexScale), (double)(z + rotationZ * vertexScale + rotationXY * vertexScale), (double)maxU, (double)minV)
      tessellator.func_78374_a((double)(x + rotationX * vertexScale - rotationYZ * vertexScale), (double)(y - rotationXZ * vertexScale), (double)(z + rotationZ * vertexScale - rotationXY * vertexScale), (double)maxU, (double)maxV)
   }
```

### `fun func_70071_h_() {`  (行 96-125, 30行)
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

## 简单方法（1个，getter/setter/短方法，折叠）
- `fun func_70537_b(): Int {` (行29)
