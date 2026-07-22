package com.gitlab.minecraft_defense_force.asm.network.gunLi

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.network.li.ShowToastLIFireResult
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.InlineTypesKt
import com.gitlab.minecraft_defense_force.asm.weapon.WeaponType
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
import java.util.LinkedHashSet
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.tileentity.TileEntity
import org.apache.logging.log4j.Logger

public class GunLancingItemDataUpdateToServerMessage : TileEntityMessage {
   private final lateinit var missileIds: Set<GunLIId>
   private final lateinit var mode: com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual
   private final lateinit var type: WeaponType
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   public GunLancingItemDataUpdateToServerMessage.Companion Companion = GunLancingItemDataUpdateToServerMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         run label166@{
            val it: DataOutputStream = var2 as DataOutputStream
            it.writeInt(this.mode.getId())
            var `$this$writeCollection$iv`: DataOutput
var var10: java.util.Iterator
            when (GunLancingItemDataUpdateToServerMessage$WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()]) {
               1 -> {
                  it.writeByte(this.type.getMemberID())
                  `$this$writeCollection$iv` = it
                  val var25: java.util.Collection = this.missileIds
                  `$this$writeCollection$iv`.writeInt(this.missileIds.size())
                  var10 = var25.iterator()

                  while (true) {
                     if (!var10.hasNext()) {
                        return@label166
                     }

                     InlineTypesKt.writeGunLIId-bCaCzwY(`$this$writeCollection$iv`, var10.next() as GunLIId.unbox-impl())
                  }
               }
               2 -> {
                  `$this$writeCollection$iv` = it
                  val var24: java.util.Collection = this.missileIds
                  `$this$writeCollection$iv`.writeInt(this.missileIds.size())
                  var10 = var24.iterator()

                  while (true) {
                     if (!var10.hasNext()) {
                        return@label166
                     }

                     InlineTypesKt.writeGunLIId-bCaCzwY(`$this$writeCollection$iv`, var10.next() as GunLIId.unbox-impl())
                  }
               }
               3 -> {
                  `$this$writeCollection$iv` = it
                  val var23: java.util.Collection = this.missileIds
                  `$this$writeCollection$iv`.writeInt(this.missileIds.size())
                  var10 = var23.iterator()

                  while (var10.hasNext()) {
                     InlineTypesKt.writeGunLIId-bCaCzwY(`$this$writeCollection$iv`, var10.next() as GunLIId.unbox-impl())
                  }
               }
               4, 5 -> return@label166
               6 -> {
                  `$this$writeCollection$iv` = it
                  val `list$iv`: java.util.Collection = this.missileIds
                  `$this$writeCollection$iv`.writeInt(this.missileIds.size())
                  var10 = `list$iv`.iterator()
               }
               else -> return@label166
            }

