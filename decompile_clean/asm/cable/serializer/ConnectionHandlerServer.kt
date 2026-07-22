package com.gitlab.minecraft_defense_force.asm.cable.serializer

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.block.cable.TileCable
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.IConnectionIO
import com.gitlab.minecraft_defense_force.asm.cable.InfinitySlavePorts
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import com.gitlab.minecraft_defense_force.asm.hooks.PlayerLoadChunkEvent
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.CableConnectionDataPacketMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.eventhandler.SubscribeEvent
import cpw.mods.fml.common.gameevent.TickEvent.ServerTickEvent
import cpw.mods.fml.relauncher.Side
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.DataOutputStream
import java.io.OutputStream
import java.util.ArrayList
import java.util.LinkedHashSet
import java.util.zip.GZIPOutputStream
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World
import net.minecraft.world.chunk.Chunk

public object ConnectionHandlerServer : ConnectionHandlerCommon(Side.SERVER) {
   private final var packetId: Int
   private final var packets: List<CableConnectionDataPacketMessage> = CollectionsKt.emptyList()
   private final val sendRequestedPlayers: MutableSet<EntityPlayerMP> = LinkedHashSet() as java.util.Set
   @JvmStatic
   public ConnectionHandlerServer INSTANCE = ConnectionHandlerServer();

   public override fun setUpdate() {
      this.setNeedUpdate(true)
   }

   public override fun updateCable() {
      if (this.getNeedUpdate()) {
         Logger.trace(StringBuilder().append("# CableUpdate ").append(this.getSideShort()).append('.').toString())
         val `$i$f$forEach`: java.util.Iterator = this.getCables().values().iterator()

         while (`$i$f$forEach`.hasNext()) {
            val `iterator$iv`: TileCable = `$i$f$forEach`.next() as TileCable
            if (!`iterator$iv`.func_145831_w().func_72899_e(`iterator$iv`.field_145851_c, `iterator$iv`.field_145848_d, `iterator$iv`.field_145849_e)) {
               `$i$f$forEach`.remove()
            } else if (`iterator$iv`.func_145837_r()) {
               `$i$f$forEach`.remove()
            }
         }

         val var10: java.util.List = CollectionsKt.toMutableList(this.getCables().values())

         while (true) {
            if (var10.isEmpty()) {
               var `iterator$ivx`: java.util.Iterator = this.getCableTickUpdateList().values().iterator()

               while (`iterator$ivx`.hasNext()) {
                  val var26: ICableUpdateTile = `iterator$ivx`.next() as ICableUpdateTile
                  if (var26 !is TileEntity) {
                     throw IllegalStateException(
                        "There is CableUpdateTile which is not instance of TileEntity".toString()
                     ) as java.lang.Throwable
                  }

                  val var10000: Chunk = var26 as TileEntity.func_145831_w().func_72938_d((var26 as TileEntity).field_145851_c, (var26 as TileEntity).field_145849_e)
                  if (var10000.func_76621_g()) {
                     `iterator$ivx`.remove()
                  } else if (var26 as TileEntity.func_145837_r()) {
                     `iterator$ivx`.remove()
                  }
               }

               `iterator$ivx` = this.getCableTickUpdateList().values().iterator()

               while (`iterator$ivx`.hasNext()) {
                  `iterator$ivx`.next() as ICableUpdateTile.getPortContainer().doResetPhase()
               }

               `iterator$ivx` = this.getCableTickUpdateList().values().iterator()

               while (`iterator$ivx`.hasNext()) {
                  `iterator$ivx`.next() as ICableUpdateTile.getPortContainer().doConnectPhase()
               }

               `iterator$ivx` = this.getCableTickUpdateList().values().iterator()

               while (`iterator$ivx`.hasNext()) {
                  `iterator$ivx`.next() as ICableUpdateTile.doSomethingPhase()
               }

               this.sendPackets(this.getCableTickUpdateList().values())
               this.setBCheck(this.getBCheck() + 1)
               this.setNeedUpdate(false)
               break
            }

            val var12: TileCable = CollectionsKt.first(var10) as TileCable
            var12.updateCableNetwork(var10)
            var10.remove(var12)
         }
      }
   }

