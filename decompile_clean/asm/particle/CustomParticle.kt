package com.gitlab.minecraft_defense_force.asm.particle

import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.particle.EffectRenderer
import net.minecraft.client.particle.EntityFX
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.client.settings.GameSettings
import net.minecraft.crash.CrashReport
import net.minecraft.crash.CrashReportCategory
import net.minecraft.entity.EntityLivingBase
import net.minecraft.util.ReportedException
import net.minecraft.world.World

public object CustomParticle {
   private final var effectRenderer: EffectRenderer
   private final var renderViewEntity: EntityLivingBase
   private final var renderEngine: TextureManager
   private final var gameSettings: GameSettings
   @JvmStatic
   public CustomParticle INSTANCE = CustomParticle();

   public fun spawnParticle(world: World, type: ParticleType?, x: Double, y: Double, z: Double, vx: Double, vy: Double, vz: Double, PY: Double) {

      try {
         if (world !is ActsWorld) {
            var throwable: Int = gameSettings.field_74362_aa
            if (gameSettings.field_74362_aa == 1
               && world.field_73012_v.nextInt(3) == 0) {
               throwable = 2
            }

            val var10000: EntityLivingBase = Minecraft.func_71410_x()
               .field_71451_h
            renderViewEntity = var10000
            if ((renderViewEntity.field_70165_t - x) * (renderViewEntity.field_70165_t - x)
                     + (renderViewEntity.field_70163_u - y) * (renderViewEntity.field_70163_u - y)
                     + (renderViewEntity.field_70161_v - z) * (renderViewEntity.field_70161_v - z)
                  <= 150.0 * 150.0
               && throwable <= 1
               && type != null) {
               when (CustomParticle$WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                  1 -> effectRenderer.func_78873_a(CustomParticleFire(renderEngine, world, x, y, z, vx, vy, vz, PY))
                  2 -> effectRenderer.func_78873_a(CustomParticleFlueGas(renderEngine, world, x, y, z, vx, vy, vz, PY))
                  3 -> effectRenderer.func_78873_a(CustomParticleMissileFire(renderEngine, world, x, y, z, vx, vy, vz, PY))
                  4 -> effectRenderer.func_78873_a(CustomParticleSmoke(renderEngine, world, x, y, z, vx, vy, vz, PY))
                  5 -> effectRenderer.func_78873_a(CustomParticleSplashWater(world, x, y, z, vx, vy, vz) as EntityFX)
                  6 -> effectRenderer.func_78873_a(CustomParticleWhiteExplode(world, x, y, z, vx, vy, vz, PY, false) as EntityFX)
                  7 -> effectRenderer.func_78873_a(CustomParticleWhiteExplode(world, x, y, z, vx, vy, vz, PY, true) as EntityFX)
                  8 -> effectRenderer.func_78873_a(CustomParticleDarkSmoke(renderEngine, world, x, y, z, vx, vy, vz, PY))
                  9 -> effectRenderer.func_78873_a(CustomEntityAuraFX(world, x, y, z, vx, vy, vz) as EntityFX)
                  else -> {}
               }
            }
         }
      } catch (var26: java.lang.Throwable) {
         val crashReport: CrashReport = CrashReport.func_85055_a(var26, "Exception while adding particle")
         val crashReportCategory: CrashReportCategory = crashReport.func_85058_a("Particle being added")
         crashReportCategory.func_71507_a("Name", type)
         crashReportCategory.func_71500_a("Position", {
               return CrashReportCategory.func_85074_a(x, y, z)
            })
         throw ReportedException(crashReport) as java.lang.Throwable
      }
   }

   @JvmStatic
   fun {
      val mc: Minecraft = Minecraft.func_71410_x()
      val var10000: EffectRenderer = mc.field_71452_i
      Intrinsics.checkExpressionValueIsNotNull(mc.field_71452_i, "mc.effectRenderer")
      effectRenderer = var10000
      val var2: EntityLivingBase = mc.field_71451_h
      Intrinsics.checkExpressionValueIsNotNull(mc.field_71451_h, "mc.renderViewEntity")
      renderViewEntity = var2
      val var3: TextureManager = mc.field_71446_o
      Intrinsics.checkExpressionValueIsNotNull(mc.field_71446_o, "mc.renderEngine")
      renderEngine = var3
      val var4: GameSettings = mc.field_71474_y
      Intrinsics.checkExpressionValueIsNotNull(mc.field_71474_y, "mc.gameSettings")
      gameSettings = var4
   }
}
