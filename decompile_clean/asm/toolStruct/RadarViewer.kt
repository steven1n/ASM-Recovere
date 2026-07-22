package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.vector.Vec2D

public interface RadarViewer : IEntityRadarAccess {
   public var viewRadarScale: Int
      internal final set

   public open val viewCenterX: Double
      public open get() {
      }


   public open val viewCenterZ: Double
      public open get() {
      }


   public var viewCenter: Vec2D
      internal final set

   public val radarEnabled: Boolean

   public val tileCD: TileUYK43_CD?

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getViewCenterX(`$this`: RadarViewer): Double {
         `$this`.getViewCenter()
            .x
      }

      @JvmStatic
      fun getViewCenterZ(`$this`: RadarViewer): Double {
         `$this`.getViewCenter()
            .y
      }
   }
}
