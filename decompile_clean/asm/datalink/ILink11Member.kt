package com.gitlab.minecraft_defense_force.asm.datalink

import com.gitlab.minecraft_defense_force.asm.toolStruct.Link11Mode
import net.minecraft.entity.player.EntityPlayerMP

public interface ILink11Member {
   public var isJoindChannel: Boolean
      internal final set

   public val thisRadarEnabled: Boolean

   public abstract fun getRadarSysteminfo(): RadarSystemInfo {
   }

   public abstract fun getLink11ChannelNum(): Int {
   }

   public abstract fun getLink11mode(): Link11Mode {
   }

   public abstract fun setLink11SettingWithChannelProcess(mode: Link11Mode, newNumber: Int, player: EntityPlayerMP? = ..., checkFree: Boolean = ...): Boolean {
   }

   public abstract fun setLink11SettingForcibly(mode: Link11Mode, newNumber: Int) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls
}
