package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP

public class SwitchVLSPage : TileEntityMessage {
   private final var page: Int
   @JvmStatic
   public SwitchVLSPage.Companion Companion = SwitchVLSPage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.page)
   }

   protected override fun read(buf: ByteBuf) {
      this.page = buf.readInt()
   }


   public constructor(tileVLS: TileVLS, page: Int) : Intrinsics.checkParameterIsNotNull(tileVLS, "tileVLS") {
      super(tileVLS)
      this.page = page
   }

   public companion object : IMessageHandler<SwitchVLSPage, IMessage> {
      public open fun onMessage(message: SwitchVLSPage, ctx: MessageContext): IMessage? {
         val var10000: GuiId
         if (SwitchVLSPage.access$getPage$p(message)
            == 0) {
            var10000 = GuiId.VLSPage0
         } else {
            if (SwitchVLSPage.access$getPage$p(message)
               != 1) {
               return null
            }

            var10000 = GuiId.VLSPage1
         }

         ctx.getServerHandler()
               .field_147369_b.openGui(ModAegisSystem.Companion.getInstance(), var10000.getId(), ctx.getServerHandler()
               .field_147369_b
               .field_70170_p, SwitchVLSPage.access$getPos$p(message)
               .x, SwitchVLSPage.access$getPos$p(message)
               .y, SwitchVLSPage.access$getPos$p(message)
               .z)
         return null
      }
   }
}
