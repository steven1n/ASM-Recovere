package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public class OperatingModeMessage : TileEntityMessage {
   public final var operatingMode: OperatingMode = OperatingMode.Manual
      internal set

   @JvmStatic
   public OperatingModeMessage.Companion Companion = OperatingModeMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.operatingMode.getMemberID())
   }

   protected override fun read(buf: ByteBuf) {
      this.operatingMode = OperatingMode.Companion.getOperatingModeFromInt(buf.readInt())
   }

   public constructor(tileCD: TileUYK43_CD, operatingMode: OperatingMode) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {
      Intrinsics.checkParameterIsNotNull(operatingMode, "operatingMode")
      super(tileCD)
      this.operatingMode = OperatingMode.Manual
      this.operatingMode = operatingMode
   }

   public companion object : IMessageHandler<OperatingModeMessage, IMessage> {
      public open fun onMessage(message: OperatingModeMessage, ctx: MessageContext): IMessage? {
         var var10000: TileEntity = OperatingModeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         val tileCD: TileUYK43_CD = var10000 as TileUYK43_CD
         if (var10000 as TileUYK43_CD != null) {
            tileCD.setOperatingMode(message.getOperatingMode())
         }

         if (tileCD != null) {
            tileCD.setUpdateLI(true)
         }

         val var4: Side = ctx.side
         if (var4.isServer()) {
            PacketHandlerASM.sendPacketAll(message)
         }

         return null
      }
   }
}
