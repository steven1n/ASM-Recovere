# 精读材料: EntityTcTM
> 源文件: asm/missile/entity/EntityTcTM.kt  总行数: 387

## 类声明
```
public class EntityTcTM : EntityMissile {
public final var waypoints: MutableList<Vec3D> = ArrayList() as java.util.List
internal set

public final var nextWaypointIndex: Int = 1
internal set

@JvmStatic
```

## 算法密集方法（4个，建议逐行精读）

### `public EntityTcTM.Companion Companion = EntityTcTM.Companion(null);`  (行 39-64, 26行)
```kotlin
   public EntityTcTM.Companion Companion = EntityTcTM.Companion(null);

   protected override fun explode(explosionEntity: Entity) {
      var var10000: Double = this.field_70165_t
      var var10001: TileLauncherBase = this.getTileLauncher()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      val x: Double = var10000 - var10001.field_145851_c
      var10000 = this.field_70161_v
      var10001 = this.getTileLauncher()
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      if (Math.sqrt(x * x + (var10000 - (double)var10001.field_145849_e) * (var10000 - (double)var10001.field_145849_e))
         > 500.0) {
         val random: Random = Random()
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t, this.field_70163_u, this.field_70161_v, 25.6F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 2.0 - 1.0, this.field_70163_u + random.nextDouble() * 2.0 - 1.0, this.field_70161_v + random.nextDouble() * 2.0 - 1.0, 24.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 4.0 - 2.0, this.field_70163_u + random.nextDouble() * 4.0 - 2.0, this.field_70161_v + random.nextDouble() * 4.0 - 2.0, 23.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 6.0 - 3.0, this.field_70163_u + random.nextDouble() * 6.0 - 3.0, this.field_70161_v + random.nextDouble() * 6.0 - 3.0, 22.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 8.0 - 4.0, this.field_70163_u + random.nextDouble() * 8.0 - 4.0, this.field_70161_v + random.nextDouble() * 8.0 - 4.0, 21.0F, true)
      }
   }
```

### `private fun lunchFireParticle(type: String, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double) {`  (行 93-168, 76行)
```kotlin
   private fun lunchFireParticle(type: String, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double) {
      var vx: Double = 0.0
      var vz: Double = 0.0
      var i: Int = cnt

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var13: Byte = 1
      while (true) {
         if (i >= var13) break
         val bvx: Boolean = this.getRandom().nextBoolean()
         val bvz: Boolean = this.getRandom().nextBoolean()
         var vy: Double = 0.0
         if (moveXZ > moveY) {
            vx = this.getRandom().getRandomDouble(moveXZ)
            vz = this.getRandom().getRandomDouble(moveXZ)
            vy = this.getRandom().getRandomDouble(moveY * ((vx + vz) / (moveXZ + moveXZ)) * 1.5, moveY * ((vx + vz) / (moveXZ + moveXZ)) * 0.5)
            if (bvx) {
               vx = -vx
            }

            if (bvz) {
               vz = -vz
            }
         } else {
            vy = this.getRandom().getRandomDouble(moveY)
            val var35: Double = vy / moveY
            vx = this.getRandom().getRandomDouble(moveXZ * 1.5 * (vy / moveY))
            if (bvx) {
               vx = -vx
            }

            vz = this.getRandom().getRandomDouble(moveXZ * 1.5 * var35)
            if (bvz) {
               vz = -vz
            }
         }

         var var36: Double = this.getRandom().getRandomDouble(0.14)
         if (bvx) {
            var36 = -var36
         }

         var var37: Double = this.getRandom().getRandomDouble(1.45)
         if (bvx) {
            var37 = -var37
         }

         var rz: Double = this.getRandom().getRandomDouble(0.14)
         if (bvz) {
            rz = -rz
         }

         var rZ: Double = this.getRandom().getRandomDouble(1.45)
         if (bvz) {
            rZ = -rZ
         }

         this.field_70170_p.func_72869_a(type, xyz[1].x + var36, xyz[1].y, xyz[1].z + rz, vx, vy, vz)
         val var38: Double
         val var39: Double
         val var40: Double
         if (this.isTileMeta2()) {
            var38 = xyz[0].x + var37
            var39 = xyz[0].y
            var40 = xyz[0].z + rz
         } else {
            var38 = xyz[0].x + var36
            var39 = xyz[0].y
            var40 = xyz[0].z + rZ
         }

         this.field_70170_p.func_72869_a(type, var38, var39, var40, vx, vy, vz)

         i--
      }
   }
```

