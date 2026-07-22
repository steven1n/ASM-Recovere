package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class RadarEnabledMessage : TileEntityMessage {
   private final var radarEnabled: Boolean by Delegates.INSTANCE.notNull()
      private final get() {
         return this.radarEnabled$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Boolean.booleanValue()
      }

      private final set(<set-?>) {
         this.radarEnabled$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(var1))
      }


   @JvmStatic
   public RadarEnabledMessage.Companion Companion = RadarEnabledMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeBoolean(this.radarEnabled)
   }

   protected override fun read(buf: ByteBuf) {
      this.radarEnabled = buf.readBoolean()
   }

   public constructor(tileCD: TileUYK43_CD, radarEnabled: Boolean) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      super(tileCD)
      this.radarEnabled$delegate = Delegates.INSTANCE.notNull()
      this.radarEnabled = radarEnabled
   }

   public companion object : IMessageHandler<RadarEnabledMessage, IMessage> {
      public open fun onMessage(message: RadarEnabledMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = RadarEnabledMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is TileUYK43_CD) {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RadarEnabledMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RadarEnabledMessage.access$getPos$p(message)).append(" is not TileCD").toString()).toString())
            return null as IMessage
         } else {
            tileEntity as TileUYK43_CD.set_radarEnabledCli(RadarEnabledMessage.access$getRadarEnabled$p(message))
            tileEntity as TileUYK43_CD.setUpdateLI(true)
            tileEntity.func_70296_d()
            return null
         }
      }
   }
}
