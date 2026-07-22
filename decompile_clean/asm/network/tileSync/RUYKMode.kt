package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class RUYKMode : TileEntityMessage {
   @JvmStatic
   public RUYKMode.Companion Companion = RUYKMode.Companion(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }

   public constructor(tileUYK43: TileUYK43) : Intrinsics.checkParameterIsNotNull(tileUYK43, "tileUYK43") {
      super(tileUYK43)
   }

   public constructor(tileUYK44: TileUYK44) : Intrinsics.checkParameterIsNotNull(tileUYK44, "tileUYK44") {
      super(tileUYK44)
   }

   public companion object : IMessageHandler<RUYKMode, IMessage> {
      public open fun onMessage(message: RUYKMode, ctx: MessageContext): IMessage? {
         val tileUYK: TileEntity = RUYKMode.access$getTileEntity(message, ctx)
         val var10000: IMessage
         if (tileUYK is TileUYK43) {
            var10000 = UYKModeSetMessage(
               tileUYK,
               tileUYK as TileUYK43.getMode()
            )
         } else if (tileUYK is TileUYK44) {
            var10000 = UYK44ModeSetMessage(
               tileUYK as TileUYK44,
               tileUYK as TileUYK44.getMode()
            )
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RUYKMode.class).getSimpleName()).append(": ").append(StringBuilder().append(RUYKMode.access$getPos$p(message)).append(" is not TileUYK43 or TileUYK44").toString()).toString())
            var10000 = null as IMessage
         }

         return var10000
      }
   }
}
