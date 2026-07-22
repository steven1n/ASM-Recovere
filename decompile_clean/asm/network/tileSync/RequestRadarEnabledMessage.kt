package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class RequestRadarEnabledMessage : TileEntityMessage {
   @JvmStatic
   public RequestRadarEnabledMessage.Companion Companion = RequestRadarEnabledMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      super(tileCD)
   }

   public companion object : IMessageHandler<RequestRadarEnabledMessage, IMessage> {
      public open fun onMessage(message: RequestRadarEnabledMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            val tileEntity: TileEntity = RequestRadarEnabledMessage.access$getTileEntity(message, ctx)
            if (tileEntity !is TileUYK43_CD) {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestRadarEnabledMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestRadarEnabledMessage.access$getPos$p(message)).append(" is not TileCD").toString()).toString())
               return null as IMessage
            } else {
               return RadarEnabledMessage(
                  tileEntity as TileUYK43_CD,
                  tileEntity as TileUYK43_CD.getRadarEnabled()
               )
            }
         } else {
            return null
         }
      }
   }
}
