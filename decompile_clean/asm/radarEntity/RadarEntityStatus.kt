package com.gitlab.minecraft_defense_force.asm.radarEntity

public enum class RadarEntityStatus(id: Int, isVisibleFromRadar: Boolean) {
   Found,
   NotFound,
   Lost;

   public final val id: Int
   public final val isVisibleFromRadar: Boolean
   @JvmStatic
   public RadarEntityStatus.Companion Companion = RadarEntityStatus.Companion(null);

   init {
      this.id = id
      this.isVisibleFromRadar = isVisibleFromRadar
   }

   public companion object {
      public fun getRadarEntityStatusFromInt(id: Int): RadarEntityStatus {
         var var10000: RadarEntityStatus
         when (id) {
            0 -> var10000 = RadarEntityStatus.Found
            1 -> var10000 = RadarEntityStatus.NotFound
            2 -> var10000 = RadarEntityStatus.Lost
            else -> throw IllegalArgumentException("RadarEntityStatus getType Argument is Illegal") as java.lang.Throwable
         }

         return var10000
      }
   }
}
