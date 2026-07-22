package com.gitlab.minecraft_defense_force.asm.network.li

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class ShowToastLIFireResult(toast: TemplateToasts) : IMessage {
   public final val toast: TemplateToasts

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   init {
      Intrinsics.checkParameterIsNotNull(toast, "toast")
      super()
      this.toast = toast
   }

   public companion object : IMessageHandler<ShowToastLIFireResult, IMessage> {
      public open fun onMessage(message: ShowToastLIFireResult, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(message.getToast())
         return null
      }
   }
}
