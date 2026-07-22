package com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.bullet5inch

import com.gitlab.minecraft_defense_force.asm.weapon.mk455inchGun.TileMk455inchGunBase
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.util.ChatComponentTranslation
import net.minecraft.util.EntityDamageSource
import net.minecraft.util.IChatComponent

public class Bullet5inchDamageSource(bullet: EntityBullet5inch, indirect5inch: TileMk455inchGunBase?) : EntityDamageSource {
   private final val indirect5inch: TileMk455inchGunBase?

   fun func_76364_f(): Entity {
      val var10000: Entity = this.field_76386_o
      var10000
   }

   fun func_76346_g(): Entity {
      val var10000: Entity = this.field_76386_o
      var10000
   }

   public open fun func_151519_b(p_151519_1_: EntityLivingBase): IChatComponent {
      var var10000: IChatComponent
      run label16@{
         if (this.indirect5inch != null) {
            var10000 = this.indirect5inch.getSenderName()
            if (var10000 != null) {
               return@label16
            }
         }

         var10000 = this.field_76386_o.func_145748_c_()
      }

      return ChatComponentTranslation(
         StringBuilder().append("death.attack.").append(this.field_76373_n).toString(),
         arrayOf(
            p_151519_1_.func_145748_c_(),
            var10000
         )
      ) as IChatComponent
   }

   init {
      Intrinsics.checkParameterIsNotNull(bullet, "bullet")
      super("bullet5inch", bullet)
      this.indirect5inch = indirect5inch
      this.func_94540_d()
   }
}
