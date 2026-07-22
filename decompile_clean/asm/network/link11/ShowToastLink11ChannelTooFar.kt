package com.gitlab.minecraft_defense_force.asm.network.link11

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class ShowToastLink11ChannelTooFar : IMessage {
   @JvmStatic
   public ShowToastLink11ChannelTooFar.Companion Companion = ShowToastLink11ChannelTooFar.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<ShowToastLink11ChannelTooFar, IMessage> {
      public open fun onMessage(message: ShowToastLink11ChannelTooFar, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastLink11ChannelTooFar)
         return null
      }
   }
}
