package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.block.hitBox.TileHitBox
import com.gitlab.minecraft_defense_force.asm.cable.ICableConnectableTile
import com.gitlab.minecraft_defense_force.asm.debug.ItemDebugConnections
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.lang.reflect.Field
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public class DebugShowConnectionsMessage : TileEntityMessage {
   @JvmStatic
   public DebugShowConnectionsMessage.Handler Handler = DebugShowConnectionsMessage.Handler(null);

   protected override fun write(buf: ByteBuf) {
   }

   protected override fun read(buf: ByteBuf) {
   }


   public constructor(tileEntity: TileEntity) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {
      super(tileEntity)
   }

   public companion object Handler : IMessageHandler {
      public open fun onMessage(message: DebugShowConnectionsMessage, ctx: MessageContext): Nothing? {
         var var10000: TileEntity = DebugShowConnectionsMessage.access$getTileEntity(message, ctx)
         if (var10000 != null) {
            var te: TileEntity = var10000
            val var8: EntityPlayerMP = ctx.getServerHandler()
               .field_147369_b
            if (var10000 is TileHitBox) {
               var8.func_145747_a(ChatComponentText(
                     StringBuilder().append(var10000 as TileHitBox.getClass().getSimpleName()).append(" so see core").toString()
                  ) as IChatComponent)
               var10000 = var10000 as TileHitBox.getCenterTile()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               te = var10000
            }

            if (te !is ICableConnectableTile) {
               val var9: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(DebugShowConnectionsMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(KotlinUtil.getVec(te)).append(" is not CableConnectableTile").toString()).toString())
               return null
            } else {
               var8.func_145747_a(ChatComponentText("§2=====server§2=======") as IChatComponent)
               val var12: ItemDebugConnections = ItemDebugConnections.INSTANCE
               var12.writeConnections(var8 as EntityPlayer, te)
               return null
            }
         } else {
            val player: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(DebugShowConnectionsMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(DebugShowConnectionsMessage.access$getPos$p(message)).append(" is not TileEntity").toString()).toString())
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
