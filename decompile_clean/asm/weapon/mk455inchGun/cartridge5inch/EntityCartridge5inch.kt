package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.cartridge5inch

import com.gitlab.minecraft_defense_force.asm.weapon.base.EntityWeaponBase
import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.monster.EntityEnderman
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.MathHelper
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.Vec3
import net.minecraft.world.World

public class EntityCartridge5inch : EntityWeaponBase {
   private final var age: Int
   private final var gf: Boolean

   fun func_70071_h_() {
      if (this.field_70127_C == 0.0F && this.field_70126_B == 0.0F) {
         val vecF: Float = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y)
         this.field_70177_z = (float)(
            Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / Math.PI
         )
         this.field_70126_B = this.field_70177_z
         this.field_70125_A = (float)(
            Math.atan2(this.field_70181_x, (double)vecF) * 180.0 / Math.PI
         )
         this.field_70127_C = this.field_70125_A
      }

      super.func_70071_h_()
      var var27: MovingObjectPosition = this.field_70170_p.func_72933_a(Vec3.func_72443_a(this.field_70165_t, this.field_70163_u, this.field_70161_v), Vec3.func_72443_a(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y))
      val var23: Vec3 = Vec3.func_72443_a(this.field_70165_t, this.field_70163_u, this.field_70161_v)
      val var26: Vec3 = if (var27 != null)
         Vec3.func_72443_a(var27.field_72307_f.field_72450_a, var27.field_72307_f.field_72448_b, var27.field_72307_f.field_72449_c)
         else
         Vec3.func_72443_a(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y)
         var var29: Entity = null as Entity
      val list: java.util.List = this.field_70170_p.func_72839_b(this, this.field_70121_D.func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72314_b(1.0, 1.0, 1.0))
      var var31: Double = 0.0
      val f1: Float = 0.0F
      var d1: Double = 0.0
      if (list == null) {
         throw TypeCastException("null cannot be cast to non-null type kotlin.collections.List<net.minecraft.entity.Entity>")
      } else {
         val x: java.util.Iterator = list.iterator()

         while (x.hasNext()) {
            val f2: Entity = x.next() as Entity
            if (f2.func_70067_L()) {
               val y: MovingObjectPosition = f2.field_70121_D.func_72314_b((double)0.2F, (double)0.2F, (double)0.2F).func_72327_a(var23, var26)
               if (y != null) {
                  d1 = var23.func_72438_d(y.field_72307_f)
                  if (d1 < var31 || var31 == 0.0) {
                     var29 = f2
                     var31 = d1
                  }
               }
            }
         }

         if (var29 != null) {
            var27 = MovingObjectPosition(var29)
         }

         if (var27 != null && var27.field_72308_g is EntityPlayer) {
            if (var27.field_72308_g == null) {
               throw TypeCastException("null cannot be cast to non-null type net.minecraft.entity.player.EntityPlayer")
            }

            if ((var27.field_72308_g as EntityPlayer).field_71075_bZ.field_75102_a) {
               var27 = null as MovingObjectPosition
            }
         }

         if (var27 != null) {
            if (var27.field_72308_g != null) {
               if (var27.field_72308_g !is EntityEnderman) {
                  this.func_70107_b(var27.field_72307_f.field_72450_a, var27.field_72307_f.field_72448_b, var27.field_72307_f.field_72449_c)
               }
            } else {
               var var39: Double = 0.0
               var var43: Double = 0.0
               var z: Double = 0.0
               if (var27.field_72310_e == 2 || var27.subHit == 3) {
                  this.field_70159_w *= -1.0
                  if (this.field_70159_w > 0) {
                     var39 = 0.07
                  } else if (this.field_70159_w < 0) {
                     var39 = -0.07
                  }
               }

               if (var27.field_72310_e == 0 || var27.subHit == 1) {
                  this.field_70181_x *= -1.0
                  if (this.field_70181_x > 0) {
                     var43 = 0.07
                  } else if (this.field_70181_x < 0) {
                     var43 = -0.07
                  }
               }

               if (var27.field_72310_e == 4 || var27.subHit == 5) {
                  this.field_70179_y *= -1.0
                  if (this.field_70179_y > 0) {
                     z = 0.07
                  } else if (this.field_70179_y < 0) {
                     z = -0.07
                  }
               }

               this.func_70107_b(var27.field_72307_f.field_72450_a + var39, var27.field_72307_f.field_72448_b + var43, var27.field_72307_f.field_72449_c + z)
               this.field_70122_E = this.field_70170_p.func_72976_f(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.field_70163_u))
                  >= this.field_70163_u
                  if (this.gf) {
                  if (rand.nextBoolean()) {
                     this.field_70170_p.func_72956_a(this, "aegissystemmod:oto_emission0", 4.0F, 1.0F)
                  } else {
                     this.field_70170_p.func_72956_a(this, "aegissystemmod:oto_emission1", 4.0F, 1.0F)
                  }

                  this.gf = false
               }

               this.field_70159_w *= 0.2
               this.field_70181_x *= 0.2
               this.field_70179_y *= 0.2
               this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y)
               this.field_70125_A = 0.0F
            }
         } else {
            this.func_70091_d(this.field_70159_w, this.field_70181_x, this.field_70179_y)
            val var37: Double = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y)
            this.field_70177_z = (float)(
               Math.atan2(this.field_70159_w, this.field_70179_y) * 180.0 / Math.PI
            )
            this.field_70125_A = (float)(
               Math.atan2(this.field_70181_x, var37) * 180.0 / Math.PI
            )

            while (this.field_70125_A - this.field_70127_C < -180.0F) {
               this.field_70127_C -= 360.0F
            }

            while (this.field_70125_A - this.field_70127_C >= 180.0F) {
               this.field_70127_C += 360.0F
            }

            while (this.field_70177_z - this.field_70126_B < -180.0F) {
               this.field_70126_B -= 360.0F
            }

            while (this.field_70177_z - this.field_70126_B >= 180.0F) {
               this.field_70126_B += 360.0F
            }

            this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2F
            this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2F
            if (this.func_70090_H()) {
               var var42: Int = 0

               // $VF: Unable to resugar Kotlin loop from Java for loop
               val var44: Byte = 3
               while (true) {
                  if (var42 <= var44) break
                  this.field_70170_p.func_72869_a("bubble", this.field_70165_t - this.field_70159_w * 0.25, this.field_70163_u - this.field_70181_x * 0.25, this.field_70161_v - this.field_70179_y * 0.25, this.field_70159_w, this.field_70181_x, this.field_70179_y)

                  var42++
               }
            }

            if (this.func_70026_G()) {
               this.func_70066_B()
            }
         }

         val var38: Int = this.age++
         if (this.age >= 100) {
            this.func_70106_y()
         }

         this.field_70181_x -= 0.0245
      }
   }

   fun func_70069_a(p_70069_1_: Float) {
      super.func_70069_a(p_70069_1_)
   }

   @SideOnly(Side.CLIENT)
   fun func_70053_R(): Float {
      0.0F
   }

   fun func_70075_an(): Boolean {
      false
   }


   public constructor(world: World?, tileMk45: TileMk455inchGunBase, yaw: Double, spd: Double) : Intrinsics.checkParameterIsNotNull(tileMk45, "tileMk45")
   public companion object {
      private const val limit: Int = 100
      private final val rand: Random
   }
}
