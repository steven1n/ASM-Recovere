package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.UYQ21Mode
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass

public class RequestUYQ21ModeChangeMessage : TileEntityMessage {
   private final lateinit var mode: UYQ21Mode
   @JvmStatic
   public RequestUYQ21ModeChangeMessage.Companion Companion = RequestUYQ21ModeChangeMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeByte(this.mode.getId())
   }

   protected override fun read(buf: ByteBuf) {
      val var10001: UYQ21Mode = UYQ21Mode.Companion.fromId(buf.readByte())
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      this.mode = var10001
   }

   public constructor(tileEntity: TileUYQ21, mode: UYQ21Mode) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      super(tileEntity)
      this.mode = mode
   }

   public companion object : IMessageHandler<RequestUYQ21ModeChangeMessage, IMessage> {
      public open fun onMessage(message: RequestUYQ21ModeChangeMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYQ21 = RequestUYQ21ModeChangeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYQ21) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setMode(RequestUYQ21ModeChangeMessage.access$getMode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestUYQ21ModeChangeMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestUYQ21ModeChangeMessage.access$getPos$p(message)).append(" is not UYQ21").toString()).toString())
            return null as IMessage
         }
      }
   }
}
