package com.gitlab.minecraft_defense_force.asm.network.radar

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.CommonEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.IEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.IRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.client.ClientEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public class AllyShareMessage : IMessage {
   private final lateinit var pos: Vec3I

   private final var trackNo: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.trackNo$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.trackNo$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   private final lateinit var ally: Ally
   @JvmStatic
   public AllyShareMessage.Companion Companion = AllyShareMessage.Companion(null);

   public open fun toBytes(buf: ByteBuf) {
      UtilKt.writeVec3I(buf, this.pos)
      buf.writeInt(this.trackNo)
      buf.writeInt(this.ally.getMemberID())
   }

   public open fun fromBytes(buf: ByteBuf) {
      this.pos = UtilKt.readVec3I(buf)
      this.trackNo = buf.readInt()
      val var10001: Ally = Ally.Companion.getFFFromInt(buf.readInt())
      if (var10001 == null) {
         Intrinsics.throwNpe()
      }

      this.ally = var10001
   }

   public constructor(ERA: ServerEntityRadarAccess, trackNo: Int, Ally: Ally) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {
      Intrinsics.checkParameterIsNotNull(Ally, "Ally")
      super()
      this.trackNo$delegate = Delegates.INSTANCE.notNull()
      this.pos = ERA.radarSearchPosition
      this.trackNo = trackNo
      this.ally = Ally
   }

   public constructor(ERA: ClientEntityRadarAccess, trackNo: Int, Ally: Ally) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {
      Intrinsics.checkParameterIsNotNull(Ally, "Ally")
      super()
      this.trackNo$delegate = Delegates.INSTANCE.notNull()
      this.pos = ERA.radarSearchPosition
      this.trackNo = trackNo
      this.ally = Ally
   }

   public companion object : IMessageHandler<AllyShareMessage, IMessage> {
      public open fun onMessage(message: AllyShareMessage, ctx: MessageContext): IMessage? {
         if (ctx.side == null) {
            Intrinsics.throwNpe()
         }

         var var10000: World
         when (AllyShareMessage$Companion$WhenMappings.$EnumSwitchMapping$0[ctx.side.ordinal()]) {
            1 -> var10000 = ModAegisSystem.Companion.getProxy().getTheWorld()
            2 -> var10000 = ctx.getServerHandler()
                  .field_147369_b
                  .field_70170_p
            else -> throw NoWhenBranchMatchedException()
         }

         var var11: TileEntity = KotlinUtil.getTileEntity(var10000 as IBlockAccess, AllyShareMessage.access$getPos$p(message))
         if (var11 !is TileUYK43_CD) {
            var11 = null
         }

         val var12: TileUYK43_CD = var11 as TileUYK43_CD
         if (var11 as TileUYK43_CD != null) {
            var var8: EntityBasicInfo = null as EntityBasicInfo
            if (ctx.side == null) {
               Intrinsics.throwNpe()
            }

            var var13: CommonEntityRadarAccess
            when (AllyShareMessage$Companion$WhenMappings.$EnumSwitchMapping$1[ctx.side.ordinal()]) {
               1 -> var13 = ModAegisSystem.Companion.getProxy().getRadarData()
               2 -> var13 = var12.getErAccess()
               else -> throw NoWhenBranchMatchedException()
            }

            if (var13 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.IEntityRadarAccess<*>")
            } else {
               val var9: IEntityRadarAccess = var13 as IEntityRadarAccess
               val var10: IRadarEntityData = var13 as IEntityRadarAccess.getEntityDataFromTrack(AllyShareMessage.access$getTrackNo$p(message))
               var13 as IEntityRadarAccess.setDataUpdate(true)
               if (var10 is SingleServerRadarEntityData) {
                  if (var9 == null) {
                     throw TypeCastException(
                        "null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess"
                     )
                  }

                  var8 = var9 as ServerEntityRadarAccess.getEntityBasicInfo(var10 as SingleServerRadarEntityData.getEntityID())
                  KotlinUtilKt.sendPacketPlayers(PacketHandlerASM.INSTANCE, message, var12.getErAccess().getShareRequestedEDP())
               }

               if (var8 != null) {
                  var8.setAlly(AllyShareMessage.access$getAlly$p(message))
               }

               if (var10 != null) {
                  var10.setAlly(AllyShareMessage.access$getAlly$p(message))
               }

               val var14: Side = ctx.side
               if (var14.isServer()
                  && var12.getOperatingMode().isAuto()
                  && var10 is ServerRadarEntityData) {
                  var12.tryAddTargetAuto(var10 as ServerRadarEntityData)
               }

               return null
            }
         } else {
            val tr: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AllyShareMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(AllyShareMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         }
      }
   }
}
