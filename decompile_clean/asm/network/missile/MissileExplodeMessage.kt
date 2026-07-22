package com.gitlab.minecraft_defense_force.asm.network.missile

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.InlineTypesKt
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass

public class MissileExplodeMessage : TileEntityMessage {
   private final var missileID: MissileId by Delegates.INSTANCE.notNull()
      private final get() {
         return this.missileID$delegate.getValue(this, $$delegatedProperties[0]) as MissileId.unbox-impl()
      }

      private final set(<set-?>) {
         this.missileID$delegate.setValue(this, $$delegatedProperties[0], MissileId.box-impl(var1))
      }


   private final var cell: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.cell$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.cell$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   protected override fun write(buf: ByteBuf) {
      InlineTypesKt.writeMissileId-mPHERPQ(buf, this.missileID)
      buf.writeInt(this.cell)
   }

   protected override fun read(buf: ByteBuf) {
      this.missileID = InlineTypesKt.readMissileId(buf)
      this.cell = buf.readInt()
   }

   fun MissileExplodeMessage(tileEntity: TileLauncherBase, missileID: Int, Cell: Int) {
      super(tileEntity)
      this.missileID = missileID
      this.cell = Cell
      Logger.info("(ser)Message : Explode Missile. MissileItem${MissileId.toString_impl/* $VF was: toString-impl */(this.missileID)}")
   }

   public companion object : IMessageHandler<MissileExplodeMessage, IMessage> {
      public open fun onMessage(message: MissileExplodeMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("(cli)onMessage Receive : Explode Missile. MissileItem").append(MissileId.toString-impl(MissileExplodeMessage.access$getMissileID$p(message))).toString())
         var var10000: TileLauncherBase = MissileExplodeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLauncherBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setCellMissileStatus(MissileExplodeMessage.access$getCell$p(message), CellMissileStatus.Explode)
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileExplodeMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(MissileExplodeMessage.access$getPos$p(message)).append(" is not TileLauncherBase").toString()).toString())
            return null as IMessage
         }
      }
   }
}
