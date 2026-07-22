package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.UYK43Type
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
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class UYKModeSetMessage : TileEntityMessage {
   private final var mode: UYK43Type by Delegates.INSTANCE.notNull()
      private final get() {
         return this.mode$delegate.getValue(this, $$delegatedProperties[0]) as UYK43Type
      }

      private final set(<set-?>) {
         this.mode$delegate.setValue(this, $$delegatedProperties[0], var1)
      }


   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.mode.ordinal())
   }

   protected override fun read(buf: ByteBuf) {
      this.mode = UYK43Type.values()[buf.readInt()]
   }

   public constructor(tileEntity: TileEntity, mode: UYK43Type) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      super(tileEntity)
      this.mode$delegate = Delegates.INSTANCE.notNull()
      this.mode = mode
   }

   public companion object : IMessageHandler<UYKModeSetMessage, IMessage> {
      public open fun onMessage(message: UYKModeSetMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43 = UYKModeSetMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            if (ctx.side === Side.SERVER) {
               KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, message, var10000)
            }

            var10000.setMode(UYKModeSetMessage.access$getMode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(UYKModeSetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(UYKModeSetMessage.access$getPos$p(message)).append(" is not uyk43").toString()).toString())
            return null as IMessage
         }
      }
   }
}
