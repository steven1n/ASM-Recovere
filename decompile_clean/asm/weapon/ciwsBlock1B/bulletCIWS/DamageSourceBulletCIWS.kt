package com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS

import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.TileCIWSBlock1B
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityLivingBase
import net.minecraft.util.ChatComponentTranslation
import net.minecraft.util.EntityDamageSource
import net.minecraft.util.IChatComponent

public class DamageSourceBulletCIWS(bullet: EntityBulletCIWS, indirectCIWS: TileCIWSBlock1B?) : EntityDamageSource {
   private final val indirectCIWS: TileCIWSBlock1B?

   fun func_76364_f(): Entity {
      val var10000: Entity = this.field_76386_o
      var10000
   }

   fun func_76346_g(): Entity {
      val var10000: Entity = this.field_76386_o
      var10000
   }

   public open fun func_151519_b(p_151519_1_: EntityLivingBase): IChatComponent {
      return ChatComponentTranslation(
         StringBuilder().append("death.attack.").append(this.field_76373_n).toString(),
         arrayOf(
            p_151519_1_.func_145748_c_(),
            if (this.indirectCIWS == null)
               this.field_76386_o.func_145748_c_()
               else
               TileCIWSBlock1B.Companion.getSenderName()
         )
      ) as IChatComponent
   }

   init {
      Intrinsics.checkParameterIsNotNull(bullet, "bullet")
      super("bulletCIWS", bullet)
      this.indirectCIWS = indirectCIWS
      this.func_94540_d()
   }
}
