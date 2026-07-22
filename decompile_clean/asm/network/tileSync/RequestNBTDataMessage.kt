package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity

public class RequestNBTDataMessage : TileEntityMessage {
   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(tile: TileEntity) : Intrinsics.checkParameterIsNotNull(tile, "tile") {
      super(tile)
   }

   public companion object : IMessageHandler<RequestNBTDataMessage, IMessage> {
      public open fun onMessage(message: RequestNBTDataMessage, ctx: MessageContext): IMessage? {
         val var10000: TileEntity = RequestNBTDataMessage.access$getTileEntity(message, ctx)
         if (var10000 != null) {
            val var7: NBTTagCompound = NBTTagCompound()
            var10000.func_145841_b(var7)
            return NBTDataMessage(var10000, var7)
         } else {
            val nbtTag: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestNBTDataMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestNBTDataMessage.access$getPos$p(message)).append(" is not TileEntity").toString()).toString())
            return null as IMessage
         }
      }
   }
}
