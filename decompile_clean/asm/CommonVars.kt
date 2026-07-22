package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.UnicodeFontRenderer
import java.util.HashSet
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft

public object CommonVars {
   public const val NEAR_LENGTH: Int = 5

   public final var gunManualFirePermission: GunLIId?
      internal set

   public final val unicodeFontRenderer: UnicodeFontRenderer by LazyKt.lazy(
      {
         val var10002: Minecraft = Minecraft.func_71410_x()
         UnicodeFontRenderer(var10002)
      }
   )
      public final get() {
         return unicodeFontRenderer$delegate.getValue() as UnicodeFontRenderer
      }


   public final var trNoMax: Int = 1
      internal set

   @JvmStatic
   public CommonVars INSTANCE = CommonVars();

   public fun getTrackNo(entityName: String): Int {
      return if (!ModAegisSystem.Companion.getProxy().getNoneAssignEntityType().contains(entityName))
         trNoMax++
         else
         -1
      }
}