   public fun sendPackets(tiles: Iterable<ICableUpdateTile>) {
      val sender: ConnectionHandlerServer.LongPacketsCreator = ConnectionHandlerServer.LongPacketsCreator(packetId++)
      val var15: Closeable = DataOutputStream(GZIPOutputStream(sender))
      var var5: java.lang.Throwable = null as java.lang.Throwable

      try {
         val `element$iv`: DataOutputStream = var15 as DataOutputStream
         val senderx: ConnectionHandlerServer.PacketSender = ConnectionHandlerServer.PacketSender(var15 as DataOutputStream)
         val var9: java.util.Iterator = tiles.iterator()

         while (var9.hasNext()) {
            val tile: ICableUpdateTile = var9.next() as ICableUpdateTile
            `element$iv`.writeByte(-1)
            if (tile == null) {
               throw TypeCastException("null cannot be cast to non-null type net.minecraft.tileentity.TileEntity")
            }

            `element$iv`.writeUTF(tile.getClass().getSimpleName())
            `element$iv`.writeInt((tile as TileEntity).field_145851_c)
            `element$iv`.writeInt((tile as TileEntity).field_145848_d)
            `element$iv`.writeInt((tile as TileEntity).field_145849_e)
            tile.getPortContainer().doIo(senderx)
         }

         `element$iv`.writeByte(-2)
      } catch (var13: java.lang.Throwable) {
         var5 = var13
         throw var13
      } finally {
         CloseableKt.closeFinally(var15, var5)
      }

      val var18: java.util.Iterator = sender.getPackets().iterator()

      while (var18.hasNext()) {
         PacketHandlerASM.sendPacketAll(var18.next() as CableConnectionDataPacketMessage)
      }

      sendRequestedPlayers.clear()
      packets = CollectionsKt.toList(sender.getPackets())
   }

   @SubscribeEvent
   public fun onPlayerLoadChunkEvent(event: PlayerLoadChunkEvent) {
      sendRequestedPlayers.add(event.getPlayerMP())
   }

   @SubscribeEvent
   public fun onServerTick(event: ServerTickEvent) {
      val var4: java.util.Iterator = packets.iterator()

      while (var4.hasNext()) {
         KotlinUtilKt.sendPacketPlayers(PacketHandlerASM.INSTANCE, var4.next() as CableConnectionDataPacketMessage, sendRequestedPlayers)
      }

      sendRequestedPlayers.clear()
   }

   public fun requestCableConnectionData(player: EntityPlayerMP) {
      sendRequestedPlayers.add(player)
   }

   private class LongPacketsCreator(id: Int) : OutputStream {
      private final val bytes: ByteArrayOutputStream
      public final val packets: MutableList<CableConnectionDataPacketMessage>
      private final var sendSize: Int
      private final var read: Int
      public final val id: Int

      public override fun write(b: Int) {
         this.bytes.write(b)
         this.tryToSend()
      }

      public override fun write(b: ByteArray, off: Int, len: Int) {
         this.bytes.write(b)
         this.tryToSend()
      }

      public override fun flush() {
         this.bytes.flush()
         super.flush()
      }

      public override fun close() {
         var send: ByteArray = null as ByteArray

         while (this.read + this.sendSize < this.bytes.size()) {
            if (send != null) {
               this.packets.add(CableConnectionDataPacketMessage(this.id, send))
            }

            val var10000: ByteArray = this.bytes.toByteArray()
            send = ArraysKt.copyOfRange(var10000, this.read, this.read + this.sendSize)
            this.read = this.read + this.sendSize
         }

         if (this.read < this.bytes.size()) {
            if (send != null) {
               this.packets.add(CableConnectionDataPacketMessage(this.id, send))
            }

            val var23: ByteArray = this.bytes.toByteArray()
            send = ArraysKt.copyOfRange(var23, this.read, var23.length)
            this.read = this.read + this.sendSize
         }

         val var14: java.util.Collection = this.packets
         val var24: CableConnectionDataPacketMessage = CableConnectionDataPacketMessage
         val var10002: Int = this.id.inv()
         var var10003: ByteArray = send
         if (send == null) {
            var10003 = ByteArray(0)
         }

         var24./* $VF: Unable to resugar constructor */<init>(var10002, var10003)
         var14.add(var24)
      }

      private fun tryToSend() {
         while (this.read + this.sendSize < this.bytes.size()) {
            val var10000: ByteArray = this.bytes.toByteArray()
            this.packets.add(CableConnectionDataPacketMessage(
                  this.id,
                  ArraysKt.copyOfRange(var10000, this.read, this.read + this.sendSize)
               ))
            this.read = this.read + this.sendSize
         }
      }

      init {
         this.id = id
         this.bytes = ByteArrayOutputStream()
         this.packets = ArrayList<>()
         this.sendSize = 200
      }
   }

   private class PacketSender(dos: DataOutputStream) : IConnectionIO {
      public final val dos: DataOutputStream

      public override fun doIo(connection: MasterPort<*, *>) {
         val accept: Boolean = connection.getAccept()
         val var10000: TileEntity = connection.getOtherPeer()
         val to: Vec3I = if (var10000 != null)
            KotlinUtil.getVec(var10000)
            else
            null
            if (accept) {
            if (to != null) {
               this.dos.writeByte(1)
               this.dos.writeInt(to.x)
               this.dos.writeInt(to.y)
               this.dos.writeInt(to.z)
            } else {
               this.dos.writeByte(2)
            }
         } else {
            this.dos.writeByte(3)
         }
      }

      public override fun doIo(connection: SlavePort<*, *>) {
         if (connection.getAccept()) {
            this.dos.writeByte(0)
         } else {
            this.dos.writeByte(3)
         }
      }

      public override fun doIo(connection: InfinitySlavePorts<*, *>) {
      }

      init {
         Intrinsics.checkParameterIsNotNull(dos, "dos")
         super()
         this.dos = dos
      }
   }
}
