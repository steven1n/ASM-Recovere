package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.util.Random

public class ASMRandom : Random {
   public fun getRandomDouble(max: Double, min: Double): Double {
      var index: Int = this.nextInt(256)
      if (index < 0) {
         index = -index
      }

      return if (max > min) RAMS[index] * (max - min) + min else RAMS[index] * (min - max) + max
   }

   public fun getRandomDouble(max: Double): Double {
      var index: Int = this.nextInt(256)
      if (index < 0) {
         index = -index
      }

      return RAMS[index] * max
   }

   @JvmStatic
   fun {
      val random: Random = Random()
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var2: Short = 255
      while (true) {
         if (i <= var2) break
         RAMS[i] = random.nextDouble()

         i++
      }
   }

   public companion object {
      private final val RAMS: DoubleArray
   }
}
