package com.gitlab.minecraft_defense_force.asm.network

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.hooks.HooksKt
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.common.network.ByteBufUtils
import cpw.mods.fml.common.network.simpleimpl.IMessage
import io.netty.buffer.ByteBuf
import java.io.DataInput
import java.io.DataInputStream
import java.io.DataOutput
import java.io.DataOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.util.ArrayList
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.server.management.PlayerManager
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.World
import net.minecraft.world.WorldServer

public fun OutputStream.gzip(size: Int = 512, syncFlush: Boolean = false): GZIPOutputStream {
   return GZIPOutputStream(`$this$gzip`, size, syncFlush)
}

public fun InputStream.gunzip(size: Int = 512): GZIPInputStream {
   return GZIPInputStream(`$this$gunzip`, size)
}

public fun OutputStream.forData(): DataOutputStream {
   return DataOutputStream(`$this$forData`)
}

public fun InputStream.toData(): DataInputStream {
   return DataInputStream(`$this$toData`)
}

public inline fun <T> DataInput.readList(block: (DataInput) -> T): List<T> {
   val `$this$readCollectionTo$iv`: DataInput = `$this$readList`
   val `collection$iv`: java.util.Collection = ArrayList()
   val `size$iv`: Int = `$this$readList`.readInt()
   var var12: Int = 0

   for (var9 in `size$iv`..var12) {
      `collection$iv`.add(block.invoke(`$this$readCollectionTo$iv`))
   }

   return `collection$iv` as MutableList<T>
}

public inline fun <T> DataOutput.writeList(list: List<T>, block: (DataOutput, T) -> Unit) {
   val `$this$writeCollection$iv`: DataOutput = `$this$writeList`
   `$this$writeList`.writeInt(list.size())
   val var6: java.util.Iterator = list.iterator()

   while (var6.hasNext()) {
      block.invoke(`$this$writeCollection$iv`, var6.next())
   }
}

public inline fun <T, C : MutableCollection<T>> DataInput.readCollectionTo(collection: C, block: (DataInput) -> T): C {
   val size: Int = `$this$readCollectionTo`.readInt()
   var var10: Int = 0

   for (var7 in size..var10) {
      collection.add(block.invoke(`$this$readCollectionTo`))
   }

   return (C)collection
}

public inline fun <T> DataOutput.writeCollection(list: Collection<T>, block: (DataOutput, T) -> Unit) {
   `$this$writeCollection`.writeInt(list.size())
   val var5: java.util.Iterator = list.iterator()

   while (var5.hasNext()) {
      block.invoke(`$this$writeCollection`, var5.next())
   }
}

public inline fun ByteBuf.readUTF8String(): String {
   val var10000: java.lang.String = ByteBufUtils.readUTF8String(`$this$readUTF8String`)
   return var10000
}

public inline fun ByteBuf.writeUTF8String(string: String) {
   ByteBufUtils.writeUTF8String(`$this$writeUTF8String`, string)
}

public fun ByteBuf.outputStream(): OutputStream {
   return ByteBufOutputStream(`$this$outputStream`)
}

public fun PacketHandlerASM.sendPacketPlayers(message: IMessage, players: Iterable<EntityPlayerMP>) {
   val var4: java.util.Iterator = players.iterator()

   while (var4.hasNext()) {
      PacketHandlerASM.sendPacketEPM(message, var4.next() as EntityPlayerMP)
   }
}

public fun PacketHandlerASM.sendPacketPlayersLoadingTheBlock(message: IMessage, block: TileEntity) {
   var var10000: World = block.func_145831_w()
   if (var10000 !is WorldServer) {
      var10000 = null
   }

   var world: WorldServer = var10000 as WorldServer
   if (var10000 as WorldServer == null
      && block.func_145831_w() is ActsWorld
      && !block.func_145831_w().field_72995_K) {
      var10000 = block.func_145831_w()
      if (var10000 == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.acts.ActsWorld")
      }

      var10000 = var10000 as ActsWorld.getTileACTS().func_145831_w()
      if (var10000 !is WorldServer) {
         var10000 = null
      }

      world = var10000 as WorldServer
   }

   if (world == null) {
      Logger.error(StringBuilder().append("sendPacketPlayersLoadingTheBlock called for client world with ").append(message).append(" for ").append(KotlinUtil.getVec(block)).toString())
   } else {
      val var10002: PlayerManager = world.func_73040_p()
      KotlinUtilKt.sendPacketPlayers(`$this$sendPacketPlayersLoadingTheBlock`, message, HooksKt.getLoadingPlayersAt(var10002, block.field_145851_c / 16, block.field_145849_e / 16))
   }
}

public fun PacketHandlerASM.sendPacketPlayersLoadingThePos(message: IMessage, worldObj: World, posX: Double, posZ: Double) {
   var var10000: World = worldObj
   if (worldObj !is WorldServer) {
      var10000 = null
   }

   val var20: WorldServer = var10000 as WorldServer
   if (var10000 as WorldServer != null) {
      val var10002: PlayerManager = var20.func_73040_p()
      KotlinUtilKt.sendPacketPlayers(`$this$sendPacketPlayersLoadingThePos`, message, HooksKt.getLoadingPlayersAt(var10002, (int)Math.floor(posX) / 16, (int)Math.floor(posZ) / 16))
   } else {
      Logger.error(StringBuilder().append("sendPacketPlayersLoadingTheBlock called for client world with ").append(message).append(" for (").append(posX).append(", ").append(posZ).append(')').toString())
   }
}
