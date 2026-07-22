package com.gitlab.minecraft_defense_force.asm.network.radar

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.DataInput
import java.io.DataInputStream
import java.io.DataOutput
import java.io.DataOutputStream
import java.util.ArrayList
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import org.apache.logging.log4j.Logger

public class RadarDataUpdateMessage : IMessage {
   private final lateinit var addEntityList: List<ClientRadarEntityData>
   private final lateinit var upEntityList: List<ClientRadarEntityData>
   private final lateinit var delEntityList: List<Int>
   private final lateinit var updateMap: Map<String, DebugPointData?>
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   public RadarDataUpdateMessage.Companion Companion = RadarDataUpdateMessage.Companion(null);

   public open fun toBytes(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dos: DataOutputStream = var2 as DataOutputStream
         var `$this$writeCollection$iv`: DataOutput = var2 as DataOutputStream
         var `list$iv`: java.util.List = this.addEntityList
         `$this$writeCollection$iv`.writeInt(this.addEntityList.size())
         var it: java.util.Iterator = `list$iv`.iterator()

         while (it.hasNext()) {
            it.next() as ClientRadarEntityData.writeData(dos)
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.upEntityList
         `$this$writeCollection$iv`.writeInt(this.upEntityList.size())
         it = `list$iv`.iterator()

         while (it.hasNext()) {
            it.next() as ClientRadarEntityData.writeData(dos)
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.delEntityList
         `$this$writeCollection$iv`.writeInt(this.delEntityList.size())
         it = `list$iv`.iterator()

         while (it.hasNext()) {
            dos.writeInt(it.next() as java.lang.Number.intValue())
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.updateMap.entrySet()
         `$this$writeCollection$iv`.writeInt(`list$iv`.size())
         val var33: java.util.Iterator = `list$iv`.iterator()

         while (var33.hasNext()) {
            DebugPointDataKt.writeUpdateData(var33.next() as Entry, dos)
         }
      } catch (var19: java.lang.Throwable) {
         var4 = var19
         throw var19
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }

   public open fun fromBytes(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var27: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dis: DataInputStream = var27 as DataInputStream
         var `$this$readList$iv`: DataInput = var27 as DataInputStream
         var `collection$iv$iv`: java.util.Collection = ArrayList()
         var `size$iv$iv`: Int = `$this$readList$iv`.readInt()
         var var54: Int = 0

         for (var16 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(ClientRadarEntityData.Companion.readData(dis))
         }

         this.addEntityList = `collection$iv$iv` as MutableList<ClientRadarEntityData>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var61 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(ClientRadarEntityData.Companion.readData(dis))
         }

         this.upEntityList = `collection$iv$iv` as MutableList<ClientRadarEntityData>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var62 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(Integer.valueOf(dis.readInt()))
         }

         this.delEntityList = `collection$iv$iv` as MutableList<Int>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var63 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(DebugPointData.Companion.readUpdateData(dis))
         }

         this.updateMap = MapsKt.toMap(`collection$iv$iv` as java.util.List)
      } catch (var25: java.lang.Throwable) {
         var4 = var25
         throw var25
      } finally {
         CloseableKt.closeFinally(var27, var4)
      }
   }

   public override fun toString(): String {
      var var10000: StringBuilder = StringBuilder().append("RadarDataUpdateMessage(addEntityList=")
      var10000 = var10000.append(this.addEntityList).append(", ").append("upEntityList=")
      var10000 = var10000.append(this.upEntityList).append(", ").append("delEntityList=")
      var10000 = var10000.append(this.delEntityList).append(", ").append("updateMap=")
      return var10000.append(this.updateMap).append(')').toString()
   }

   public constructor(addMEL: ArrayList<ServerRadarEntityData>,
      UpMEL: ArrayList<ServerRadarEntityData>,
      delMEL: ArrayList<ServerRadarEntityData>,
      updateMap: Map<String, DebugPointData?>
   ) : Intrinsics.checkParameterIsNotNull(addMEL, "addMEL") {
      Intrinsics.checkParameterIsNotNull(UpMEL, "UpMEL")
      Intrinsics.checkParameterIsNotNull(delMEL, "delMEL")
      Intrinsics.checkParameterIsNotNull(updateMap, "updateMap")
      super()
      var `$this$map$iv`: java.lang.Iterable = addMEL
      var `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(addMEL, 10))

      for (`item$iv$iv` in `$this$map$iv`) {
         `destination$iv$iv`.add(ClientRadarEntityDataKt.ClientRadarEntityData(`item$iv$iv` as ServerRadarEntityData))
      }

      this.addEntityList = `destination$iv$iv` as MutableList<ClientRadarEntityData>
      `$this$map$iv` = UpMEL
      `destination$iv$iv` = ArrayList(CollectionsKt.collectionSizeOrDefault(UpMEL, 10))

      for (var29 in `$this$map$iv`) {
         `destination$iv$iv`.add(ClientRadarEntityDataKt.ClientRadarEntityData(var29 as ServerRadarEntityData))
      }

      this.upEntityList = `destination$iv$iv` as MutableList<ClientRadarEntityData>
      `$this$map$iv` = delMEL
      `destination$iv$iv` = ArrayList(CollectionsKt.collectionSizeOrDefault(delMEL, 10))

      for (var30 in `$this$map$iv`) {
         `destination$iv$iv`.add((var30 as ServerRadarEntityData).trNo)
      }

      this.delEntityList = `destination$iv$iv` as MutableList<Int>
      this.updateMap = updateMap
   }

   public constructor(addMEL: List<ClientRadarEntityData>, UpMEL: List<ClientRadarEntityData>, delMEL: List<Int>, updateMap: Map<String, DebugPointData?>) : Intrinsics.checkParameterIsNotNull(
         addMEL, "addMEL"
      ) {
      Intrinsics.checkParameterIsNotNull(UpMEL, "UpMEL")
      Intrinsics.checkParameterIsNotNull(delMEL, "delMEL")
      Intrinsics.checkParameterIsNotNull(updateMap, "updateMap")
      super()
      this.addEntityList = CollectionsKt.toList(addMEL)
      this.upEntityList = CollectionsKt.toList(UpMEL)
      this.delEntityList = CollectionsKt.toList(delMEL)
      this.updateMap = MapsKt.toMap(updateMap)
   }

   public companion object : IMessageHandler<RadarDataUpdateMessage, IMessage> {
      public open fun onMessage(message: RadarDataUpdateMessage, ctx: MessageContext): IMessage? {
         val radarData: ClientEntityRadarAccess = ModAegisSystem.Companion.getProxy().getRadarData()
         if (!ModAegisSystem.Companion.getProxy()
            .dateInit) {
            val var14: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RadarDataUpdateMessage.class).getSimpleName()).append(": ").append("ASM is not initialized").toString())
            return null as IMessage
         } else {
            RadarDataUpdateMessage.access$getLogger$cp().trace(StringBuilder().append("on Message: ").append(message).toString())
            var id: java.util.Iterator = RadarDataUpdateMessage.access$getAddEntityList$p(message).iterator()

            while (id.hasNext()) {
               radarData.addRadarEntity(id.next() as ClientRadarEntityData)
            }

            id = RadarDataUpdateMessage.access$getAddEntityList$p(message).iterator()

            while (id.hasNext()) {
               val var27: ClientRadarEntityData = id.next() as ClientRadarEntityData
               var27.update(var27)
            }

            var var16: java.util.Iterator = RadarDataUpdateMessage.access$getUpEntityList$p(message).iterator()

            while (var16.hasNext()) {
               val var11: ClientRadarEntityData = var16.next() as ClientRadarEntityData
               val var10000: ClientRadarEntityData = radarData.getEntityDataFromTrack(var11.getTrNo())
               if (var10000 != null) {
                  var10000.update(var11)
               }
            }

            var16 = RadarDataUpdateMessage.access$getDelEntityList$p(message).iterator()

            while (var16.hasNext()) {
               radarData.lostRadarEntityByTrack(var16.next() as java.lang.Number.intValue())
            }

            var16 = RadarDataUpdateMessage.access$getUpdateMap$p(message).entrySet().iterator()

            while (var16.hasNext()) {
               val var13: Entry = var16.next() as Entry
               val var22: java.lang.String = var13.getKey() as java.lang.String
               val var26: DebugPointData = var13.getValue() as DebugPointData
               if (var26 == null) {
                  radarData.removeDebugPoint(var22)
               } else {
                  radarData.setDebugPoint(var22, var26.getPos(), var26.getName())
               }
            }

            return null
         }
      }
   }
}
