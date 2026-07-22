package com.gitlab.minecraft_defense_force.asm

public object UnitUtil {
   @JvmStatic
   public UnitUtil INSTANCE = UnitUtil();

   public fun meterPerTick2Mach(h: Double, meterPerTick: Double): Double {
      return if (h < 11019)
         meterPerTick / Math.pow(291.0387 - 0.006565 * h, 0.5)
         else
         (
            if (h < 20063)
               0.06782167 * meterPerTick
               else
               (
                  if (h < 32162)
                     meterPerTick / Math.pow(218.4179 + 0.00101 * h, 0.5)
                     else
                     (
                        if (h < 47350)
                           meterPerTick / Math.pow(138.5964 + 0.0028 * h, 0.5)
                           else
                           (
                              if (h < 51412)
                                 0.06068315 * meterPerTick
                                 else
                                 (
                                    if (h < 71802)
                                       meterPerTick
                                          / Math.pow(414.6064 - 0.0028 * h, 0.5)
                                       else
                                       (
                                          if (h < 84852)
                                             meterPerTick
                                                / Math.pow(358.254 - 0.002 * h, 0.5)
                                             else
                                             0.0730105 * meterPerTick
                                       )
                                 )
                           )
                     )
               )
         )
      }
}
