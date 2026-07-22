package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.UYK44Type
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass

public class UYK44ModeSetMessage : TileEntityMessage {
   private final lateinit var newmode: UYK44Type

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.newmode.ordinal())
   }

   protected override fun read(buf: ByteBuf) {
      this.newmode = UYK44Type.values()[buf.readInt()]
   }

   public constructor(tileUYK44: TileUYK44, newmode: UYK44Type) : Intrinsics.checkParameterIsNotNull(tileUYK44, "tileUYK44") {
      Intrinsics.checkParameterIsNotNull(newmode, "newmode")
      super(tileUYK44)
      this.newmode = newmode
   }

   public companion object : IMessageHandler<UYK44ModeSetMessage, IMessage> {
      public open fun onMessage(message: UYK44ModeSetMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK44 = UYK44ModeSetMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK44) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            if (ctx.side === Side.SERVER) {
               KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, message, var10000)
            }

            var10000.setMode(UYK44ModeSetMessage.access$getNewmode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(UYK44ModeSetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(UYK44ModeSetMessage.access$getPos$p(message)).append(" is not uyk44").toString()).toString())
            return null as IMessage
         }
      }
   }
}
