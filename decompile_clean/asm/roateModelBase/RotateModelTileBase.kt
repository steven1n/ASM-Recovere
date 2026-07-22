package com.gitlab.minecraft_defense_force.asm.roateModelBase

import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RotateONOFFMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.CustomTileEntity

public open class RotateModelTileBase : CustomTileEntity {
   public final var angleSPD: Float = 9.0F
      internal set

   public final var rotateONOFF: Boolean = true
      internal set

   public fun setRotateONOFFCli(onOff: Boolean) {
      if (this.rotateONOFF != onOff) {
         this.rotateONOFF = onOff
         PacketHandlerASM.sendPacketServer(RotateONOFFMessage(this, this.rotateONOFF))
      }
   }

   public fun setRotateONOFFSer(onOff: Boolean) {
      if (this.rotateONOFF != onOff) {
         this.rotateONOFF = onOff
         this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, RotateONOFFMessage(this, this.rotateONOFF))
      }
   }
}
