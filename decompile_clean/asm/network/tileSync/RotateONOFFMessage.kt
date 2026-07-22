package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTileBase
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

public class RotateONOFFMessage : TileEntityMessage {
   private final var onOff: Boolean by Delegates.INSTANCE.notNull()
      private final get() {
         return this.onOff$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Boolean.booleanValue()
      }

      private final set(<set-?>) {
         this.onOff$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(var1))
      }


   protected override fun write(buf: ByteBuf) {
      buf.writeBoolean(this.onOff)
   }

   protected override fun read(buf: ByteBuf) {
      this.onOff = buf.readBoolean()
   }

   public constructor(tileEntity: TileEntity, onOff: Boolean) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      super(tileEntity)
      this.onOff$delegate = Delegates.INSTANCE.notNull()
      this.onOff = onOff
   }

   public companion object : IMessageHandler<RotateONOFFMessage, IMessage> {
      public open fun onMessage(message: RotateONOFFMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            PacketHandlerASM.sendPacketAll(message)
         }

         var var10000: RotateModelTileBase = RotateONOFFMessage.access$getTileEntity(message, ctx)
         if (var10000 !is RotateModelTileBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setRotateONOFF(RotateONOFFMessage.access$getOnOff$p(message))
            var10000.func_145844_m()
            var10000.func_70296_d()
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RotateONOFFMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RotateONOFFMessage.access$getPos$p(message)).append(" is not RotateModelTileBase").toString()).toString())
            return null as IMessage
         }
      }
   }
}
