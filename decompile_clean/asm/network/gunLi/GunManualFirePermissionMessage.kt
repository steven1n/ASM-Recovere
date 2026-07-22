package com.gitlab.minecraft_defense_force.asm.network.gunLi

import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.gui.GuiId
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyq21.TileUYQ21
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraft.client.Minecraft
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.tileentity.TileEntity
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent
import net.minecraft.world.World

public class GunManualFirePermissionMessage : TileEntityMessage {
   private final var gunLIId: GunLIId by Delegates.INSTANCE.notNull()
      private final get() {
         return this.gunLIId$delegate.getValue(this, $$delegatedProperties[0]) as GunLIId.unbox-impl()
      }

      private final set(<set-?>) {
         this.gunLIId$delegate.setValue(this, $$delegatedProperties[0], GunLIId.box-impl(var1))
      }


   private final var authority: Boolean?
   @JvmStatic
   public GunManualFirePermissionMessage.Companion Companion = GunManualFirePermissionMessage.Companion(null);

   protected override fun read(buf: ByteBuf) {
this.gunLIId = GunLIId.constructor-impl(buf.readInt())
var var10001: java.lang.Boolean
      when (buf.readByte()) {
         1 -> var10001 = Boolean.valueOf(true)
         2 -> var10001 = Boolean.valueOf(false)
         else -> var10001 = null
      }

      this.authority = var10001
   }

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.gunLIId)
      val var2: java.lang.Boolean = this.authority
      if (Intrinsics.areEqual(this.authority, Boolean.valueOf(true))) {
         buf.writeByte(1)
      } else if (Intrinsics.areEqual(var2, Boolean.valueOf(false))) {
         buf.writeByte(2)
      } else if (var2 == null) {
         buf.writeByte(0)
      }
   }

   fun GunManualFirePermissionMessage(tileUYQ21: TileUYQ21, gunLIId: Int, authority: java.lang.Boolean) {
      super(tileUYQ21)
      this.gunLIId = gunLIId
      this.authority = authority
   }

   public companion object : IMessageHandler<GunManualFirePermissionMessage, IMessage> {
      public open fun onMessage(message: GunManualFirePermissionMessage, ctx: MessageContext): IMessage? {
         val authority: java.lang.Boolean = GunManualFirePermissionMessage.access$getAuthority$p(message)
         if (authority == null) {
            Minecraft.func_71410_x().field_71439_g.func_145747_a(ChatComponentText(
                  StringBuilder().append("Gun Manual Fire get : ").append(CommonVars.INSTANCE.getGunManualFirePermission()).toString()
               ) as IChatComponent)
         } else if (ctx.side === Side.CLIENT) {
            if (authority.booleanValue()) {
               val tileUYQ21: TileEntity = GunManualFirePermissionMessage.access$getTileEntity(message, ctx)
               if (tileUYQ21 is TileUYQ21) {
                  CommonVars.INSTANCE.setGunManualFirePermission-xJElf_c(GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message)))
                  val var10000: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
                  if (var10000 != null) {
                     val var10001: GuiId = GuiId.GunManualFire
                     val var10002: World = tileUYQ21 as TileUYQ21.func_145831_w()
                     KotlinUtil.openGui(var10000, var10001, var10002, tileUYQ21.field_145851_c, tileUYQ21.field_145848_d, tileUYQ21.field_145849_e)
                  }
               }
            } else {
               CommonVars.INSTANCE.setGunManualFirePermission-xJElf_c(null as GunLIId)
            }

            val var10: StringBuilder = StringBuilder()
            val var13: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
            if (var13 == null) {
               Intrinsics.throwNpe()
            }

            Logger.info(var10.append(var13.func_70005_c_()).append("  Gun Manual Fire Permission : ").append(GunLIId.toString-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message))).append("  set to ").append(GunManualFirePermissionMessage.access$getAuthority$p(message)).toString())
         } else if (!authority.booleanValue()) {
            var var11: TileUYQ21 = GunManualFirePermissionMessage.access$getTileEntity(message, ctx)
            if (var11 !is TileUYQ21) {
               var11 = null
            }

            var11 = var11
            if (var11 == null) {
               return null
            }

            val tileCD: TileUYK43_CD = var11.getTileCD()
            if (tileCD is TileUYK43_CD) {
               val realLI: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(tileCD.getGunLI().getContainer(), GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message)), false, 2, null) as GunLaunchingItem
               val var9: GunLIId
               if (realLI != null
                  && (
                     realLI.getPhase() === GunLaunchItemPhase.ManualFire
                        || realLI.getPhase() === GunLaunchItemPhase.ManualReady
                  )
                  && Intrinsics.areEqual(realLI.getManualFiringPlayer(), ctx.getServerHandler()
                        .field_147369_b)) {
                  LIContainer.replaseLaunchingItem$default(tileCD.getGunLI().getContainer(), realLI.ready(), false, 2, null)
                  var9 = GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message))
               } else {
                  var9 = null as GunLIId
               }

               if (var9 != null) {
                  return GunManualFirePermissionMessage(
                     var11,
                     var9.unbox-impl(),
                     Boolean.valueOf(false),
                     null
                  )
               }

               return null
            }
         }

         return null
      }
   }
}
