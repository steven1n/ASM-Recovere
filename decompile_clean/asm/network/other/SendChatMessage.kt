package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import cpw.mods.fml.common.network.ByteBufUtils
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class SendChatMessage : IMessage {
   private final lateinit var st: String
   @JvmStatic
   public SendChatMessage.Companion Companion = SendChatMessage.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
      val var10000: java.lang.String = ByteBufUtils.readUTF8String(buf)
      this.st = var10000
   }

   public open fun toBytes(buf: ByteBuf) {
      ByteBufUtils.writeUTF8String(buf, this.st)
   }

   public constructor(st: String) : Intrinsics.checkParameterIsNotNull(st, "st") {
      super()
      this.st = st
   }

   public companion object : IMessageHandler<SendChatMessage, IMessage> {
      public open fun onMessage(message: SendChatMessage, ctx: MessageContext): IMessage? {
         Tool.INSTANCE.sendChatMessage(SendChatMessage.access$getSt$p(message))
         return null
      }
   }
}
