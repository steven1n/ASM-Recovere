package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.block.DemoEntity
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.util.Random
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraft.tileentity.TileEntity

public class RequestSpawnDemoEntity : TileEntityMessage {
   private final var flagSpawn: Boolean by Delegates.INSTANCE.notNull()
      private final get() {
         return this.flagSpawn$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Boolean.booleanValue()
      }

      private final set(<set-?>) {
         this.flagSpawn$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(var1))
      }


   @JvmStatic
   public RequestSpawnDemoEntity.Companion Companion = RequestSpawnDemoEntity.Companion(null);

   protected override fun read(buf: ByteBuf) {
      this.flagSpawn = buf.readBoolean()
   }

   protected override fun write(buf: ByteBuf) {
      buf.writeBoolean(this.flagSpawn)
   }

   public constructor(tileACTS: TileUYK43_ACTS, flagSpawn: Boolean) : Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS") {
      super(tileACTS)
      this.flagSpawn$delegate = Delegates.INSTANCE.notNull()
      this.flagSpawn = flagSpawn
   }

   public companion object : IMessageHandler<RequestSpawnDemoEntity, IMessage> {
      public open fun onMessage(message: RequestSpawnDemoEntity, ctx: MessageContext): IMessage? {
         val tileACTS: TileEntity = RequestSpawnDemoEntity.access$getTileEntity(message, ctx)
         var var10000: TileEntity = tileACTS
         if (tileACTS !is TileUYK43_ACTS) {
            var10000 = null
         }

         val actsWorld: ActsWorld = if (var10000 as TileUYK43_ACTS != null)
            var10000 as TileUYK43_ACTS.getActiveActsWorld()
            else
            null
            if (actsWorld != null) {
            if (RequestSpawnDemoEntity.access$getFlagSpawn$p(message)) {
               Random()
               actsWorld.func_72838_d(DemoEntity(actsWorld, 10000.0, 5000.0, 10000.0))
            } else {
               DemoEntity.Companion.removeAllDemoEntities(KotlinUtil.getVec(actsWorld.getTileACTS()))
            }
         }

         return null
      }
   }
}
