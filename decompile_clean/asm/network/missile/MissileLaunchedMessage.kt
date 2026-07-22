package com.gitlab.minecraft_defense_force.asm.network.missile

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.enums.MissileType
import com.gitlab.minecraft_defense_force.asm.enums.MissileTypeKt
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.InlineTypesKt
import com.gitlab.minecraft_defense_force.asm.toolStruct.MissileId
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import com.gitlab.minecraft_defense_force.asm.weapon.vls.CellMissileStatus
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
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class MissileLaunchedMessage : TileEntityMessage {
   private final var missileID: MissileId by Delegates.INSTANCE.notNull()
      private final get() {
         return this.missileID$delegate.getValue(this, $$delegatedProperties[0]) as MissileId.unbox-impl()
      }

      private final set(<set-?>) {
         this.missileID$delegate.setValue(this, $$delegatedProperties[0], MissileId.box-impl(var1))
      }


   private final var entityID: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.entityID$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.entityID$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   private final var cell: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.cell$delegate.getValue(this, $$delegatedProperties[2]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.cell$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(var1))
      }


   private final var missileType: MissileType?

   protected override fun write(buf: ByteBuf) {
      InlineTypesKt.writeMissileId-mPHERPQ(buf, this.missileID)
      buf.writeInt(this.entityID)
      buf.writeInt(this.cell)
      buf.writeInt(MissileTypeKt.getMemberID(this.missileType))
   }

   protected override fun read(buf: ByteBuf) {
      this.missileID = InlineTypesKt.readMissileId(buf)
      this.entityID = buf.readInt()
      this.cell = buf.readInt()
      this.missileType = MissileType.Companion.getType(buf.readInt())
   }

   fun MissileLaunchedMessage(tileLauncher: TileLauncherBase, missileID: Int, entityID: Int, Cell: Int, type: MissileType) {
      super(tileLauncher)
      this.missileID = missileID
      this.entityID = entityID
      this.cell = Cell
      this.missileType = type
      Logger.info("(ser)Message : Launched Missile. MissileItem${MissileId.toString_impl/* $VF was: toString-impl */(this.missileID)}")
   }

   public companion object : IMessageHandler<MissileLaunchedMessage, IMessage> {
      public open fun onMessage(message: MissileLaunchedMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("(cli)onMessage Receive : Launched Missile. MissileItem").append(MissileId.toString-impl(MissileLaunchedMessage.access$getMissileID$p(message))).toString())
         var var10000: TileLauncherBase = MissileLaunchedMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLauncherBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setCellMissileStatus(MissileLaunchedMessage.access$getCell$p(message), CellMissileStatus.Lunched)
            var10000.setCellItem(MissileLaunchedMessage.access$getCell$p(message), MissileType.Companion.getCanister(MissileLaunchedMessage.access$getMissileType$p(message)))
            if (var10000 is TileVLS) {
               val var13: TileUYK43_CD = var10000 as TileVLS.getTileCD()
               if (var13 == null) {
                  val var10: IMessageHandler = this
                  Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileLaunchedMessage.class).getSimpleName()).append(": ").append("tileVLS has not UYK43_CD").toString())
                  return null as IMessage
               }

               var10000 as TileVLS.setLaunched(MissileLaunchedMessage.access$getCell$p(message))
               val var14: World = MissileLaunchedMessage.access$getWorld(message, ctx)
               var var15: Entity = if (var14 != null)
                  var14.func_73045_a(MissileLaunchedMessage.access$getEntityID$p(message))
                  else
                  null
                  if (var15 !is EntityMissile) {
                  var15 = null
               }

               val var9: EntityMissile = var15 as EntityMissile
               if (var15 as EntityMissile != null) {
                  var9.setTileSVIC-Nva2VqY(var13, var10000, MissileLaunchedMessage.access$getMissileID$p(message), MissileLaunchedMessage.access$getCell$p(message))
               }
            }

            return null
         } else {
            val tileCD: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileLaunchedMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(MissileLaunchedMessage.access$getPos$p(message)).append(" is not TileLauncherBase").toString()).toString())
            return null as IMessage
         }
      }
   }
}
