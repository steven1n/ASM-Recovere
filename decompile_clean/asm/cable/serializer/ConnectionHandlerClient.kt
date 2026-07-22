package com.gitlab.minecraft_defense_force.asm.cable.serializer

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.cable.ConnectionKt
import com.gitlab.minecraft_defense_force.asm.cable.ExtraConnectionUpdate
import com.gitlab.minecraft_defense_force.asm.cable.ICableUpdateTile
import com.gitlab.minecraft_defense_force.asm.cable.IConnectionIO
import com.gitlab.minecraft_defense_force.asm.cable.InfinitySlavePorts
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SlavePort
import cpw.mods.fml.relauncher.Side
import java.io.BufferedInputStream
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.DataInputStream
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import java.util.Map.Entry
import java.util.zip.GZIPInputStream
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.WorldClient
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.ChunkCoordIntPair
import net.minecraft.world.chunk.Chunk

public object ConnectionHandlerClient : ConnectionHandlerCommon(Side.CLIENT) {
   public final val receaves: MutableMap<Int, ByteArrayOutputStream> = LinkedHashMap() as java.util.Map
   public final val willRequestChunks: MutableSet<ChunkCoordIntPair> = LinkedHashSet() as java.util.Set
   @JvmStatic
   public ConnectionHandlerClient INSTANCE = ConnectionHandlerClient();

   public fun onReceive(inId: Int, data: ByteArray) {
      val id: Int = if (inId < 0) inId.inv() else inId
      val `$this$getOrPut$iv`: java.util.Map = receaves
      val `key$iv`: Any = Integer.valueOf(id)
      val `value$iv`: Any = `$this$getOrPut$iv`.get(`key$iv`)
      val var10000: Any
      if (`value$iv` == null) {
         val var10: Any = ByteArrayOutputStream()
         `$this$getOrPut$iv`.put(`key$iv`, var10)
         var10000 = var10
      } else {
         var10000 = `value$iv`
      }

      val bos: ByteArrayOutputStream = var10000 as ByteArrayOutputStream
      var10000 as ByteArrayOutputStream.write(data)
      if (inId < 0) {
         val var10001: ByteArray = bos.toByteArray()
         this.doReceive(var10001)
         receaves.remove(Integer.valueOf(id))
      }
   }

   private fun doReceive(data: ByteArray) {
      val ins: ExtraConnectionUpdate = ExtraConnectionUpdate.INSTANCE
      ConnectionKt.get_nullSetReset().set(Boolean.valueOf(true))
      val var7: java.util.Iterator = INSTANCE.getCableTickUpdateList().entrySet().iterator()

      while (var7.hasNext()) {
         var7.next() as Entry.getValue() as ICableUpdateTile.getPortContainer().doResetPhase()
      }

      ConnectionKt.get_nullSetReset().remove()
      val var24: Closeable = DataInputStream(BufferedInputStream(GZIPInputStream(ByteArrayInputStream(data))))
      var var27: java.lang.Throwable = null as java.lang.Throwable

      try {
         val var29: DataInputStream = var24 as DataInputStream
         val var32: WorldClient = Minecraft.func_71410_x()
            .field_71441_e
         val var33: ConnectionHandlerClient.PacketReader = ConnectionHandlerClient.PacketReader(var29)
         var readType: java.lang.String = null as java.lang.String

         while (true) {
            val tag: Int = var29.readByte()
            if (tag != -1) {
               if (tag != -2) {
                  throw IllegalStateException(
                     StringBuilder().append("incorrect format please check version: ").append(tag).append(", after ").append(readType).toString().toString()
                  ) as java.lang.Throwable
               }

               return
            }

            val tileClassName: java.lang.String = var29.readUTF()
            val x: Int = var29.readInt()
            val y: Int = var29.readInt()
            val z: Int = var29.readInt()
            readType = StringBuilder().append("at ").append(x).append(", ").append(y).append(", ").append(z).toString()
            val var10000: Chunk = var32.func_72938_d(x, z)
            if (var10000.func_76621_g()) {
               INSTANCE.readDummy(var29)
            } else {
               var tile: TileEntity
               var var38: java.lang.String
               run label131@{
                  tile = var32.func_147438_o(x, y, z)
                  if (tile != null) {
                     val var10001: Class = tile.getClass()
                     if (var10001 != null) {
                        var38 = var10001.getSimpleName()
                        return@label131
                     }
                  }

                  var38 = null
               }

               if (Intrinsics.areEqual(tileClassName, var38) xor true) {
                  INSTANCE.readDummy(var29)
               } else {
                  var var36: TileEntity = tile
                  if (tile !is ICableUpdateTile) {
                     var36 = null
                  }

                  if (var36 as ICableUpdateTile == null) {
                     run label135@{
                        INSTANCE.readDummy(var29)
                        var37 = StringBuilder().append("there is block but there isn't collect tile: ")
                        if (tile != null) {
                           val var39: Class = tile.getClass()
                           if (var39 != null) {
                              var38 = var39.getSimpleName()
                              return@label135
                           }
                        }

                        var38 = null
                     }

                     Logger.fatal(var37.append(var38).toString())
                  } else {
                     readType = tile.getClass().getSimpleName()
                     tile as ICableUpdateTile.getPortContainer().doIo(var33)
                  }
               }
            }
         }
      } catch (var19: java.lang.Throwable) {
         var27 = var19
         throw var19
      } finally {
         CloseableKt.closeFinally(var24, var27)
      }
   }

   private fun readDummy(dis: DataInputStream) {
      while (true) {
         dis.mark(1)
         when (dis.readByte()) {
            0, 2, 3 -> continue
            1 -> {
               dis.readInt()
               dis.readInt()
               dis.readInt()
               continue
            }
            else -> {
               dis.reset()
               return
            }
         }
      }
   }

   private class PacketReader(dis: DataInputStream) : IConnectionIO {
      public final val dis: DataInputStream

      public override fun doIo(connection: MasterPort<*, *>) {
         val tag: Int = this.dis.readByte()
         if (tag == 1) {
            connection.$$setData(true, this.dis.readInt(), this.dis.readInt(), this.dis.readInt())
         } else if (tag == 2) {
            connection.$$setData(true, 0, -1, 0)
         } else {
            if (tag != 3) {
               throw IllegalStateException(
                  StringBuilder().append("incorrect format please check version: ").append(tag).toString().toString()
               ) as java.lang.Throwable
            }

            connection.$$setData(false, 0, -1, 0)
         }
      }

      public override fun doIo(connection: SlavePort<*, *>) {
         val tag: Int = this.dis.readByte()
         if (tag == 0) {
            connection.$$setData(true)
         } else {
            if (tag != 3) {
               throw IllegalStateException(
                  StringBuilder().append("incorrect format please check version: ").append(tag).toString().toString()
               ) as java.lang.Throwable
            }

            connection.$$setData(false)
         }
      }

      public override fun doIo(connection: InfinitySlavePorts<*, *>) {
      }

      init {
         Intrinsics.checkParameterIsNotNull(dis, "dis")
         super()
         this.dis = dis
      }
   }
}
