package com.gitlab.minecraft_defense_force.asm

import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerClient
import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerCommon
import com.gitlab.minecraft_defense_force.asm.cable.serializer.ConnectionHandlerServer
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.CableUpdateMessage
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.gameevent.TickEvent
import cpw.mods.fml.common.gameevent.TickEvent.Phase
import cpw.mods.fml.relauncher.Side
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity

public object TickEventManager {
   public final val clientParts: com.gitlab.minecraft_defense_force.asm.TickEventManager.SidedParts = TickEventManager.SidedParts(Side.CLIENT)
   public final val serverParts: com.gitlab.minecraft_defense_force.asm.TickEventManager.SidedParts = TickEventManager.SidedParts(Side.SERVER)
   @JvmStatic
   public TickEventManager INSTANCE = TickEventManager();

   public fun registerCableTickUpdate(CUi: ICableUpdateTile) {
      if (CUi as TileEntity.func_145831_w() !is ActsWorld
         )
       {
         this.getParts(CUi as TileEntity.func_145831_w().field_72995_K).registerCableTickUpdate(CUi)
      }
   }

   public fun unRegisterCableTickUpdate(CUi: ICableUpdateTile) {
      this.getParts(CUi as TileEntity.func_145831_w().field_72995_K).unRegisterCableTickUpdate(CUi)
   }

   public fun unRegisterCableTickUpdateCli(x: Int, y: Int, z: Int) {
      clientParts.unRegisterCableTickUpdateWithPos(x, y, z)
   }

   public fun resetCableTickUpdate(isRemote: Boolean) {
      this.getParts(isRemote).resetCableTickUpdate()
   }

   public fun setUpdate() {
      ModAegisSystem.Companion.getProxy().setUpdate()
   }

   public fun setUpdateAuto(isRemote: Boolean) {
      if (!isRemote) {
         PacketHandlerASM.sendPacketAll(CableUpdateMessage())
      }
   }

   public fun registerCable(cable: TileCable) {
      this.getParts(cable.func_145831_w().field_72995_K).registerCable(cable)
   }

   public fun unRegisterCable(cable: TileCable) {
      this.getParts(cable.func_145831_w().field_72995_K).unRegisterCable(cable)
   }

   public fun getBCheck(isRemote: Boolean): Int {
      return this.getParts(isRemote).getBCheck()
   }

   public fun canBCheck(isRemote: Boolean): Boolean {
      return this.getParts(isRemote).canBCheck()
   }

   public fun onClientTick(action: () -> Unit) {
      clientParts.onTick(action)
   }

   public fun onServerTick(action: () -> Unit) {
      serverParts.onTick(action)
   }

   public fun getParts(isRemote: Boolean): com.gitlab.minecraft_defense_force.asm.TickEventManager.SidedParts {
      return if (isRemote) clientParts else serverParts
   }

   public class SidedParts(side: Side) {
      public final val sideShort: String
      private final val connectionHandler: ConnectionHandlerCommon
      private final val actions: ConcurrentLinkedQueue<() -> Unit>
      public final val side: Side

      public fun onSidedTick(event: TickEvent) {
         if (event.phase === Phase.END
            && ModAegisSystem.Companion.getAsmEnabled()) {
            this.updateCable()
         }

         while (!this.actions.isEmpty()) {
            this.actions.poll() as Function0.invoke()
         }
      }

      public final val cableTickUpdateListSize: Int
         public final get() {
            return this.connectionHandler.getCableTickUpdateListSize()
         }


      public final val bCheck: Int
         public final get() {
            return this.connectionHandler.getBCheck()
         }


      public fun registerCableTickUpdate(CUi: ICableUpdateTile) {
         this.connectionHandler.registerCableTickUpdate(CUi)
      }

      public fun unRegisterCableTickUpdate(CUi: ICableUpdateTile) {
         this.connectionHandler.unRegisterCableTickUpdate(CUi)
      }

      public fun unRegisterCableTickUpdateWithPos(x: Int, y: Int, z: Int) {
         this.connectionHandler.unRegisterCableTickUpdateWithPos(x, y, z)
      }

      public fun resetCableTickUpdate() {
         this.connectionHandler.resetCableTickUpdate()
      }

      public fun registerCable(cable: TileCable) {
         this.connectionHandler.registerCable(cable)
      }

      public fun unRegisterCable(cable: TileCable) {
         this.connectionHandler.unRegisterCable(cable)
      }

      public final val cableTickUpdateList: MutableMap<Vec3I, ICableUpdateTile>
         public final get() {
            return this.connectionHandler.getCableTickUpdateList()
         }


      public fun setUpdate() {
         this.connectionHandler.setUpdate()
      }

      public fun updateCable() {
         this.connectionHandler.updateCable()
      }

      public fun canBCheck(): Boolean {
         return !this.connectionHandler.getNeedUpdate()
      }

      public fun onTick(action: () -> Unit) {
         this.actions.offer(action)
      }

      init {
         Intrinsics.checkParameterIsNotNull(side, "side")
super()
this.side = side
var var10001: java.lang.String
         when (TickEventManager$SidedParts$WhenMappings.$EnumSwitchMapping$0[this.side.ordinal()]) {
            1 -> var10001 = "Cli"
            2 -> var10001 = "Ser"
            else -> throw NoWhenBranchMatchedException()
         }

         this.sideShort = var10001
var var2: ConnectionHandlerCommon
         when (TickEventManager$SidedParts$WhenMappings.$EnumSwitchMapping$1[this.side.ordinal()]) {
            1 -> var2 = ConnectionHandlerClient.INSTANCE
            2 -> var2 = ConnectionHandlerServer.INSTANCE
            else -> throw NoWhenBranchMatchedException()
         }

         this.connectionHandler = var2
         this.actions = ConcurrentLinkedQueue<>()
      }
   }
}
