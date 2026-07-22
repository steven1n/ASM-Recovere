package com.gitlab.minecraft_defense_force.asm.network.gunLi

import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.InlineTypesKt
import com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.DataInputStream
import java.io.DataOutputStream
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import org.apache.logging.log4j.Logger

public class GunManualFireLaunchMessage : TileEntityMessage {
   private final var gunLIID: GunLIId by Delegates.INSTANCE.notNull()
      private final get() {
         return this.gunLIID$delegate.getValue(this, $$delegatedProperties[0]) as GunLIId.unbox-impl()
      }

      private final set(<set-?>) {
         this.gunLIID$delegate.setValue(this, $$delegatedProperties[0], GunLIId.box-impl(var1))
      }


   private final lateinit var mode: com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFireLaunchMessage.ManualFireMode
   @JvmStatic
   private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
   @JvmStatic
   public GunManualFireLaunchMessage.Companion Companion = GunManualFireLaunchMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataOutputStream = var2 as DataOutputStream
         it.writeBoolean(this.mode.getMemberID())
         InlineTypesKt.writeGunLIId-bCaCzwY(it, this.gunLIID)
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }

   protected override fun read(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var11: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         this.mode = GunManualFireLaunchMessage.ManualFireMode.Companion.getType(var11 as DataInputStream.readBoolean())
         this.gunLIID = InlineTypesKt.readGunLIId(var11 as DataInputStream)
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var11, var4)
      }
   }

   private constructor(tileCD: TileUYK43_CD,
      gunliID: GunLIId,
      mode: com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFireLaunchMessage.ManualFireMode
   ) : super(tileCD) {
      this.gunLIID = gunliID
      this.mode = mode
      logger.trace("Manual Fire M:send update $mode: ${GunLIId.toString_impl/* $VF was: toString-impl */(gunliID)}")
   }

   public companion object : IMessageHandler<GunManualFireLaunchMessage, IMessage> {
      public open fun onMessage(message: GunManualFireLaunchMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43_CD = GunManualFireLaunchMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 == null) {
            val var11: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(GunManualFireLaunchMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(GunManualFireLaunchMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         } else {
            val player: EntityPlayerMP = ctx.getServerHandler()
   .field_147369_b
val realLI: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(var10000.getGunLI().getContainer(), GunLIId.box-impl(GunManualFireLaunchMessage.access$getGunLIID$p(message)), false, 2, null) as GunLaunchingItem
var var21: GunLaunchingItem
            when (GunManualFireLaunchMessage$Companion$WhenMappings.$EnumSwitchMapping$0[GunManualFireLaunchMessage.access$getMode$p(message).ordinal()]) {
               1 -> var21 = if (realLI != null)
                     realLI.manualFire(player as EntityPlayer)
                     else
                     null
                  2 -> {
                  if (realLI != null) {
                     val var20: TileNavalGun = realLI.gun(var10000)
                     if (var20 != null) {
                        var21 = realLI.manualReady(player as EntityPlayer, var20)
                        break
                     }
                  }

                  var21 = null
                  break
               }
               else -> throw NoWhenBranchMatchedException()
            }

            if (var21 != null) {
               LIContainer.replaseLaunchingItem$default(var10000.getGunLI().getContainer(), var21, false, 2, null)
            }

            return null
         }
      }

      public fun launching(tileCD: TileUYK43_CD, missileIds: GunLIId): GunManualFireLaunchMessage {
         return GunManualFireLaunchMessage(tileCD, missileIds, GunManualFireLaunchMessage.ManualFireMode.Launching, null)
      }

      public fun ready(tileCD: TileUYK43_CD, missileIds: GunLIId): GunManualFireLaunchMessage {
         return GunManualFireLaunchMessage(tileCD, missileIds, GunManualFireLaunchMessage.ManualFireMode.Ready, null)
      }
   }

   protected enum class ManualFireMode(memberID: Boolean) {
      Launching,
      Ready;

      public final val memberID: Boolean
      @JvmStatic
      public GunManualFireLaunchMessage.ManualFireMode.Companion Companion = GunManualFireLaunchMessage.ManualFireMode.Companion(null);

      init {
         this.memberID = memberID
      }

      public companion object {
         public fun getType(memberID: Boolean): com.gitlab.minecraft_defense_force.asm.network.gunLi.GunManualFireLaunchMessage.ManualFireMode {
            return if (memberID) GunManualFireLaunchMessage.ManualFireMode.Launching else GunManualFireLaunchMessage.ManualFireMode.Ready
         }
      }
   }
}
