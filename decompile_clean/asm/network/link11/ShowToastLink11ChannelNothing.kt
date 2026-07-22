package com.gitlab.minecraft_defense_force.asm.network.link11

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class ShowToastLink11ChannelNothing : IMessage {
   @JvmStatic
   public ShowToastLink11ChannelNothing.Companion Companion = ShowToastLink11ChannelNothing.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<ShowToastLink11ChannelNothing, IMessage> {
      public open fun onMessage(message: ShowToastLink11ChannelNothing, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastLink11ChannelNothing)
         return null
      }
   }
}
