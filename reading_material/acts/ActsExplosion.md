# 精读材料: ActsExplosion
> 源文件: asm/acts/ActsExplosion.java  总行数: 77

## 类声明
```
public class ActsExplosion extends Explosion {
private final World worldObj;

```

## 算法密集方法（1个，建议逐行精读）

### `public void func_77278_a() {`  (行 23-63, 41行)
```kotlin
   public void func_77278_a() {
      float f = this.field_77280_f;
      this.field_77280_f *= 2.0F;
      int i = MathHelper.func_76128_c(this.field_77284_b - this.field_77280_f - 1.0);
      int j = MathHelper.func_76128_c(this.field_77284_b + this.field_77280_f + 1.0);
      int k = MathHelper.func_76128_c(this.field_77285_c - this.field_77280_f - 1.0);
      int i2 = MathHelper.func_76128_c(this.field_77285_c + this.field_77280_f + 1.0);
      int l = MathHelper.func_76128_c(this.field_77282_d - this.field_77280_f - 1.0);
      int j2 = MathHelper.func_76128_c(this.field_77282_d + this.field_77280_f + 1.0);
      List list = this.worldObj.func_72839_b(this.field_77283_e, AxisAlignedBB.func_72330_a(i, k, l, j, i2, j2));
      ForgeEventFactory.onExplosionDetonate(this.worldObj, this, list, this.field_77280_f);
      Vec3 vec3 = Vec3.func_72443_a(this.field_77284_b, this.field_77285_c, this.field_77282_d);

      for (int i1 = 0; i1 < list.size(); i1++) {
         Entity entity = (Entity)list.get(i1);
         double d4 = entity.func_70011_f(this.field_77284_b, this.field_77285_c, this.field_77282_d)
            / this.field_77280_f;
         if (d4 <= 1.0) {
            double d5 = entity.field_70165_t - this.field_77284_b;
            double d6 = entity.field_70163_u
               + entity.func_70047_e()
               - this.field_77285_c;
            double d7 = entity.field_70161_v - this.field_77282_d;
            double d9 = MathHelper.func_76133_a(d5 * d5 + d6 * d6 + d7 * d7);
            if (d9 != 0.0) {
               d5 /= d9;
               d6 /= d9;
               d7 /= d9;
               double d10 = this.worldObj.func_72842_a(vec3, entity.field_70121_D);
               double d11 = (1.0 - d4) * d10;
               entity.func_70097_a(DamageSource.func_94539_a(this), (int)((d11 * d11 + d11) / 2.0 * 8.0 * this.field_77280_f + 1.0));
               double d8 = EnchantmentProtection.func_92092_a(entity, d11);
               entity.field_70159_w += d5 * d8;
               entity.field_70181_x += d6 * d8;
               entity.field_70179_y += d7 * d8;
            }
         }
      }

      this.field_77280_f = f;
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public ActsExplosion(World worldObj, Entity p_i1948_2_, double p_i1948_3_, double p_i1948_5_, double p_i1948_7_, float p_i1948_9_) {` (行18)
- `public void func_77279_a(boolean p_77279_1_) {` (行65)
