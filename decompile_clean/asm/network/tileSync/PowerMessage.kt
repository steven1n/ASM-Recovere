package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.exception.PowerCantChangeException
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.network.other.PowerCantChangeMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPower
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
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
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.tileentity.TileEntity

public class PowerMessage : TileEntityMessage {
   private final var power: Boolean by Delegates.INSTANCE.notNull()
      private final get() {
         return this.power$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Boolean.booleanValue()
      }

      private final set(<set-?>) {
         this.power$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(var1))
      }


   protected override fun write(buf: ByteBuf) {
      buf.writeBoolean(this.power)
   }

   protected override fun read(buf: ByteBuf) {
      this.power = buf.readBoolean()
   }

   public constructor(power: IPower, onOff: Boolean) : Intrinsics.checkParameterIsNotNull(power, "power") {
      super(power as TileEntity)
      this.power$delegate = Delegates.INSTANCE.notNull()
      this.power = onOff
   }

   public companion object : IMessageHandler<PowerMessage, IMessage> {
      public open fun onMessage(message: PowerMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = PowerMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is IPower) {
            val var8: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(PowerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(PowerMessage.access$getPos$p(message)).append(" is not IPower").toString()).toString())
            return null as IMessage
         } else {
            var power: Boolean = tileEntity as IPower.getPower()

            try {
               tileEntity as IPower.setPower(PowerMessage.access$getPower$p(message))
               if (tileEntity as IPower.getPower()
                  == PowerMessage.access$getPower$p(message)) {
                  tileEntity.func_70296_d()
                  power = tileEntity as IPower.getPower()
               } else if (tileEntity is IPowerControlledByUser) {
                  val var9: IMessage = PowerCantChangeMessage(
                     tileEntity as IPowerControlledByUser.getPowerName()
                  )
                  val var10: EntityPlayerMP = ctx.getServerHandler()
                     .field_147369_b
                  PacketHandlerASM.sendPacketEPM(var9, var10)
               }
            } catch (var7: PowerCantChangeException) {
               if (tileEntity is IPowerControlledByUser) {
                  val var10002: java.lang.String = tileEntity as IPowerControlledByUser.getPowerName()
                  val var10003: java.lang.String = var7.getLocalizedMessage()
                  val var10000: IMessage = PowerCantChangeMessage(var10002, var10003)
                  val var10001: EntityPlayerMP = ctx.getServerHandler()
                     .field_147369_b
                  PacketHandlerASM.sendPacketEPM(var10000, var10001)
               }
            }

            if (ctx.side === Side.SERVER) {
               PacketHandlerASM.sendPacketAll(PowerMessage(tileEntity as IPower, power))
            }

            return null
         }
      }
   }
}
