package com.gitlab.minecraft_defense_force.asm.missile.item

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import kotlin.jvm.internal.Intrinsics
import net.minecraft.item.Item

public abstract class MissileItem : Item {
   public final val msType: MissileType
   @JvmStatic
   public MissileItem.Companion Companion = MissileItem.Companion(null);

   open fun MissileItem(msType: MissileType) {
      Intrinsics.checkParameterIsNotNull(msType, "msType")
      super()
      this.msType = msType
      this.func_77637_a(ModAegisSystem.Companion.ASMTabs)
      this.field_77777_bU = 1
   }

   public companion object {
      public fun getMSType(ms: Item?): MissileType? {
         return if (ms is MissileItem)
            ms as MissileItem.getMsType()
            else
            MissileType.NONE
         }
   }
}
