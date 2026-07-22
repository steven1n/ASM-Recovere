package com.gitlab.minecraft_defense_force.asm.radarEntity.server

public class SREDUpdateConfig(surveillanceMaxHeight: Boolean) {
   public final val surveillanceMaxHeight: Boolean
   @JvmStatic
   private SREDUpdateConfig default = SREDUpdateConfig(false);
   @JvmStatic
   public SREDUpdateConfig.Companion Companion = SREDUpdateConfig.Companion(null);

   init {
      this.surveillanceMaxHeight = surveillanceMaxHeight
   }

   public companion object {
      public final val default: SREDUpdateConfig
   }
}
