package com.gitlab.minecraft_defense_force.asm.acts

import com.gitlab.minecraft_defense_force.asm.machineO.TileGunFCSBase

public class ActsGunNetwork(_tileFCSBase: TileGunFCSBase?) : IGunNetwork {
   private final val _tileFCSBase: TileGunFCSBase?

   public open val tileFCSBase: TileGunFCSBase?
      public open get() {
         return this._tileFCSBase
      }


   init {
      this._tileFCSBase = _tileFCSBase
   }
}
