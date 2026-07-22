package com.gitlab.minecraft_defense_force.asm.network.li

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.InlineTypesKt
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class WaypointUpdateMessage : TileEntityMessage {
   private final var missileID: MissileId by Delegates.INSTANCE.notNull()
      private final get() {
         return this.missileID$delegate.getValue(this, $$delegatedProperties[0]) as MissileId.unbox-impl()
      }

      private final set(<set-?>) {
         this.missileID$delegate.setValue(this, $$delegatedProperties[0], MissileId.box-impl(var1))
      }


   private final lateinit var mode: com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage.WaypointUpdateType
   private final var vec: Vec3D?
   @JvmStatic
   public WaypointUpdateMessage.Companion Companion = WaypointUpdateMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      InlineTypesKt.writeMissileId-mPHERPQ(buf, this.missileID)
      buf.writeInt(this.mode.getMemberID())
      if (this.mode === WaypointUpdateMessage.WaypointUpdateType.Add) {
         if (this.vec == null) {
            Intrinsics.throwNpe()
         }

         UtilKt.writeVec3D(buf, this.vec)
      }
   }

   protected override fun read(buf: ByteBuf) {
      this.missileID = InlineTypesKt.readMissileId(buf)
      this.mode = WaypointUpdateMessage.WaypointUpdateType.Companion.getType(buf.readInt())
      if (this.mode === WaypointUpdateMessage.WaypointUpdateType.Add) {
         this.vec = UtilKt.readVec3D(buf)
      }
   }

   private constructor(tileCD: TileUYK43_CD,
      missileID: MissileId,
      mode: com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage.WaypointUpdateType,
      vec: Vec3D
   ) : super(tileCD) {
      this.missileID = missileID
      this.mode = mode
      this.vec = vec
   }

   private constructor(tileCD: TileUYK43_CD,
      missileID: MissileId,
      mode: com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage.WaypointUpdateType
   ) : super(tileCD) {
      this.missileID = missileID
      this.mode = mode
   }

   public companion object : IMessageHandler<WaypointUpdateMessage, IMessage> {
      public open fun onMessage(message: WaypointUpdateMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = WaypointUpdateMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is TileUYK43_CD) {
            val var11: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(WaypointUpdateMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(WaypointUpdateMessage.access$getPos$p(message)).append(" is not TileUYK43_CD").toString()).toString())
            return null as IMessage
         } else {
            var var10000: MissileLaunchingItemTcTM = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(tileEntity as TileUYK43_CD, WaypointUpdateMessage.access$getMissileID$p(message), false, 2, null)
            if (var10000 !is MissileLaunchingItemTcTM) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               val var12: java.util.List = var10000.getWaypoints()
               when (WaypointUpdateMessage$Companion$WhenMappings.$EnumSwitchMapping$0[WaypointUpdateMessage.access$getMode$p(message).ordinal()]) {
                  1 -> {
                     val var17: Vec3D = WaypointUpdateMessage.access$getVec$p(message)
                     if (var17 != null) {
                        var12.add(var17)
                     }
                  }
                  2 -> var12.remove(CollectionsKt.getLastIndex(var12))
                  else -> {}
               }

               tileEntity as TileUYK43_CD.upLLI(var10000)
               return null
            } else {
               throw IllegalStateException(
                  StringBuilder().append("WaypointUpdateMessage: MissileLaunchingItem#").append(MissileId.toString-impl(WaypointUpdateMessage.access$getMissileID$p(message))).append(" is not MissileLaunchingItemTcTM").toString().toString()
               ) as java.lang.Throwable
            }
         }
      }

      public fun add(tileCD: TileUYK43_CD, missileID: MissileId, vec: Vec3D): WaypointUpdateMessage {
         return WaypointUpdateMessage(tileCD, missileID, WaypointUpdateMessage.WaypointUpdateType.Add, vec, null)
      }

      public fun delete(tileCD: TileUYK43_CD, missileID: MissileId): WaypointUpdateMessage {
         return WaypointUpdateMessage(tileCD, missileID, WaypointUpdateMessage.WaypointUpdateType.Del, null)
      }
   }

   private enum class WaypointUpdateType(memberID: Int) {
      Add,
      Del;

      public final val memberID: Int
      @JvmStatic
      public WaypointUpdateMessage.WaypointUpdateType.Companion Companion = WaypointUpdateMessage.WaypointUpdateType.Companion(null);

      init {
         this.memberID = memberID
      }

      public companion object {
         public fun getType(memberID: Int): com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage.WaypointUpdateType {
            var var10000: WaypointUpdateMessage.WaypointUpdateType
            when (memberID) {
               1 -> var10000 = WaypointUpdateMessage.WaypointUpdateType.Add
               2 -> var10000 = WaypointUpdateMessage.WaypointUpdateType.Del
               else -> throw IllegalArgumentException(
                     StringBuilder().append("WaypointUpdateType, input :").append(memberID).append(" isn't Memver").toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
      }
   }
}
