package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.acts.IGunNetwork
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import com.gitlab.minecraft_defense_force.asm.machineO.TileGunFCSBase
import kotlin.jvm.internal.Intrinsics

public class NormalGunNetwork(tileGun: TileNavalGun) : IGunNetwork {
   private final val tileGun: TileNavalGun

   public open val tileFCSBase: TileGunFCSBase?
      public open get() {
         val var10000: TileUYK44GunFCS = this.tileGun.getUykPort().getOtherPeer() as TileUYK44GunFCS
         var var6: TileGunFCSBase
         if (var10000 != null) {
            when (NormalGunNetwork$WhenMappings.$EnumSwitchMapping$0[this.tileGun.getFcsType().ordinal()]) {
               1 -> var6 = var10000.getFcsPort().getOtherPeer() as TileGunFCSBase
               2 -> var6 = var10000.getSpqPort().getOtherPeer() as TileGunFCSBase
               else -> throw NoWhenBranchMatchedException()
            }
         } else {
            var6 = null
         }

         return var6
      }


   init {
      Intrinsics.checkParameterIsNotNull(tileGun, "tileGun")
      super()
      this.tileGun = tileGun
   }
}
