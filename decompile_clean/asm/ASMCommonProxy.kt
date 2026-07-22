package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.other.SendChatMessage
import cpw.mods.fml.server.FMLServerHandler
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.server.MinecraftServer
import net.minecraft.world.World

public class ASMCommonProxy : ASMProxy {
   public override fun initTheWorld() {
      val var10001: FMLServerHandler = FMLServerHandler.instance()
      val var1: MinecraftServer = var10001.getServer()
      val var2: World = var1.func_130014_f_()
      this.setTheWorld(var2)
   }

   public open val player: EntityPlayer
      public open get() {
         throw IllegalStateException("player is not supported on the server side") as java.lang.Throwable
      }


   public override fun setReset() {
      this.resetTheWorld()
   }

   public override fun sendChatMessage(st: String) {
      PacketHandlerASM.sendPacketAll(SendChatMessage(st))
   }

   public override fun sendChatMessage(st: String, EP: EntityPlayer) {
      PacketHandlerASM.sendPacketEPM(SendChatMessage(st), EP as EntityPlayerMP)
   }

   public override fun setUpdate() {
      TickEventManager.INSTANCE.getServerParts().setUpdate()
   }
}
