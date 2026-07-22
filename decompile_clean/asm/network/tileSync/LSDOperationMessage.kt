package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.radar.lsd.TileLSD
import cpw.mods.fml.common.network.ByteBufUtils
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass

public class LSDOperationMessage : TileEntityMessage {
   private final lateinit var op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation
   @JvmStatic
   public LSDOperationMessage.Companion Companion = LSDOperationMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      this.op.write(buf)
   }

   protected override fun read(buf: ByteBuf) {
      this.op = LSDOperationMessage.Operation.Companion.read(buf)
   }

   private constructor(lsd: TileLSD, op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation) : super(lsd) {
      this.op = op
   }

   public companion object : IMessageHandler<LSDOperationMessage, IMessage> {
      public open fun onMessage(message: LSDOperationMessage, ctx: MessageContext): IMessage? {
         var var10000: TileLSD = LSDOperationMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLSD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            Logger.info(StringBuilder().append("received LSD operation: ").append(LSDOperationMessage.access$getOp$p(message).getClass().getSimpleName()).toString())
            LSDOperationMessage.access$getOp$p(message).run(var10000)
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(LSDOperationMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(LSDOperationMessage.access$getPos$p(message)).append(" is not TileLSD").toString()).toString())
            return null as IMessage
         }
      }

      public fun pause(lsd: TileLSD): LSDOperationMessage {
         return LSDOperationMessage(lsd, LSDOperationMessage.Operation.Pause.INSTANCE, null)
      }

      public fun restart(lsd: TileLSD): LSDOperationMessage {
         return LSDOperationMessage(lsd, LSDOperationMessage.Operation.Restart.INSTANCE, null)
      }

      public fun speed(lsd: TileLSD, speed: Int): LSDOperationMessage {
         return LSDOperationMessage(lsd, LSDOperationMessage.Operation.Speed(speed), null)
      }

      public fun showRadarOnly(tile: TileLSD): LSDOperationMessage {
         return LSDOperationMessage(tile, LSDOperationMessage.Operation.OpenShowRadarOnly.INSTANCE, null)
      }

      public fun recordingRadar(tile: TileLSD): LSDOperationMessage {
         return LSDOperationMessage(tile, LSDOperationMessage.Operation.OpenRecordingRadar.INSTANCE, null)
      }

      public fun recordedRadar(tile: TileLSD, name: String): LSDOperationMessage {
         return LSDOperationMessage(tile, LSDOperationMessage.Operation.OpenRecordedRadar(name), null)
      }

      public fun showRecordedDataNames(tile: TileLSD): LSDOperationMessage {
         return LSDOperationMessage(tile, LSDOperationMessage.Operation.ShowRecordedDataNames.INSTANCE, null)
      }
   }

   private sealed class Operation private constructor() {
      @JvmStatic
      public LSDOperationMessage.Operation.Companion Companion = LSDOperationMessage.Operation.Companion(null);

      public abstract fun write(buf: ByteBuf) {
      }

      public abstract fun run(lsd: TileLSD) {
      }

      public companion object {
         public fun read(buf: ByteBuf): com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation {
var var10000: LSDOperationMessage.Operation
            when (buf.readByte()) {
               0 -> var10000 = LSDOperationMessage.Operation.Pause.INSTANCE
               1 -> var10000 = LSDOperationMessage.Operation.Restart.INSTANCE
               2 -> var10000 = LSDOperationMessage.Operation.Speed(buf.readInt())
               3 -> var10000 = LSDOperationMessage.Operation.OpenShowRadarOnly.INSTANCE
               4 -> var10000 = LSDOperationMessage.Operation.OpenRecordingRadar.INSTANCE
               5 -> {
                  val var10: java.lang.String = ByteBufUtils.readUTF8String(buf)
                  var10000 = LSDOperationMessage.Operation.OpenRecordedRadar(var10)
               }
               6 -> var10000 = LSDOperationMessage.Operation.ShowRecordedDataNames.INSTANCE
               else -> throw IllegalStateException(
                     "unsupported operation tag".toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
      }

      public class OpenRecordedRadar(name: String) : LSDOperationMessage.Operation {
         public final val name: String

         public override fun write(buf: ByteBuf) {
            buf.writeByte(5)
            ByteBufUtils.writeUTF8String(buf, this.name)
         }

         public override fun run(lsd: TileLSD) {
            lsd.recordedRadar(this.name)
         }

         init {
            Intrinsics.checkParameterIsNotNull(name, "name")
            super(null)
            this.name = name
         }
      }

      public object OpenRecordingRadar : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.OpenRecordingRadar INSTANCE = LSDOperationMessage.Operation.OpenRecordingRadar();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(4)
         }

         public override fun run(lsd: TileLSD) {
            lsd.recordingRadar()
         }
      }

      public object OpenShowRadarOnly : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.OpenShowRadarOnly INSTANCE = LSDOperationMessage.Operation.OpenShowRadarOnly();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(3)
         }

         public override fun run(lsd: TileLSD) {
            lsd.showRadarOnly()
         }
      }

      public object Pause : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.Pause INSTANCE = LSDOperationMessage.Operation.Pause();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(0)
         }

         public override fun run(lsd: TileLSD) {
            lsd.pause()
         }
      }

      public object Restart : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.Restart INSTANCE = LSDOperationMessage.Operation.Restart();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(1)
         }

         public override fun run(lsd: TileLSD) {
            lsd.restart()
         }
      }

      public object ShowRecordedDataNames : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.ShowRecordedDataNames INSTANCE = LSDOperationMessage.Operation.ShowRecordedDataNames();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(6)
         }

         public override fun run(lsd: TileLSD) {
            lsd.showRecordedDataNames()
         }
      }

      public class Speed(speed: Int) : LSDOperationMessage.Operation() {
         public final val speed: Int

         public override fun write(buf: ByteBuf) {
            buf.writeByte(2)
            buf.writeInt(this.speed)
         }

         public override fun run(lsd: TileLSD) {
            lsd.playingSpeed(this.speed)
         }

         init {
            this.speed = speed
         }
      }
   }
}
