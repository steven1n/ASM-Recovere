# 精读材料: TileCIWSBlock1B
> 源文件: asm/weapon/ciwsBlock1B/TileCIWSBlock1B.kt  总行数: 363

## 类声明
```
public class TileCIWSBlock1B : TileAutoWeapon, IPowerControlledByUser, ISimpleBulletWeapon {
public open val launcherType: LauncherType = LauncherType.CIWS

public open var bulletStack: Int
internal final set

public final var gunAng: Double
private set
```

## 算法密集方法（3个，建议逐行精读）

### `override fun func_145845_h() {`  (行 114-193, 80行)
```kotlin
   override fun func_145845_h() {
      this.tryInitEntity()
      if (!this.field_145850_b.field_72995_K) {
         if (this.getPower()
            && this.getBulletStack() >= 3) {
            val var10001: EntityRadar = EntityRadar.INSTANCE
            val var10002: TileAutoWeapon = this
            val var10003: WeaponEntity = this.getTargetLongPair()
               .target as WeaponEntity
            val var10006: AngleRange = AngleRangeKt.angleRangeTo(-25.0, 85.0)
            val var10007: AngleRange = this.getYawRange()
            val var10008: Boolean = this.getUpdateCnt() >= 5
            val var10009: World = this.field_145850_b
            this.setTargetLongPair(var10001.autoWeaponRadar(var10002, var10003, 55.0, 27, var10006, var10007, var10008, KotlinUtil.getLoadedEntitiesList(var10009)))
            val bullet: Int
            this.setUpdateCnt((bullet = this.getUpdateCnt()) + 1)
            if (bullet >= 5) {
               this.setUpdateCnt(0)
            }
         } else {
            this.getTargetLongPair()
               .target = (Data)(null as WeaponEntityData)
            this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
            this.setTangPitch(0.0)
         }
      }

      super.func_145845_h()
      if (this.getTargetLongPair()
               .target
            != null
         && !this.field_145850_b.field_72995_K
         && this.getBulletStack() >= 3) {
         if (this.launching == 0) {
            PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_start", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         } else if (this.launching % 20 == 0) {
            PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_launch", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         }

         var var3: EntityBulletCIWS = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(3)
         var3 = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(2)
         var3 = EntityBulletCIWS(
            this.field_145850_b,
            this,
            this.getAngPitch(),
            this.getAngYaw(),
            55.0,
            this.getTargetLongPair()
               .Long
         )
         this.field_145850_b.func_72838_d(var3)
         var3.firstUpdate(1)
         this.setBulletStack(this.getBulletStack() - 3)
         this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, GunMessage(this))
         val var2: Int = this.launching++
      } else if (this.launching > 0) {
         PacketHandlerASM.sendPacketAround(PositionSoundMessage("aegissystemmod:ciws_stop", this.field_145851_c, this.field_145848_d, this.field_145849_e), this.field_145850_b.field_73011_w.field_76574_g, (double)this.field_145851_c, (double)this.field_145848_d, (double)this.field_145849_e, 500.0)
         this.launching = 0
      }
   }
```

### `public override fun fire() {`  (行 195-279, 85行)
```kotlin
   public override fun fire() {
      this.gunAng += 36.0
      if (this.gunAng >= 360) {
         this.gunAng = 0.0
      }

      if (this.field_145850_b.field_72995_K) {
         val xz: Double = Math.cos(Math.toRadians(this.getAngPitch()))
         val var8: Vec3D = Vec3D(
                  xz
                     * Math.cos(Math.toRadians(this.getAngYaw())),
                  Math.sin(Math.toRadians(this.getAngPitch())),
                  xz
                     * Math.sin(Math.toRadians(this.getAngYaw()))
               ).normalized().times(2.5)
         var vecH: Vec3D = Vec3D(var8.x, var8.y, var8.z).times(2.5)
         var i: Int = 1

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var6: Byte = 1
         while (true) {
            if (i >= var6) break
            var var10000: CustomParticle = CustomParticle.INSTANCE
            var var10001: World = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPWEF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.04, vecH.y * 0.04, vecH.z * 0.04, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPS, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.85)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.1, vecH.y * 0.1, vecH.z * 0.1, 0.0)
            var10000 = CustomParticle.INSTANCE
            var10001 = this.field_145850_b
            var10000.spawnParticle(var10001, ParticleType.CPS, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.12, vecH.y * 0.12, vecH.z * 0.12, 0.8)
            vecH = vecH.times(1.5)

            i--
         }

         vecH = vecH.times(0.5)
         i = 20

         // $VF: Unable to resugar Kotlin loop from Java for loop
         val var11: Byte = 1
         while (true) {
            if (i >= var11) break
            var var15: CustomParticle = CustomParticle.INSTANCE
            var var23: World = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.07, vecH.y * 0.07, vecH.z * 0.07, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.08, vecH.y * 0.08, vecH.z * 0.08, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPDSM, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.09, vecH.y * 0.09, vecH.z * 0.09, 0.0)
            var15 = CustomParticle.INSTANCE
            var23 = this.field_145850_b
            var15.spawnParticle(var23, ParticleType.CPAF, (double)this.field_145851_c + 0.5 + var8.x, (double)this.field_145848_d
                  + this.getGunHeight()
                  + var8.y, (double)this.field_145849_e + 0.5 + var8.z, vecH.x * 0.11, vecH.y * 0.11, vecH.z * 0.11, 0.0)
            vecH = vecH.times(1.2)

            i--
         }
      }
   }
```

### `public override fun addBullet(`is`: ItemStack): Boolean {`  (行 287-303, 17行)
```kotlin
   public override fun addBullet(`is`: ItemStack): Boolean {
      if (`is`.func_77973_b() is ItemBulletCIWS
         && this.getBulletStack() < 1550) {
         val nk: Int = 1550 - this.getBulletStack()
         if (`is`.field_77994_a * 50 < nk) {
            this.setBulletStack(this.getBulletStack() + `is`.field_77994_a * 50)
            `is`.field_77994_a = 0
         } else {
            `is`.func_77979_a(nk / 50 + (if (nk % 50 > 0) 1 else 0))
            this.setBulletStack(1550)
         }

         return true
      } else {
         return false
      }
   }
```

## 简单方法（18个，getter/setter/短方法，折叠）
- `protected open var targetLongPair: TargetLongPair<WeaponEntity> = TileAutoWeapon.TargetLongPair(null, 0, 3, null)` (行53)
- `public open set(power) {` (行60)
- `public TileCIWSBlock1B.Companion Companion = TileCIWSBlock1B.Companion(null);` (行76)
- `public override fun initEntity() {` (行84)
- `public open get() {` (行97)
- `public final get() {` (行103)
- `fun func_145843_s() {` (行108)
- `public open get() {` (行282)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行306)
- `public override fun syncDataToClient() {` (行311)
- `public open get() {` (行316)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行321)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行331)
- `override fun canChangePower(): Boolean {` (行337)
- `override fun getPowerName(): java.lang.String {` (行341)
- `public final get() {` (行347)
- `public fun getYawRange(metadata: Int): AngleRange {` (行354)
- `public fun getSenderName(): IChatComponent {` (行358)
