# 精读材料: CustomParticleBase
> 源文件: asm/particle/CustomParticleBase.kt  总行数: 65

## 类声明
```
public abstract class CustomParticleBase : EntityFX {
protected final lateinit var renderer: TextureManager
internal set

protected final var smokeParticleScale: Float
internal set

@JvmStatic
```

## 算法密集方法（1个，建议逐行精读）

### `open fun func_70539_a(`  (行 22-37, 16行)
```kotlin
   open fun func_70539_a(
      p_70539_1_: Tessellator, p_70539_2_: Float, p_70539_3_: Float, p_70539_4_: Float, p_70539_5_: Float, p_70539_6_: Float, p_70539_7_: Float
   ) {
      this.renderer.func_110577_a(PARTICLE_TEXTURES)
      var f6: Float = this.field_70547_e / (this.field_70546_d + p_70539_2_) * 32.0F
      if (this.field_70547_e / (this.field_70546_d + p_70539_2_) * 32.0F < 0.0F) {
         f6 = 0.0F
      }

      if (f6 > 1.0F) {
         f6 = 1.0F
      }

      this.field_70544_f = this.smokeParticleScale * f6
      super.func_70539_a(p_70539_1_, p_70539_2_, p_70539_3_, p_70539_4_, p_70539_5_, p_70539_6_, p_70539_7_)
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `open fun func_70013_c(p_70013_1_: Float): Float {` (行39)
- `open fun CustomParticleBase(p_i1218_1_: World?, p_i1218_2_: Double, p_i1218_4_: Double, p_i1218_6_: Double) {` (行52)
- `open fun CustomParticleBase(p_i1219_1_: World?, p_i1219_2_: Double, p_i1219_4_: Double, p_i1219_6_: Double, p_i1219_12_: Double) {` (行56)
