package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.roateModelBase.RotateModelTile2
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.world.World

public class AngPitchYawMessage : TileEntityMessage {
   private final var pitch: Double by Delegates.INSTANCE.notNull()
      private final get() {
         return this.pitch$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.doubleValue()
      }

      private final set(<set-?>) {
         this.pitch$delegate.setValue(this, $$delegatedProperties[0], Double.valueOf(var1))
      }


   private final var yaw: Double by Delegates.INSTANCE.notNull()
      private final get() {
         return this.yaw$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.doubleValue()
      }

      private final set(<set-?>) {
         this.yaw$delegate.setValue(this, $$delegatedProperties[1], Double.valueOf(var1))
      }


   protected override fun write(buf: ByteBuf) {
      buf.writeDouble(this.pitch)
      buf.writeDouble(this.yaw)
   }

   protected override fun read(buf: ByteBuf) {
      this.pitch = buf.readDouble()
      this.yaw = buf.readDouble()
   }

   public constructor(tileEntity: RotateModelTile2, pitch: Double, yaw: Double) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      super(tileEntity)
      this.pitch$delegate = Delegates.INSTANCE.notNull()
      this.yaw$delegate = Delegates.INSTANCE.notNull()
      this.pitch = pitch
      this.yaw = yaw
   }

   public companion object : IMessageHandler<AngPitchYawMessage, IMessage> {
      public open fun onMessage(message: AngPitchYawMessage, ctx: MessageContext): IMessage? {
         if (!ModAegisSystem.Companion.getProxy().getTheWorld().func_72938_d(AngPitchYawMessage.access$getPos$p(message)
                  .x, AngPitchYawMessage.access$getPos$p(message)
                  .z)
            .field_76636_d) {
            return null
         } else {
            var var10000: RotateModelTile2 = AngPitchYawMessage.access$getTileEntity(message, ctx)
            if (var10000 !is RotateModelTile2) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               var10000.setAngPitchYaw(AngPitchYawMessage.access$getPitch$p(message), AngPitchYawMessage.access$getYaw$p(message))
               return null
            } else {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AngPitchYawMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(AngPitchYawMessage.access$getPos$p(message)).append(" is not RotateModelTile2").toString()).toString())
               return null as IMessage
            }
         }
      }
   }
}
