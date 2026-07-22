package com.gitlab.minecraft_defense_force.asm.missile.entity

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.UnitUtil
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.TargetType
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.particle.CustomParticle
import com.gitlab.minecraft_defense_force.asm.particle.ParticleType
import com.gitlab.minecraft_defense_force.asm.toolStruct.ASMRandom
import com.gitlab.minecraft_defense_force.asm.toolStruct.CMath
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import java.util.Random
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.DoubleCompanionObject
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class EntitySM2 : EntityMissile {
   private final var flag_43: Boolean = true

   private final val isLimitingAccPitch: Boolean by LazyKt.lazy(
      {
         return Vec3D(
                     EntitySM2.this.getTermX(),
                     EntitySM2.this.getTermY(),
                     EntitySM2.this.getTermZ()
                  ).minus(KotlinUtil.getPos(EntitySM2.this)).getNormPow2()
            > 400000000
         } as Function0
   )
      private final get() {
         return this.isLimitingAccPitch$delegate.getValue() as java.lang.Boolean.booleanValue()
      }


   public final var lostOrHiddenDestroyTimer: Int
      internal set

   private final var targetHeightOffset: Double
   @JvmStatic
   public double UPLimitsAccPitch = 0.001;
   @JvmStatic
   public double Ang43Height = 0.7;
   @JvmStatic
   public EntitySM2.Companion Companion = EntitySM2.Companion(null);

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
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t, this.field_70163_u, this.field_70161_v, 16.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 2.0 - 1.0, this.field_70163_u + random.nextDouble() * 2.0 - 1.0, this.field_70161_v + random.nextDouble() * 2.0 - 1.0, 15.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 4.0 - 2.0, this.field_70163_u + random.nextDouble() * 4.0 - 2.0, this.field_70161_v + random.nextDouble() * 4.0 - 2.0, 14.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 6.0 - 3.0, this.field_70163_u + random.nextDouble() * 6.0 - 3.0, this.field_70161_v + random.nextDouble() * 6.0 - 3.0, 13.0F, true)
         this.field_70170_p.func_72876_a(explosionEntity, this.field_70165_t + random.nextDouble() * 8.0 - 4.0, this.field_70163_u + random.nextDouble() * 8.0 - 4.0, this.field_70161_v + random.nextDouble() * 8.0 - 4.0, 12.0F, true)
      }
   }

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

   private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double) {
      EntitySM2.motion$default(this, tAngPitch, tAngYaw, aAO, mAP, true, true, 0.0, 0.0, 192, null)
   }

   private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double, limitsAccPitch: Double) {
      EntitySM2.motion$default(this, tAngPitch, tAngYaw, aAO, mAP, true, true, limitsAccPitch, 0.0, 128, null)
   }

   private fun motion(tAngPitch: Double, tAngYaw: Double, aAO: Double, mAP: Double, fY: Boolean, f: Boolean, limitsAccPitch: Double = -1.0, maxG: Double = 20.0) {
      var ro: Double = 0.0
      val h: Double = this.field_70163_u
      ro = EntityMissile.Companion.getDensity(this.field_70163_u)
      val Mn: Double = UnitUtil.INSTANCE.meterPerTick2Mach(h, this.getSpeed())
      val Th: Double = 0.0
      val CD0: Double = 0.0
      val t: Double = this.getEntityAge()
      val m: Double = 0.0
      EntityMissile.motion$default(this, 1.62, 0.0924, if (t <= 175.0) 706.7 - 0.9 * t else (if (t <= 750.0) 549.1 - 0.275 * t else 348.35),
         if (t <= 175.0) 117.75 - 10.0 * ro else (if (t <= 750.0) 36.0 - 3.0612 * ro else 0.0),
         if (t <= 750.0)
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
                                          (
                                             if (Mn < 4.0)
                                                -0.02 * Mn + 0.19
                                                else
                                                (if (Mn < 5.0) -0.01 * Mn + 0.15 else (if (Mn < 6.0) -0.004 * Mn + 0.12 else 0.1))
                                          )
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
                                          (
                                             if (Mn < 4.0)
                                                -0.04 * Mn + 0.34
                                                else
                                                (if (Mn < 5.0) -0.03 * Mn + 0.3 else (if (Mn < 6.0) -0.02 * Mn + 0.25 else 0.13))
                                          )
                                    )
                              )
                        )
                  )
            ),
         tAngPitch,
         tAngYaw,
         aAO,
         mAP,
         0.35,
         fY,
         f,
         limitsAccPitch,
         maxG,
         false,
         false,
         49152,
         null)
   }

   public override fun getLaunchingSound(): String {
      return "aegissystemmod:missilelaunch"
   }

   public constructor(world: World) : Intrinsics.checkParameterIsNotNull(world, "world") {
      super(world)
      this.flag_43 = true
      this.isLimitingAccPitch$delegate = LazyKt.lazy(
         {
            return Vec3D(
                        EntitySM2.this.getTermX(),
                        EntitySM2.this.getTermY(),
                        EntitySM2.this.getTermZ()
                     ).minus(KotlinUtil.getPos(EntitySM2.this)).getNormPow2()
               > 400000000
            } as Function0
      )
      this.func_70105_a(0.4F, 0.4F)
   }

   fun EntitySM2(
      tileSC: TileUYK43_CD,
      tileLauncher: TileVLS,
      Cell: Int,
      LI: MissileLaunchingItem,
      x: Double,
      y: Double,
      z: Double,
      termX: Double,
      termY: Double,
      termZ: Double,
      missileID: Int,
      TT: TargetType,
      missileType: LaunchableMissileType
   ) {
      super(tileSC, tileLauncher, Cell, LI, x, y, z, termX, termY, termZ, missileID, TT, missileType, null)
      this.func_70105_a(0.4F, 0.4F)
   }

   public companion object
}
