package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public class CTULShowMessage : IMessage {
   @JvmStatic
   public CTULShowMessage.Companion Companion = CTULShowMessage.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   public companion object : IMessageHandler<CTULShowMessage, IMessage> {
      public open fun onMessage(message: CTULShowMessage, ctx: MessageContext): IMessage? {
         val var10000: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val player: EntityPlayer = var10000
         var10000.func_145747_a(ChatComponentText("-----------------------") as IChatComponent)
         var10000.func_145747_a(ChatComponentText("## Cable Tick update List Cli ##") as IChatComponent)
         val var5: java.util.Iterator = TickEventManager.INSTANCE.getClientParts().getCableTickUpdateList().entrySet().iterator()

         while (var5.hasNext()) {
            val CUi: Entry = var5.next() as Entry
            if (CUi is TileEntity) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append(' ').append(CUi.getClass().getSimpleName()).append(" at ").append(KotlinUtil.getVec(CUi as TileEntity)).toString()
                  ) as IChatComponent)
            } else {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append(' ').append(CUi.getClass().getSimpleName()).append("(not TE)").toString()
                  ) as IChatComponent)
            }
         }

         player.func_145747_a(ChatComponentText(
               StringBuilder().append("  CTUL Cli   Size=").append(TickEventManager.INSTANCE.getClientParts().getCableTickUpdateListSize()).toString()
            ) as IChatComponent)
         return null
      }
   }
}
