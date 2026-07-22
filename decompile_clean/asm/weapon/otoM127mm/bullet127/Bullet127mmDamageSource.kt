package com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127

import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.TileOtoM127mm
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.util.ChatComponentTranslation
import net.minecraft.util.EntityDamageSource
import net.minecraft.util.IChatComponent

public class Bullet127mmDamageSource(bullet: EntityBullet127mm, indirect127: TileOtoM127mm?) : EntityDamageSource {
   private final val indirect127: TileOtoM127mm?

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
         if (this.indirect127 != null) {
            var10000 = this.indirect127.getSenderName()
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
      super("bullet127mm", bullet)
      this.indirect127 = indirect127
      this.func_94540_d()
   }
}
