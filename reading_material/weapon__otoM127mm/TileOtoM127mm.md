# 精读材料: TileOtoM127mm
> 源文件: asm/weapon/otoM127mm/TileOtoM127mm.kt  总行数: 200

## 类声明
```
public class TileOtoM127mm : TileNavalGun, ISimpleBulletWeapon {
public open val launcherType: LauncherType = LauncherType.Oto127mm

public open var bulletStack: Int
internal final set

public open val bulletSpeed: Double = 52.58
public open val maxTime: Int = 760
```

## 算法密集方法（2个，建议逐行精读）

### `public override fun addBullet(`is`: ItemStack): Boolean {`  (行 99-122, 24行)
```kotlin
   public override fun addBullet(`is`: ItemStack): Boolean {
      val var10001: Item = `is`.func_77973_b()
      if (this.canChargeType(var10001)
         && this.getBulletStack()
            < this.getMaxStackSize()) {
         val nk: Int = this.getMaxStackSize()
            - this.getBulletStack()
            if (`is`.field_77994_a < nk) {
            this.setBulletStack(this.getBulletStack() + `is`.field_77994_a)
            `is`.field_77994_a = 0
         } else {
            `is`.func_77979_a(nk)
            this.setBulletStack(this.getMaxStackSize())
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

### `public override fun fire() {`  (行 134-178, 45行)
```kotlin
   public override fun fire() {
      this.setBulletStack(this.getBulletStack() + -1)
      this.setGunLong(0.6)
      this.setFireTime(this.getDefaultCoolingTime())
      this.setReloading(true)
      if (this.field_145850_b.field_72995_K) {
         val vec: Vec3D = Mat3x3D.Companion.rotateMatrix(-Math.toRadians(this.getAngYaw()), 0.0, 1.0, 0.0).times(Mat3x3D.Companion.rotateMatrix(Math.toRadians(this.getAngPitch()), 0.0, 0.0, 1.0)).times(Vec3D(5.6 - this.getGunLong(), 0.0, 0.0))
         var vecH: Vec3D = Vec3D(vec.x, vec.y, vec.z).times(2)
         var i: Int = 10

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var4: Byte = 1
         while (true) {
            if (i >= var4) break
            var var10000: CustomParticle = CustomParticle.INSTANCE
            var var10001: World = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.04, vecH.y * 0.04, vecH.z * 0.04, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.05, vecH.y * 0.05, vecH.z * 0.05, 0.85)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.06, vecH.y * 0.06, vecH.z * 0.06, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.8)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09, 0.75)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWE, (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1, 0.0)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09)
            this.field_145850_b.func_72869_a("explode", (double)this.field_145851_c + 0.5 + vec.x, (double)this.field_145848_d + this.getGunHeight() + vec.y, (double)this.field_145849_e + 0.5 + vec.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1)
            vecH = vecH.times(0.9)

            i--
         }
      }
   }
```

## 简单方法（14个，getter/setter/短方法，折叠）
- `public override fun makeBulletEntity(limit: Int): EntityWeaponBase {` (行47)
- `public override fun makeCartridge(): EntityWeaponBase {` (行59)
- `public override fun canChargeType(item: Item): Boolean {` (行64)
- `public override fun getSenderName(): IChatComponent {` (行68)
- `public open get() {` (行73)
- `public open get() {` (行79)
- `public open get() {` (行85)
- `override fun func_145845_h() {` (行90)
- `public override fun canLaunching(): Boolean {` (行94)
- `public override fun spawnCoolingWaterParticle() {` (行124)
- `public override fun getRenderBoundingBox(): AxisAlignedBB {` (行181)
- `public override fun syncDataToClient() {` (行186)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行190)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行195)
