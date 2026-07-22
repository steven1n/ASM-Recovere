package com.gitlab.minecraft_defense_force.asm.weapon.base

import com.gitlab.minecraft_defense_force.asm.Logger
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.DataWatcher
import net.minecraft.entity.Entity
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.util.DamageSource
import net.minecraft.util.MathHelper
import net.minecraft.world.World

public abstract class EntityWeaponBase : Entity {
   open fun func_70088_a() {
      this.field_70180_af.func_75682_a(6, Float.valueOf(this.getMaxHealth()))
   }

   @SideOnly(Side.CLIENT)
   open fun func_70112_a(p_70112_1_: Double): Boolean {
      p_70112_1_ < 10000.0
   }

   @SideOnly(Side.CLIENT)
   open fun func_70056_a(p_70056_1_: Double, p_70056_3_: Double, p_70056_5_: Double, p_70056_7_: Float, p_70056_8_: Float, p_70056_9_: Int) {
      this.func_70107_b(p_70056_1_, p_70056_3_, p_70056_5_)
      this.func_70101_b(p_70056_7_, p_70056_8_)
   }

   @SideOnly(Side.CLIENT)
   open fun func_70016_h(p_70016_1_: Double, p_70016_3_: Double, p_70016_5_: Double) {
      this.field_70159_w = p_70016_1_
      this.field_70181_x = p_70016_3_
      this.field_70179_y = p_70016_5_
      if (this.field_70127_C == 0.0F && this.field_70126_B == 0.0F) {
         val f: Float = MathHelper.func_76133_a(p_70016_1_ * p_70016_1_ + p_70016_5_ * p_70016_5_)
         this.field_70177_z = (float)(
            Math.atan2(p_70016_5_, p_70016_1_) * 180.0 / Math.PI
         )
         this.field_70126_B = this.field_70177_z
         this.field_70125_A = (float)(
            Math.atan2(p_70016_3_, (double)f) * 180.0 / Math.PI
         )
         this.field_70127_C = this.field_70125_A
         this.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70177_z, this.field_70125_A)
      }
   }

   public fun firstUpdate(num: Int) {
      val x: Double = this.field_70159_w
      val y: Double = this.field_70181_x
      val z: Double = this.field_70179_y
      val k: Double = 0.3333333333333333 * num
      this.field_70159_w *= 0.3333333333333333 * num
      this.field_70181_x *= 0.3333333333333333 * num
      this.field_70179_y *= k
      this.func_70071_h_()
      this.field_70159_w = x
      this.field_70181_x = y
      this.field_70179_y = z
   }

   open fun func_70097_a(source: DamageSource?, damage: Float): Boolean {
      Logger.info(StringBuilder().append("EntityWeapon had Damage:").append(String.valueOf(damage)).append(" Total:").append(String.valueOf(damage)).toString())
      val health: Float = this.getHealth() - damage
      if (health <= 0) {
         this.func_70106_y()
         this.setHealth(0.0F)
      } else {
         this.setHealth(health)
      }

      true
   }

   public final var health: Float
      public final get() {
         return this.field_70180_af.func_111145_d(6)
      }

      public final set(health) {
         this.field_70180_af.func_75692_b(6, Float.valueOf(MathHelper.func_76131_a(health, 0.0F, this.getMaxHealth())))
      }


   public open fun getMaxHealth(): Float {
      return 10.0F
   }

   open fun func_70037_a(p_70037_1_: NBTTagCompound) {
      this.setHealth(p_70037_1_.func_74760_g("health"))
   }

   open fun func_70014_b(p_70014_1_: NBTTagCompound) {
      p_70014_1_.func_74776_a("health", this.getHealth())
   }

   open fun EntityWeaponBase(p_i1582_1_: World) {
      Intrinsics.checkParameterIsNotNull(p_i1582_1_, "p_i1582_1_")
      super(p_i1582_1_)
   }
}
