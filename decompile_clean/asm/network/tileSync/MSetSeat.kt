package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.ISeat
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
import net.minecraft.world.World

public class MSetSeat : TileEntityMessage {
   private final var seatId: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.seatId$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.seatId$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   private final var seatEntityID: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.seatEntityID$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.seatEntityID$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   @JvmStatic
   public MSetSeat.Companion Companion = MSetSeat.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.seatId)
      buf.writeInt(this.seatEntityID)
   }

   protected override fun read(buf: ByteBuf) {
      this.seatId = buf.readInt()
      this.seatEntityID = buf.readInt()
   }

   public constructor(tile: ISeat, seatEID: Int) : Intrinsics.checkParameterIsNotNull(tile, "tile") {
      super(tile.tileEntity)
      this.seatId$delegate = Delegates.INSTANCE.notNull()
      this.seatEntityID$delegate = Delegates.INSTANCE.notNull()
      this.seatId = -1
      this.seatEntityID = seatEID
   }

   public companion object : IMessageHandler<MSetSeat, IMessage> {
      public open fun onMessage(message: MSetSeat, ctx: MessageContext): IMessage? {
         val world: World = ModAegisSystem.Companion.getProxy().getTheWorld()
         val tileEntity: TileEntity = MSetSeat.access$getTileEntity(message, ctx)
         if (tileEntity !is ISeat) {
            val var9: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MSetSeat.class).getSimpleName()).append(": ").append(StringBuilder().append(MSetSeat.access$getPos$p(message)).append(" is not ISeat").toString()).toString())
            return null as IMessage
         } else {
            var var10000: EntitySeat = world.func_73045_a(MSetSeat.access$getSeatEntityID$p(message))
            if (var10000 !is EntitySeat) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               if (MSetSeat.access$getSeatId$p(message)
                  == -1) {
                  tileEntity as ISeat.setSeat(var10000)
               } else {
                  tileEntity as ISeat.setSeat(MSetSeat.access$getSeatId$p(message), var10000)
               }

               return null
            } else {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MSetSeat.class).getSimpleName()).append(": ").append(StringBuilder().append("entity#").append(MSetSeat.access$getSeatEntityID$p(message)).append(" is not EntitySeat").toString()).toString())
               return null as IMessage
            }
         }
      }
   }
}
