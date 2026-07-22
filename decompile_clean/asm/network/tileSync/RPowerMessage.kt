package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class RPowerMessage : TileEntityMessage {
   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(power: IPower) : Intrinsics.checkParameterIsNotNull(power, "power") {
      super(power as TileEntity)
   }

   public companion object : IMessageHandler<RPowerMessage, IMessage> {
      public open fun onMessage(message: RPowerMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            val tileEntity: TileEntity = RPowerMessage.access$getTileEntity(message, ctx)
            if (tileEntity !is IPower) {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RPowerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RPowerMessage.access$getPos$p(message)).append(" is not IPower").toString()).toString())
               return null as IMessage
            } else {
               return PowerMessage(
                  tileEntity as IPower, tileEntity as IPower.getPower()
               )
            }
         } else {
            return null
         }
      }
   }
}
