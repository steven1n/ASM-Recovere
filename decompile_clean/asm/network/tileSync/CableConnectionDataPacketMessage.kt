package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerClient
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty

public class CableConnectionDataPacketMessage : IMessage {
   public final lateinit var data: ByteArray
      internal set

   public final var packetId: Int by Delegates.INSTANCE.notNull()
      public final get() {
         return this.packetId$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      public final set(<set-?>) {
         this.packetId$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   @JvmStatic
   public CableConnectionDataPacketMessage.Handler Handler = CableConnectionDataPacketMessage.Handler(null);

   public open fun fromBytes(buf: ByteBuf) {
      this.setPacketId(buf.readInt())
      this.data = ByteArray(buf.readableBytes())
      buf.readBytes(this.data, 0, buf.readableBytes())
   }

   public open fun toBytes(buf: ByteBuf) {
      buf.writeInt(this.getPacketId())
      buf.writeBytes(this.data)
   }

   public constructor(packetId: Int, data: ByteArray) : Intrinsics.checkParameterIsNotNull(data, "data") {
      super()
      this.packetId$delegate = Delegates.INSTANCE.notNull()
      this.packetId = packetId
      this.data = data
   }

   public companion object Handler : IMessageHandler {
      public open fun onMessage(message: CableConnectionDataPacketMessage, ctx: MessageContext): Nothing? {
         ConnectionHandlerClient.INSTANCE.onReceive(message.getPacketId(), message.getData())
         return null
      }
   }
}