### `private fun lunchFireParticle(type: ParticleType, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double, killY: Double) {`  (行 170-249, 80行)
```kotlin
   private fun lunchFireParticle(type: ParticleType, xyz: Array<Vec3D>, cnt: Int, moveXZ: Double, moveY: Double, killY: Double) {
      var vx: Double = 0.0
      var vz: Double = 0.0
      var i: Int = cnt

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var15: Byte = 1
      while (true) {
         if (i >= var15) break
         val bvx: Boolean = this.getRandom().nextBoolean()
         val bvz: Boolean = this.getRandom().nextBoolean()
         var vy: Double = 0.0
         if (moveXZ > moveY) {
            vx = this.getRandom().getRandomDouble(moveXZ, 0.0)
            vz = this.getRandom().getRandomDouble(moveXZ, 0.0)
            vy = this.getRandom().getRandomDouble(moveY * ((vx + vz) / (moveXZ + moveXZ)) * 1.5, moveY * ((vx + vz) / (moveXZ + moveXZ)) * 0.5)
            if (bvx) {
               vx = -vx
            }

            if (bvz) {
               vz = -vz
            }
         } else {
            vy = this.getRandom().getRandomDouble(moveY, 0.0)
            val var37: Double = vy / moveY
            vx = this.getRandom().getRandomDouble(moveXZ * 1.5 * (vy / moveY), 0.0)
            if (bvx) {
               vx = -vx
            }

            vz = this.getRandom().getRandomDouble(moveXZ * 1.5 * var37, 0.0)
            if (bvz) {
               vz = -vz
            }
         }

         var var38: Double = this.getRandom().getRandomDouble(0.14, 0.0)
         if (bvx) {
            var38 = -var38
         }

         var var39: Double = this.getRandom().getRandomDouble(1.45, 0.0)
         if (bvx) {
            var39 = -var39
         }

         var rz: Double = this.getRandom().getRandomDouble(0.14, 0.0)
         if (bvz) {
            rz = -rz
         }

         var rZ: Double = this.getRandom().getRandomDouble(1.45, 0.0)
         if (bvz) {
            rZ = -rZ
         }

         var fx: Double = xyz[1].x + var38
         var fy: Double = xyz[1].y
         var fz: Double = xyz[1].z + rz
         var var10000: CustomParticle = CustomParticle.INSTANCE
         var var10001: World = this.field_70170_p
         var10000.spawnParticle(var10001, type, fx, fy, fz, vx, vy, vz, killY)
         if (this.isTileMeta2()) {
            fx = xyz[0].x + var39
            fy = xyz[0].y
            fz = xyz[0].z + rz
         } else {
            fx = xyz[0].x + var38
            fy = xyz[0].y
            fz = xyz[0].z + rZ
         }

         var10000 = CustomParticle.INSTANCE
         var10001 = this.field_70170_p
         var10000.spawnParticle(var10001, type, fx, fy, fz, vx, vy, vz, killY)

         i--
      }
   }
```

### `private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double, fY: Boolean, f: Boolean, limitsAccPitch: Double = -1.0, maxG: Double = 20.0) {`  (行 259-353, 95行)
```kotlin
   private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double, fY: Boolean, f: Boolean, limitsAccPitch: Double = -1.0, maxG: Double = 20.0) {
      var ro: Double = 0.0
val h: Double = this.field_70163_u
ro = EntityMissile.Companion.getDensity(this.field_70163_u)
val Mn: Double = UnitUtil.INSTANCE.meterPerTick2Mach(h, this.getSpeed())
var Th: Double = 0.0
var CD0: Double = 0.0
val t: Double = this.getEntityAge()
var m: Double = 0.0
m = if (t <= 240) 1587 - t else (if (t <= 130320.0) 1316.1 - 0.0046 * t else 348.35)
Th = if (t <= 240)
   81.5
   else
   (
      if (t <= 130320.0)
         (
            if (this.getSpeed() < 12.0)
               8.25
               else
               (
                  if (this.getSpeed() < 12.2)
                     2.1
                     else
                     (
                        if (this.getSpeed() < 12.3)
                           this.getOldD()
                           else
                           (if (this.getSpeed() < 12.4) 2.0 else 0.0)
                     )
               )
         )
         else
         0.0
   )
   CD0 = if (Th > 0)
   (
      if (Mn < 0.9)
         0.15
         else
         (
            if (Mn < 1.1)
               0.65 * Mn - 0.435
               else
               (
                  if (Mn < 1.2)
                     0.28
                     else
                     (
                        if (Mn < 2.0)
                           -0.125 * Mn + 0.43
                           else
                           (
                              if (Mn < 3.0)
                                 -0.05 * Mn + 0.28
                                 else
                                 (if (Mn < 4.0) -0.02 * Mn + 0.19 else (if (Mn < 5.0) -0.01 * Mn + 0.15 else (if (Mn < 6.0) -0.004 * Mn + 0.12 else 0.1)))
                           )
                     )
               )
         )
   )
   else
   (
      if (Mn < 0.9)
         0.25
         else
         (
            if (Mn < 1.1)
               1.05 * Mn - 0.695
               else
               (
                  if (Mn < 1.2)
                     0.46
                     else
                     (
                        if (Mn < 2.0)
                           -0.215 * Mn + 0.715
                           else
                           (
                              if (Mn < 3.0)
                                 -0.07 * Mn + 0.43
                                 else
                                 (if (Mn < 4.0) -0.04 * Mn + 0.34 else (if (Mn < 5.0) -0.03 * Mn + 0.3 else (if (Mn < 6.0) -0.02 * Mn + 0.25 else 0.13)))
                           )
                     )
               )
         )
   )
         when (EntityTcTM$WhenMappings.$EnumSwitchMapping$1[this.getMode().ordinal()]) {
         1 -> this.motion(4.11, 0.212, m, Th, CD0, tAngPitch, tAngYaw, aAO, mAP, 0.35, fY, f, limitsAccPitch, maxG, this.getPhase() === EntityMissile.FlightPhase.STARE, true)
         2 -> this.motion(2.89, 0.212, m, Th, CD0, tAngPitch, tAngYaw, aAO, mAP, 0.35, fY, f, limitsAccPitch, maxG, true, true)
         3 -> this.motion(2.89, 0.212, m, 0.0, CD0, tAngPitch, tAngYaw, aAO, mAP, 0.35, fY, f, limitsAccPitch, maxG, true, true)
         else -> {}
      }
   }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `public fun tryStepForward(): Boolean {` (行82)
- `private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double) {` (行251)
- `private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double, limitsAccPitch: Double) {` (行255)
- `public override fun getLaunchingSound(): String {` (行355)
- `public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {` (行359)
