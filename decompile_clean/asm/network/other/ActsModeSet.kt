package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.acts.ActsManager
import com.gitlab.minecraft_defense_force.asm.enums.ActsMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public class ActsModeSet : TileEntityMessage {
   private final lateinit var mode: ActsMode
   @JvmStatic
   public ActsModeSet.Companion Companion = ActsModeSet.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.mode.getMemberID())
   }

   protected override fun read(buf: ByteBuf) {
      this.mode = ActsMode.Companion.getModeFromID(buf.readInt())
   }

   public constructor(tileACTS: TileUYK43_ACTS, mode: ActsMode) : Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS") {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      super(tileACTS)
      this.mode = mode
   }

   public companion object : IMessageHandler<ActsModeSet, IMessage> {
      public open fun onMessage(message: ActsModeSet, ctx: MessageContext): IMessage? {
         val tile: TileEntity = ActsModeSet.access$getTileEntity(message, ctx)
         if (tile is TileUYK43_ACTS) {
            when (ActsModeSet$Companion$WhenMappings.$EnumSwitchMapping$0[ActsModeSet.access$getMode$p(message).ordinal()]) {
               1 -> ActsManager.INSTANCE.stopActs(tile as TileUYK43_ACTS)
               2 -> ActsManager.INSTANCE.startActs(tile as TileUYK43_ACTS)
               else -> {}
            }
         }

         if (ctx.side === Side.SERVER) {
            PacketHandlerASM.sendPacketAll(message)
         }

         return null
      }
   }
}
