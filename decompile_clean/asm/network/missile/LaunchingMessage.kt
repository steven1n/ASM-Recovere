package com.gitlab.minecraft_defense_force.asm.network.missile

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.weapon.vls.Module
import com.gitlab.minecraft_defense_force.asm.weapon.vls.TileVLS
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass

public class LaunchingMessage : TileEntityMessage {
   private final var moduleNum: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.moduleNum$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.moduleNum$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   private final var cell: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.cell$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.cell$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   private final var missileType: LaunchableMissileType by Delegates.INSTANCE.notNull()
      private final get() {
         return this.missileType$delegate.getValue(this, $$delegatedProperties[2]) as LaunchableMissileType
      }

      private final set(<set-?>) {
         this.missileType$delegate.setValue(this, $$delegatedProperties[2], var1)
      }


   @JvmStatic
   public LaunchingMessage.Companion Companion = LaunchingMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.moduleNum)
      buf.writeInt(this.cell)
      buf.writeInt(this.missileType.getMemberID())
   }

   protected override fun read(buf: ByteBuf) {
      this.moduleNum = buf.readInt()
      this.cell = buf.readInt()
      var var10001: LaunchableMissileType = MissileType.Companion.getType(buf.readInt())
      if (var10001 !is LaunchableMissileType) {
         var10001 = null
      }

      var10001 = var10001
      if (var10001 != null) {
         this.missileType = var10001
      } else {
         throw IllegalArgumentException("LaunchingMessage getMissileType() not LaunchableMissileType") as java.lang.Throwable
      }
   }

   public constructor(tileV: TileVLS, module: Module, cell: Int, missileType: LaunchableMissileType) : Intrinsics.checkParameterIsNotNull(tileV, "tileV") {
      Intrinsics.checkParameterIsNotNull(module, "module")
      Intrinsics.checkParameterIsNotNull(missileType, "missileType")
      super(tileV)
      this.moduleNum$delegate = Delegates.INSTANCE.notNull()
      this.cell$delegate = Delegates.INSTANCE.notNull()
      this.missileType$delegate = Delegates.INSTANCE.notNull()
      this.moduleNum = module.moduleNum
      this.cell = cell
      this.missileType = missileType
   }

   public companion object : IMessageHandler<LaunchingMessage, IMessage> {
      public open fun onMessage(message: LaunchingMessage, ctx: MessageContext): IMessage? {
         var var10000: TileVLS = LaunchingMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileVLS) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.launch(LaunchingMessage.access$getModuleNum$p(message), LaunchingMessage.access$getCell$p(message), LaunchingMessage.access$getMissileType$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(LaunchingMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(LaunchingMessage.access$getPos$p(message)).append(" is not TileVLS").toString()).toString())
            return null as IMessage
         }
      }
   }
}
