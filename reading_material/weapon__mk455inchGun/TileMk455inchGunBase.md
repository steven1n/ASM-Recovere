# 精读材料: TileMk455inchGunBase
> 源文件: asm/weapon/mk455inchGun/TileMk455inchGunBase.kt  总行数: 238

## 类声明
```
public abstract class TileMk455inchGunBase : TileNavalGun {
public open val bulletSpeed: Double = 52.58
public open val maxTime: Int = 760
public open val maxStackSize: Int = 66
public open val yawRange: AngleRange = -this.yawMaxMin angleRangeTo this.yawMaxMin
public open val pitchRange: AngleRange = -15.0 angleRangeTo 83.0
public open val defaultCoolingTime: Int = 60
public final val rotationAxisHeight: Double = 2.23
```

## 算法密集方法（3个，建议逐行精读）

### `override fun func_145845_h() {`  (行 97-118, 22行)
```kotlin
   override fun func_145845_h() {
      if (0 < this.cntBulletTransprt) {
         val var1: Int = this.cntBulletTransprt
         this.cntBulletTransprt += -1
      }

      if (this.getPower()) {
         if (this.bulletStack1 < this.bulletStack1Max && 0 < this.bulletStack2 && this.cntBulletTransprt == 0) {
            var var2: Int = this.bulletStack1++
            var2 = this.bulletStack2
            this.bulletStack2 += -1
            this.cntBulletTransprt = this.bulletTransprtInterval
         }
      } else if (this.bulletStack2 < this.bulletStack2Max && 0 < this.bulletStack1 && this.cntBulletTransprt == 0) {
         var var4: Int = this.bulletStack1
         this.bulletStack1 += -1
         var4 = this.bulletStack2++
         this.cntBulletTransprt = this.bulletTransprtInterval
      }

      super.func_145845_h()
   }
```

### `public override fun addBullet(`is`: ItemStack): Boolean {`  (行 124-145, 22行)
```kotlin
   public override fun addBullet(`is`: ItemStack): Boolean {
      val var10001: Item = `is`.func_77973_b()
      if (this.canChargeType(var10001)
         && this.bulletStack2 < this.bulletStack2Max) {
         val nk: Int = this.bulletStack2Max - this.bulletStack2
         if (`is`.field_77994_a < this.bulletStack2Max - this.bulletStack2) {
            this.bulletStack2 = this.bulletStack2 + `is`.field_77994_a
            `is`.field_77994_a = 0
         } else {
            `is`.func_77979_a(nk)
            this.bulletStack2 = this.bulletStack2Max
         }

         if (!this.field_145850_b.field_72995_K) {
            this.syncDataToClient()
         }

         return true
      } else {
         return false
      }
   }
```

### `public override fun fire() {`  (行 157-202, 46行)
```kotlin
   public override fun fire() {
      val vec: Int = this.bulletStack1
      this.bulletStack1 += -1
      this.setGunLong(0.6)
      this.setFireTime(this.getDefaultCoolingTime())
      this.setReloading(true)
      if (this.field_145850_b.field_72995_K) {
         val var5: Vec3D = Mat3x3D.Companion.rotateMatrix(-Math.toRadians(this.getAngYaw()), 0.0, 1.0, 0.0).times(Mat3x3D.Companion.rotateMatrix(Math.toRadians(this.getAngPitch()), 0.0, 0.0, 1.0)).times(Vec3D(7.8 - this.getGunLong(), 0.3, 0.0)).plus(Mat3x3D.Companion.rotateMatrix(-Math.toRadians(this.getAngYaw()), 0.0, 1.0, 0.0).times(Vec3D(-0.192, 0, 0)))
         var vecH: Vec3D = Vec3D(var5.x, var5.y, var5.z).times(2)
         var i: Int = 10

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var4: Byte = 1
         while (true) {
            if (i >= var4) break
            var var10000: CustomParticle = CustomParticle.INSTANCE
            var var10001: World = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.04, vecH.y * 0.04, vecH.z * 0.04, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.05, vecH.y * 0.05, vecH.z * 0.05, 0.85)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.06, vecH.y * 0.06, vecH.z * 0.06, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.8)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09, 0.75)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1, 0.0)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + var5.x, (double)this.field_145848_d + this.rotationAxisHeight + var5.y, (double)this.field_145849_e + 0.5 + var5.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1)
            vecH = vecH.times(0.9)

            i--
         }
      }
   }
```

## 简单方法（15个，getter/setter/短方法，折叠）
- `public override fun makeBulletEntity(limit: Int): EntityWeaponBase {` (行47)
- `public override fun makeCartridge(): EntityWeaponBase {` (行59)
- `public override fun canChargeType(item: Item): Boolean {` (行65)
- `public override fun getSenderName(): IChatComponent {` (行69)
- `public open get() {` (行74)
- `public open get() {` (行80)
- `public open get() {` (行86)
- `public open get() {` (行92)
- `public override fun canLaunching(): Boolean {` (行120)
- `public override fun spawnCoolingWaterParticle() {` (行147)
- `public override fun getRenderBoundingBox(): AxisAlignedBB {` (行205)
- `public override fun syncDataToClient() {` (行210)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行216)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行222)
- `open fun TileMk455inchGunBase() {` (行228)
