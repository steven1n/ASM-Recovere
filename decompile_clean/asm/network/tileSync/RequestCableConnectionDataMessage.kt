package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerServer
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP

public class RequestCableConnectionDataMessage : IMessage {
   @JvmStatic
   public RequestCableConnectionDataMessage.Handler Handler = RequestCableConnectionDataMessage.Handler(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }


   public companion object Handler : IMessageHandler {
      public open fun onMessage(message: RequestCableConnectionDataMessage, ctx: MessageContext): Nothing? {
         val var10000: ConnectionHandlerServer = ConnectionHandlerServer.INSTANCE
         val var10001: EntityPlayerMP = ctx.getServerHandler()
            .field_147369_b
         var10000.requestCableConnectionData(var10001)
         return null
      }
   }
}
