package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.TickEventManager
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class CableUpdateMessage : IMessage {
   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<CableUpdateMessage, IMessage> {
      public open fun onMessage(message: CableUpdateMessage, ctx: MessageContext): IMessage? {
         TickEventManager.INSTANCE.setUpdate()
         return null
      }
   }
}
