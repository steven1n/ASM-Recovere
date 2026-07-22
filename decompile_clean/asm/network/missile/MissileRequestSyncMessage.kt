package com.gitlab.minecraft_defense_force.asm.network.missile

import com.gitlab.minecraft_defense_force.asm.enums.LaunchableMissileType
import com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile
import com.gitlab.minecraft_defense_force.asm.weapon.base.TileLauncherBase
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraft.entity.Entity
import net.minecraft.world.World

public class MissileRequestSyncMessage : IMessage {
   private final var entityId: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.entityId$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.entityId$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   public open fun fromBytes(byteBuf: ByteBuf) {
      this.entityId = byteBuf.readInt()
   }

   public open fun toBytes(byteBuf: ByteBuf) {
      byteBuf.writeInt(this.entityId)
   }

   public constructor(entityId: Int) : this.entityId = entityId
   public companion object : IMessageHandler<MissileRequestSyncMessage, IMessage> {
      public open fun onMessage(missileRequestSyncMessage: MissileRequestSyncMessage, messageContext: MessageContext): IMessage? {
         val var10000: Entity = messageContext.getServerHandler()
               .field_147369_b
               .field_70170_p.func_73045_a(MissileRequestSyncMessage.access$getEntityId$p(missileRequestSyncMessage))
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile")
         } else {
            val missile: EntityMissile = var10000 as EntityMissile
            val var4: IMessage
            if (var10000 as EntityMissile.getTileCD()
                  != null
               && var10000 as EntityMissile.getTileLauncher()
                  != null) {
               val var5: MissileLaunchedMessage = MissileLaunchedMessage
               val var10002: TileLauncherBase = missile.getTileLauncher()
               if (var10002 == null) {
                  Intrinsics.throwNpe()
               }

               val var10003: Int = missile.getMissileID()
               val var10004: Int = missile.func_145782_y()
               val var10005: Int = missile.getCell()
               val var10006: LaunchableMissileType = missile.getMissileType()
               if (var10006 == null) {
                  Intrinsics.throwNpe()
               }

               var5./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, var10006, null)
               var4 = var5
            } else {
               var4 = null
            }

            return var4
         }
      }
   }
}
