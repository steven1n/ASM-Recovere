package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class ShowToastInternalError : IMessage {
   @JvmStatic
   public ShowToastInternalError.Companion Companion = ShowToastInternalError.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<ShowToastInternalError, IMessage> {
      public open fun onMessage(message: ShowToastInternalError, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastInternalError)
         return null
      }
   }
}
