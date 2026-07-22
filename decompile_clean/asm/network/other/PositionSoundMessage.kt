package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.DataInputStream
import java.io.DataOutputStream
import kotlin.jvm.internal.Intrinsics
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import net.minecraft.world.World

public class PositionSoundMessage : IMessage {
   private final lateinit var sound: String

   private final var x: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.x$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.x$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   private final var y: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.y$delegate.getValue(this, $$delegatedProperties[1]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.y$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(var1))
      }


   private final var z: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.z$delegate.getValue(this, $$delegatedProperties[2]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.z$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(var1))
      }


   public open fun fromBytes(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var11: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataInputStream = var11 as DataInputStream
         this.x = var11 as DataInputStream.readInt()
         this.y = it.readInt()
         this.z = it.readInt()
         val var10001: java.lang.String = it.readUTF()
         this.sound = var10001
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var11, var4)
      }
   }

   public open fun toBytes(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataOutputStream = var2 as DataOutputStream
         var2 as DataOutputStream.writeInt(this.x)
         it.writeInt(this.y)
         it.writeInt(this.z)
         it.writeUTF(this.sound)
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }

   public constructor(sound: String, x: Int, y: Int, z: Int) : Intrinsics.checkParameterIsNotNull(sound, "sound") {
      super()
      this.x$delegate = Delegates.INSTANCE.notNull()
      this.y$delegate = Delegates.INSTANCE.notNull()
      this.z$delegate = Delegates.INSTANCE.notNull()
      this.sound = sound
      this.x = x
      this.y = y
      this.z = z
   }

   public companion object : IMessageHandler<PositionSoundMessage, IMessage> {
      public open fun onMessage(message: PositionSoundMessage, ctx: MessageContext): IMessage? {
         if (!StringsKt.isBlank(PositionSoundMessage.access$getSound$p(message))) {
            Tool.INSTANCE.getClientWorld().func_72934_a(PositionSoundMessage.access$getSound$p(message), PositionSoundMessage.access$getX$p(message), PositionSoundMessage.access$getY$p(message), PositionSoundMessage.access$getZ$p(message))
         } else {
            Tool.INSTANCE.getClientWorld().func_72934_a(null, PositionSoundMessage.access$getX$p(message), PositionSoundMessage.access$getY$p(message), PositionSoundMessage.access$getZ$p(message))
         }

         return null
      }
   }
}
