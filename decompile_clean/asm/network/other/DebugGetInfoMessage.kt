package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.debug.ItemDebugGetInfo
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.lang.reflect.Field
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public class DebugGetInfoMessage : TileEntityMessage {
   @JvmStatic
   public DebugGetInfoMessage.Handler Handler = DebugGetInfoMessage.Handler(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }


   public constructor(tileEntity: TileEntity) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      super(tileEntity)
   }

   public companion object Handler : IMessageHandler {
      public open fun onMessage(message: DebugGetInfoMessage, ctx: MessageContext): Nothing? {
         val var10000: TileEntity = DebugGetInfoMessage.access$getTileEntity(message, ctx)
         if (var10000 != null) {
            val player: EntityPlayerMP = ctx.getServerHandler()
               .field_147369_b
            player.func_145747_a(ChatComponentText("§2=====server§2=======") as IChatComponent)
            val var5: ItemDebugGetInfo = ItemDebugGetInfo.INSTANCE
            var5.printInfo(player as EntityPlayer, var10000)
            return null
         } else {
            return null
         }
      }

      private final val allDeclaredFields: Sequence<Field>
         private final get() {
            return SequencesKt.sequence({
                  return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
               } as Function2)
         }

   }
}
