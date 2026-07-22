package com.gitlab.minecraft_defense_force.asm.network

import com.gitlab.minecraft_defense_force.asm.acts.ActsWorld
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_ACTS
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3I
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.tileentity.TileEntity
import net.minecraft.world.IBlockAccess
import net.minecraft.world.World

public abstract class TileEntityMessage : IMessage {
   protected final lateinit var pos: Vec3I
      private set

   protected final var actsPos: Vec3I?
      private set

   public open fun toBytes(buf: ByteBuf) {
      UtilKt.writeVec3I(buf, this.pos)
      buf.writeBoolean(this.actsPos != null)
      if (this.actsPos != null) {
         if (this.actsPos == null) {
            Intrinsics.throwNpe()
         }

         UtilKt.writeVec3I(buf, this.actsPos)
      }

      this.write(buf)
   }

   protected abstract fun write(buf: ByteBuf) {
   }

   public open fun fromBytes(buf: ByteBuf) {
      this.pos = UtilKt.readVec3I(buf)
      if (buf.readBoolean()) {
         this.actsPos = UtilKt.readVec3I(buf)
      }

      this.read(buf)
   }

   protected abstract fun read(buf: ByteBuf) {
   }

   protected fun getWorld(ctx: MessageContext): World? {
      val var3: World
      if (this.actsPos != null) {
         val var10000: IBlockAccess = KotlinUtil.getCurrentWorld(ctx) as IBlockAccess
         if (this.actsPos == null) {
            Intrinsics.throwNpe()
         }

         var var2: TileEntity = KotlinUtil.getTileEntity(var10000, this.actsPos)
         if (var2 !is TileUYK43_ACTS) {
            var2 = null
         }

         var3 = if (var2 as TileUYK43_ACTS != null)
            var2 as TileUYK43_ACTS.getActiveActsWorld()
            else
            null
         } else {
         var3 = KotlinUtil.getCurrentWorld(ctx)
      }

      return var3
   }

   protected fun getTileEntity(ctx: MessageContext): TileEntity? {
      val var10000: World = this.getWorld(ctx)
      val var3: TileEntity
      if (var10000 != null) {
         val var2: IBlockAccess = var10000 as IBlockAccess
         var3 = KotlinUtil.getTileEntity(var2, this.pos)
      } else {
         var3 = null
      }

      return var3
   }

   open fun TileEntityMessage() {
   }

   open fun TileEntityMessage(tileEntity: TileEntity) {
      Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity")
      super()
      this.pos = vec
      if (tileEntity.func_145831_w() is ActsWorld) {
         val var10001: World = tileEntity.func_145831_w()
         if (var10001 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.acts.ActsWorld")
         }

         this.actsPos = vec
      }
   }
}
