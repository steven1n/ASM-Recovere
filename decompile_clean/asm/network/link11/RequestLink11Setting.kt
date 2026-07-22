package com.gitlab.minecraft_defense_force.asm.network.link11

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.datalink.ILink11Member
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

public class RequestLink11Setting : TileEntityMessage {
   @JvmStatic
   public RequestLink11Setting.Companion Companion = RequestLink11Setting.Companion(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      super(tileCD)
   }

   public companion object : IMessageHandler<RequestLink11Setting, IMessage> {
      public open fun onMessage(message: RequestLink11Setting, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            var var10000: TileUYK43_CD = RequestLink11Setting.access$getTileEntity(message, ctx)
            if (var10000 !is TileUYK43_CD) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               val var8: SetLink11SettingMessage.Companion = SetLink11SettingMessage.Companion
               return SetLink11SettingMessage(
                  var10000 as ILink11Member,
                  var10000.getLink11mode(),
                  var10000.getLink11ChannelNum(),
                  1
               )
            } else {
               val `this_$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestLink11Setting.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestLink11Setting.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
               return null as IMessage
            }
         } else {
            return null
         }
      }
   }
}
