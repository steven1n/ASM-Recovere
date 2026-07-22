package com.gitlab.minecraft_defense_force.asm.network.gunLi

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class GunShowToastTargetCantHit : IMessage {
   @JvmStatic
   public GunShowToastTargetCantHit.Companion Companion = GunShowToastTargetCantHit.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<GunShowToastTargetCantHit, IMessage> {
      public open fun onMessage(message: GunShowToastTargetCantHit, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(TemplateToasts.ToastTargetCantHit)
         return null
      }
   }
}
