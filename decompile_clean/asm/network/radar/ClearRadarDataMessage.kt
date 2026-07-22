package com.gitlab.minecraft_defense_force.asm.network.radar

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.world.World

public class ClearRadarDataMessage : TileEntityMessage {
   @JvmStatic
   public ClearRadarDataMessage.Companion Companion = ClearRadarDataMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(tileUYK43Cd: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileUYK43Cd, "tileUYK43Cd") {
      super(tileUYK43Cd)
   }

   public companion object : IMessageHandler<ClearRadarDataMessage, IMessage> {
      public open fun onMessage(message: ClearRadarDataMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43_CD = ctx.getServerHandler()
               .field_147369_b
               .field_70170_p.func_147438_o(ClearRadarDataMessage.access$getPos$p(message)
               .x, ClearRadarDataMessage.access$getPos$p(message)
               .y, ClearRadarDataMessage.access$getPos$p(message)
               .z)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 == null) {
            val var8: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(ClearRadarDataMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(ClearRadarDataMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         } else {
            val era: ServerEntityRadarAccess = var10000.getErAccess()
            era.clearNowRadarData()
            val `$i$f$packetErrorLog`: java.util.Iterator = era.getShareRequestedEDP().iterator()

            while (`$i$f$packetErrorLog`.hasNext()) {
               era.sendRadarDataNewMessageTo(`$i$f$packetErrorLog`.next() as EntityPlayerMP)
            }

            return null
         }
      }
   }
}
