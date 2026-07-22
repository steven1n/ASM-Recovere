package com.gitlab.minecraft_defense_force.asm.network.radar

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientRadarEntityDataKt
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointInfo
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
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
import kotlin.jvm.internal.Intrinsics
import org.apache.logging.log4j.Logger

public class RadarDataNewMessage : IMessage {
   private final lateinit var entityList: List<ClientRadarEntityData>
   private final var radarSearchPosition: Vec3I?
   private final lateinit var debugPoints: List<DebugPointData>
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   private Vec3I MAX_VEC3I = Vec3I(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
   @JvmStatic
   public RadarDataNewMessage.Companion Companion = RadarDataNewMessage.Companion(null);

   public open fun toBytes(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dos: DataOutputStream = var2 as DataOutputStream
         var radarSearchPosition: DataOutput = var2 as DataOutputStream
         var `list$iv`: java.util.List = this.entityList
         radarSearchPosition.writeInt(this.entityList.size())
         var var12: java.util.Iterator = `list$iv`.iterator()

         while (var12.hasNext()) {
            var12.next() as ClientRadarEntityData.writeData(dos)
         }

         radarSearchPosition = dos
         `list$iv` = this.debugPoints
         radarSearchPosition.writeInt(this.debugPoints.size())
         var12 = `list$iv`.iterator()

         while (var12.hasNext()) {
            var12.next() as DebugPointData.writeData(dos)
         }

         if (this.radarSearchPosition != null) {
            UtilKt.writeVec3I(dos, this.radarSearchPosition)
         } else {
            UtilKt.writeVec3I(dos, MAX_VEC3I)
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
         var radarSearchPosition: DataInput = var27 as DataInputStream
         var `collection$iv$iv`: java.util.Collection = ArrayList()
         var `size$iv$iv`: Int = radarSearchPosition.readInt()
         var var39: Int = 0

         for (var16 in `size$iv$iv`..var39) {
            `collection$iv$iv`.add(ClientRadarEntityData.Companion.readData(dis))
         }

         this.entityList = `collection$iv$iv` as MutableList<ClientRadarEntityData>
         radarSearchPosition = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = radarSearchPosition.readInt()
         var39 = 0

         for (var42 in `size$iv$iv`..var39) {
            `collection$iv$iv`.add(DebugPointData.Companion.readData(dis))
         }

         this.debugPoints = `collection$iv$iv` as MutableList<DebugPointData>
         var var31: Vec3I = UtilKt.readVec3I(dis)
         if (Intrinsics.areEqual(var31, MAX_VEC3I)) {
            var31 = null as Vec3I
         }

         this.radarSearchPosition = var31
      } catch (var25: java.lang.Throwable) {
         var4 = var25
         throw var25
      } finally {
         CloseableKt.closeFinally(var27, var4)
      }
   }

   public override fun toString(): String {
      val var10000: StringBuilder = StringBuilder().append("RadarDataNewMessage(entityList=")
      return var10000.append(this.entityList).append(", radarSearchPosition=").append(this.radarSearchPosition).append(')').toString()
   }

   public constructor(entityList: Collection<ServerRadarEntityData>, debugPoints: Collection<DebugPointInfo>, radarSearchPosition: Vec3I?) : Intrinsics.checkParameterIsNotNull(
         entityList, "entityList"
      ) {
      Intrinsics.checkParameterIsNotNull(debugPoints, "debugPoints")
      super()
      var `$this$map$iv`: java.lang.Iterable = entityList
      var `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(entityList, 10))

      for (`item$iv$iv` in `$this$map$iv`) {
         `destination$iv$iv`.add(ClientRadarEntityDataKt.ClientRadarEntityData(`item$iv$iv` as ServerRadarEntityData))
      }

      this.entityList = `destination$iv$iv` as MutableList<ClientRadarEntityData>
      `$this$map$iv` = debugPoints
      `destination$iv$iv` = ArrayList(CollectionsKt.collectionSizeOrDefault(debugPoints, 10))

      for (var22 in `$this$map$iv`) {
         `destination$iv$iv`.add(DebugPointData(var22 as DebugPointInfo))
      }

      this.debugPoints = `destination$iv$iv` as MutableList<DebugPointData>
      this.radarSearchPosition = radarSearchPosition
   }

   public constructor(entityList: Collection<ClientRadarEntityData>, debugPoints: Collection<DebugPointInfo>, radarSearchPosition: Vec3I?, marker: Int = 0) : Intrinsics.checkParameterIsNotNull(
         entityList, "entityList"
      ) {
      Intrinsics.checkParameterIsNotNull(debugPoints, "debugPoints")
      super()
      this.entityList = CollectionsKt.toList(entityList)
      val `$this$map$iv`: java.lang.Iterable = debugPoints
      val `destination$iv$iv`: java.util.Collection = ArrayList(CollectionsKt.collectionSizeOrDefault(debugPoints, 10))

      for (`item$iv$iv` in `$this$map$iv`) {
         `destination$iv$iv`.add(DebugPointData(`item$iv$iv` as DebugPointInfo))
      }

      this.debugPoints = `destination$iv$iv` as MutableList<DebugPointData>
      this.radarSearchPosition = radarSearchPosition
   }

   public companion object : IMessageHandler<RadarDataNewMessage, IMessage> {
      public open fun onMessage(message: RadarDataNewMessage, ctx: MessageContext): IMessage? {
         RadarDataNewMessage.access$getLogger$cp().info(StringBuilder().append("RadarDataNewMessage: ").append(message).toString())
         ModAegisSystem.Companion.getProxy().getRadarData().onRadarDataNewMessage(RadarDataNewMessage.access$getEntityList$p(message), RadarDataNewMessage.access$getDebugPoints$p(message), RadarDataNewMessage.access$getRadarSearchPosition$p(message))
         return null
      }
   }
}
