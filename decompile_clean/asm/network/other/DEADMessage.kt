package com.gitlab.minecraft_defense_force.asm.network.other

import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class DEADMessage : IMessage {
   @JvmStatic
   public DEADMessage.Companion Companion = DEADMessage.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<DEADMessage, IMessage> {
      public open fun onMessage(message: DEADMessage, ctx: MessageContext): IMessage {
         throw IllegalStateException("Can't run on Single!") as java.lang.Throwable
      }
   }
}
