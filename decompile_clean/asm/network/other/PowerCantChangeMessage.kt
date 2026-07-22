package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastPowerCantChange
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class PowerCantChangeMessage : IMessage {
   private final lateinit var powername: String
   private final lateinit var reason: String
   @JvmStatic
   public PowerCantChangeMessage.Companion Companion = PowerCantChangeMessage.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
      var var10001: ByteArray = buf.readBytes(buf.readInt()).array()
      this.powername = java.lang.String(var10001, Charsets.UTF_8)
      var10001 = buf.readBytes(buf.readInt()).array()
      this.reason = java.lang.String(var10001, Charsets.UTF_8)
   }

   public open fun toBytes(buf: ByteBuf) {
      if (this.powername == null) {
         throw TypeCastException("null cannot be cast to non-null type java.lang.String")
      } else {
         var var10000: ByteArray = this.powername.getBytes(Charsets.UTF_8)
         buf.writeInt(var10000.length)
         buf.writeBytes(var10000)
         if (this.reason == null) {
            throw TypeCastException("null cannot be cast to non-null type java.lang.String")
         } else {
            var10000 = this.reason.getBytes(Charsets.UTF_8)
            buf.writeInt(var10000.length)
            buf.writeBytes(var10000)
         }
      }
   }

   public constructor(powername: String) : Intrinsics.checkParameterIsNotNull(powername, "powername") {
      super()
      this.powername = powername
      this.reason = ""
   }

   public constructor(powername: String, reason: String) : Intrinsics.checkParameterIsNotNull(powername, "powername") {
      Intrinsics.checkParameterIsNotNull(reason, "reason")
      super()
      this.powername = powername
      this.reason = reason
   }

   public companion object : IMessageHandler<PowerCantChangeMessage, IMessage> {
      public open fun onMessage(message: PowerCantChangeMessage, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(ToastPowerCantChange(
               PowerCantChangeMessage.access$getPowername$p(message),
               PowerCantChangeMessage.access$getReason$p(message)
            ))
         return null
      }
   }
}
