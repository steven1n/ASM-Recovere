package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.ASMConfigCore
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public abstract class CustomTileEntity : TileEntity {
   protected final var isInited: Boolean
      private set

   fun func_145829_t() {
      super.func_145829_t()
   }

   public open fun initEntity() {
   }

   public fun tryInitEntity() {
      if (!this.isInited) {
         this.initEntity()
         this.isInited = true
      }
   }

   open fun func_145845_h() {
      this.tryInitEntity()
   }

   public fun PacketHandlerASM.sendToLoadingPlayers(message: IMessage) {
      KotlinUtilKt.sendPacketPlayersLoadingTheBlock(`$this$sendToLoadingPlayers`, message, this)
   }

   @SideOnly(Side.CLIENT)
   fun func_145833_n(): Double {
      ASMConfigCore.INSTANCE.getTeModelDrawDistanceSquared()
   }
}
