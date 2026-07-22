package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.weapon.ISimpleBulletWeapon
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class SyncAutoWeaponMessage : TileEntityMessage {
   public final var bulletStack: Int
      internal set

   @JvmStatic
   public SyncAutoWeaponMessage.Companion Companion = SyncAutoWeaponMessage.Companion(null);

   protected override fun read(buf: ByteBuf) {
      this.bulletStack = buf.readInt()
   }

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.bulletStack)
   }

   public constructor(autoweapon: ISimpleBulletWeapon, marker: Int) : Intrinsics.checkParameterIsNotNull(autoweapon, "autoweapon") {
      super(autoweapon as TileEntity)
      this.bulletStack = autoweapon.bulletStack
   }

   public companion object : IMessageHandler<SyncAutoWeaponMessage, IMessage> {
      public open fun onMessage(message: SyncAutoWeaponMessage, ctx: MessageContext): IMessage? {
         var var10000: TileEntity = SyncAutoWeaponMessage.access$getTileEntity(message, ctx)
         if (var10000 !is ISimpleBulletWeapon) {
            var10000 = null
         }

         val var7: ISimpleBulletWeapon = var10000 as ISimpleBulletWeapon
         if (var10000 as ISimpleBulletWeapon != null) {
            var7.setBulletStack(message.getBulletStack())
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(SyncAutoWeaponMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(SyncAutoWeaponMessage.access$getPos$p(message)).append(" is not TileAutoWeapon").toString()).toString())
            return null as IMessage
         }
      }

      public operator fun <SimpleBulletWeapon> invoke(weapon: SimpleBulletWeapon): SyncAutoWeaponMessage
         where SimpleBulletWeapon : ISimpleBulletWeapon
         
         SimpleBulletWeapon : TileEntity
      {
         return SyncAutoWeaponMessage(weapon as ISimpleBulletWeapon, 0)
      }
   }
}
