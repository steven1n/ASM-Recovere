package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.IGun
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class GunMessage : TileEntityMessage {
   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(gun: IGun) : Intrinsics.checkParameterIsNotNull(gun, "gun") {
      super(gun as TileEntity)
   }

   public companion object : IMessageHandler<GunMessage, IMessage> {
      public open fun onMessage(message: GunMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = GunMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is IGun) {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(GunMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(GunMessage.access$getPos$p(message)).append(" is not IGun").toString()).toString())
            return null as IMessage
         } else {
            tileEntity as IGun.fire()
            return null
         }
      }
   }
}
