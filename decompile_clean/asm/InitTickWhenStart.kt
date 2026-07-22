package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import cpw.mods.fml.common.FMLCommonHandler
import cpw.mods.fml.common.eventhandler.EventBus
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import cpw.mods.fml.common.gameevent.TickEvent.ClientTickEvent
import cpw.mods.fml.common.gameevent.TickEvent.Phase
import cpw.mods.fml.common.gameevent.TickEvent.ServerTickEvent
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.world.World
import net.minecraftforge.common.DimensionManager

public class InitTickWhenStart {
   private final var cntEr: Int
   @JvmStatic
   private boolean nonSent = true;
   @JvmStatic
   private World worldServerSingle;
   @JvmStatic
   public InitTickWhenStart.Companion Companion = InitTickWhenStart.Companion(null);

   @SubscribeEvent
   public fun onClientTick(event: ClientTickEvent) {
      if (event.phase === Phase.START) {
         if (ModAegisSystem.Companion.getProxy().hasTheWorld()) {
            this.cntEr++
            if (this.cntEr >= 60) {
               ModAegisSystem.Companion.setAsmEnabled(true)
               if (nonSent) {
                  Tool.INSTANCE.sendChatMessage("ASM Start!!")
                  Logger.info("(Cli)ASM Start!!")
                  nonSent = false
               }

               val var10000: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               worldServerSingle = DimensionManager.getWorld(var10000.field_71093_bK) as World
               if (worldServerSingle != null) {
                  Logger.info("(Cli)Set AEE!!")
               }

               FMLCommonHandler.instance().bus().unregister(this)
            }
         } else {
            ModAegisSystem.Companion.getProxy().initTheWorld()
         }
      }
   }

   @SubscribeEvent
   public fun onServerTick(event: ServerTickEvent) {
      if (event.phase === Phase.START) {
         if (ModAegisSystem.Companion.getProxy().hasTheWorld()) {
            this.cntEr++
            if (this.cntEr >= 60) {
               ModAegisSystem.Companion.setAsmEnabled(true)
               TickEventManager.INSTANCE.getServerParts().setUpdate()
               if (worldServerSingle != null) {
                  Logger.info("(Ser)Set AEE Single!!")
               } else {
                  Logger.info("(Ser)Set AEE Multi!!")
               }

               Logger.info("(Ser)ASM Start!!")
               FMLCommonHandler.instance().bus().unregister(this)
            }
         } else {
            ModAegisSystem.Companion.getProxy().initTheWorld()
         }
      }
   }

   public companion object {
      public fun init() {
         InitTickWhenStart.access$setNonSent$cp(true)
         InitTickWhenStart.access$setWorldServerSingle$cp(null as World)
      }
   }
}
