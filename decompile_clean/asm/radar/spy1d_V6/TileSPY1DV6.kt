package com.gitlab.minecraft_defense_force.asm.radar.spy1d_V6

import com.gitlab.minecraft_defense_force.asm.cable.CableConnectableInfo
import com.gitlab.minecraft_defense_force.asm.radar.TileSPY1D
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil

public class TileSPY1DV6 : TileSPY1D {
   public open val info: CableConnectableInfo
      public open get() {
         return KotlinUtil.getInfo(BlockSPY1DV6.INSTANCE, this)
      }

}
