package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import cpw.mods.fml.common.network.ByteBufUtils
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.tileentity.TileEntity

public class NBTDataMessage : TileEntityMessage {
   private final var nbtTag: NBTTagCompound by Delegates.INSTANCE.notNull()
      private final get() {
         return this.nbtTag$delegate.getValue(this, $$delegatedProperties[0]) as NBTTagCompound
      }

      private final set(<set-?>) {
         this.nbtTag$delegate.setValue(this, $$delegatedProperties[0], var1)
      }


   protected override fun write(buf: ByteBuf) {
      ByteBufUtils.writeTag(buf, this.nbtTag)
   }

   protected override fun read(buf: ByteBuf) {
      val var10001: NBTTagCompound = ByteBufUtils.readTag(buf)
      this.nbtTag = var10001
   }

   public constructor(tile: TileEntity, nbt: NBTTagCompound) : Intrinsics.checkParameterIsNotNull(tile, "tile") {
      Intrinsics.checkParameterIsNotNull(nbt, "nbt")
      super(tile)
      this.nbtTag$delegate = Delegates.INSTANCE.notNull()
      this.nbtTag = nbt
   }

   public companion object : IMessageHandler<NBTDataMessage, IMessage> {
      public open fun onMessage(message: NBTDataMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = NBTDataMessage.access$getTileEntity(message, ctx)
         if (tileEntity != null) {
            tileEntity.func_145839_a(NBTDataMessage.access$getNbtTag$p(message))
         }

         return null
      }
   }
}