            while (var10.hasNext()) {
               InlineTypesKt.writeGunLIId-bCaCzwY(`$this$writeCollection$iv`, var10.next() as GunLIId.unbox-impl())
            }
         }
      } catch (var17: java.lang.Throwable) {
         var4 = var17
         throw var17
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }

   protected override fun read(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var25: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dis: DataInputStream = var25 as DataInputStream
         this.mode = GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Companion.getMode(var25 as DataInputStream.readInt())
         when (GunLancingItemDataUpdateToServerMessage$WhenMappings.$EnumSwitchMapping$1[this.mode.ordinal()]) {
            1 -> {
               this.type = WeaponType.Companion.getType(dis.readByte())
               val var30: DataInput = dis
               val var44: java.util.Collection = LinkedHashSet()
               val var61: Int = var30.readInt()
               var var71: Int = 0

               for (var74 in var61..var71) {
                  var44.add(GunLIId.box-impl(InlineTypesKt.readGunLIId(var30)))
               }

               this.missileIds = var44 as MutableSet<GunLIId>
               break
            }
            2 -> {
               val var29: DataInput = dis
               val var42: java.util.Collection = LinkedHashSet()
               val var60: Int = var29.readInt()
               var var69: Int = 0

               for (var73 in var60..var69) {
                  var42.add(GunLIId.box-impl(InlineTypesKt.readGunLIId(var29)))
               }

               this.missileIds = var42 as MutableSet<GunLIId>
               break
            }
            3 -> {
               val var28: DataInput = dis
               val var40: java.util.Collection = LinkedHashSet()
               val var59: Int = var28.readInt()
               var var67: Int = 0

               for (var72 in var59..var67) {
                  var40.add(GunLIId.box-impl(InlineTypesKt.readGunLIId(var28)))
               }

               this.missileIds = var40 as MutableSet<GunLIId>
            }
            4, 5 -> {}
            6 -> {
               val `$this$readCollectionTo$iv`: DataInput = dis
               val var38: java.util.Collection = LinkedHashSet()
               val `size$iv`: Int = `$this$readCollectionTo$iv`.readInt()
               var var65: Int = 0

               for (var15 in `size$iv`..var65) {
                  var38.add(GunLIId.box-impl(InlineTypesKt.readGunLIId(`$this$readCollectionTo$iv`)))
               }

               this.missileIds = var38 as MutableSet<GunLIId>
            }
            else -> {}
         }
      } catch (var23: java.lang.Throwable) {
         var4 = var23
         throw var23
      } finally {
         CloseableKt.closeFinally(var25, var4)
      }
   }

   private constructor(tileSC: TileUYK43_CD,
      mode: com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual
   ) : super(tileSC) {
      this.mode = mode
      logger.trace("send update $mode")
   }

   private constructor(tileSC: TileUYK43_CD,
      missileIds: Set<GunLIId>,
      mode: com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual
   ) : super(tileSC) {
      this.missileIds = missileIds
      this.mode = mode
      logger.trace("send update $mode: $missileIds")
   }

   private constructor(tileSC: TileUYK43_CD, missileIds: Set<GunLIId>, type: WeaponType) : super(tileSC) {
      this.missileIds = missileIds
      this.mode = GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Assign
      this.type = type
      val var10000: Logger = logger
      val var10001: StringBuilder = StringBuilder().append("send update ")
      if (this.mode == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mode")
      }

      var10000.trace(var10001.append(this.mode).append('(').append(type).append("): ").append(missileIds).toString())
   }

   private constructor(tileUYQ21: TileUYQ21, missileId: GunLIId) : super(tileUYQ21) {
      this.missileIds = SetsKt.setOf(GunLIId.box_impl/* $VF was: box-impl */(missileId))
      this.mode = GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.ManualFire
      val var10000: Logger = logger
      var var10001: StringBuilder = StringBuilder().append("send update ")
      if (this.mode == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mode")
      }

      var10001 = var10001.append(this.mode).append(": ")
      if (this.missileIds == null) {
         Intrinsics.throwUninitializedPropertyAccessException("missileIds")
      }

      var10000.trace(var10001.append(this.missileIds).toString())
   }

   public companion object : IMessageHandler<GunLancingItemDataUpdateToServerMessage, IMessage> {
      public open fun onMessage(message: GunLancingItemDataUpdateToServerMessage, ctx: MessageContext): IMessage? {
val tile: TileEntity = GunLancingItemDataUpdateToServerMessage.access$getTileEntity(message, ctx)
val mode: GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual = GunLancingItemDataUpdateToServerMessage.access$getMode$p(message)
var var10000: TileUYK43_CD
         when (GunLancingItemDataUpdateToServerMessage$Companion$WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            1 -> {
               var var11: TileEntity = tile
               if (tile !is TileUYQ21) {
                  var11 = null
               }

               var10000 = if (var11 as TileUYQ21 != null)
                  var11 as TileUYQ21.getTileCD()
                  else
                  null
                  break
            }
            else -> {
               if (tile == null) {
                  throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD")
               }

               var10000 = tile as TileUYK43_CD
            }
         }

         if (var10000 != null) {
            when (GunLancingItemDataUpdateToServerMessage$Companion$WhenMappings.$EnumSwitchMapping$1[mode.ordinal()]) {
               1 -> {
                  var10000.getGunLI().assign(GunLancingItemDataUpdateToServerMessage.access$getMissileIds$p(message), GunLancingItemDataUpdateToServerMessage.access$getType$p(message))
                  return null
               }
               2 -> {
                  var10000.getGunLI().suspend(GunLancingItemDataUpdateToServerMessage.access$getMissileIds$p(message))
                  return null
               }
               3 -> {
                  var10000.getGunLI().cancel(GunLancingItemDataUpdateToServerMessage.access$getMissileIds$p(message))
                  return null
               }
               4 -> {
                  var10000.getGunLI().cleanLaunchingItems()
                  return null
               }
               5 -> {
                  if (GunLIController.fireOfCan$default(var10000.getGunLI(), null, 1, null)) {
                     return ShowToastLIFireResult(TemplateToasts.ToastTargetCantHit)
                  }

                  return null
               }
               6 -> {
                  if (tile !is TileUYQ21) {
                     return null
                  } else {
                     val var12: GunLIController = var10000.getGunLI()
                     val var10001: Int = CollectionsKt.single(GunLancingItemDataUpdateToServerMessage.access$getMissileIds$p(message)) as GunLIId.unbox-impl()
                     val var10002: EntityPlayerMP = ctx.getServerHandler()
                        .field_147369_b
                     val var13: GunLIId = var12.munualFire-Re4xGBI(var10001, var10002 as EntityPlayer)
                     if (var13 != null) {
                        return GunManualFirePermissionMessage(
                           tile as TileUYQ21,
                           var13.unbox-impl(),
                           Boolean.valueOf(true),
                           null
                        )
                     }

                     return null
                  }
               }
               else -> throw NoWhenBranchMatchedException()
            }
         } else {
            val id: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(GunLancingItemDataUpdateToServerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(GunLancingItemDataUpdateToServerMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         }
      }

      public fun clean(tileSC: TileUYK43_CD): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileSC, GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Clean, null)
      }

      public fun fire(tileSC: TileUYK43_CD): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileSC, GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Fire, null)
      }

      public fun cancel(tileSC: TileUYK43_CD, missileIds: Set<GunLIId>): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileSC, missileIds, GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Cancel, null)
      }

      public fun suspend(tileSC: TileUYK43_CD, missileIds: Set<GunLIId>): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileSC, missileIds, GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Suspend, null)
      }

      public fun assign(tileSC: TileUYK43_CD, missileIds: Set<GunLIId>, type: WeaponType): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileSC, missileIds, type, null)
      }

      public fun manualFire(tileUYQ21: TileUYQ21, missileId: GunLIId): GunLancingItemDataUpdateToServerMessage {
         return GunLancingItemDataUpdateToServerMessage(tileUYQ21, missileId, null)
      }
   }

   private enum class MissileLaunchSyncManual(id: Int) {
      Assign,
      Suspend,
      Cancel,
      Clean,
      Fire,
      ManualFire;

      public final val id: Int
      @JvmStatic
      public GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Companion Companion = GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Companion(
         null
      );

      init {
         this.id = id
      }

      public companion object {
         public fun getMode(id: Int): com.gitlab.minecraft_defense_force.asm.network.gunLi.GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual {
            when (id) {
               0 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Assign
               1 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Suspend
               2 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Cancel
               3 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Clean
               4 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.Fire
               5 -> return GunLancingItemDataUpdateToServerMessage.MissileLaunchSyncManual.ManualFire
               else -> throw IllegalStateException(
                     StringBuilder().append("invalid id: ").append(id).toString().toString()
                  ) as java.lang.Throwable
            }
         }
      }
   }
}
