package com.gitlab.minecraft_defense_force.asm.network.tileSync

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.gui.LSDEntityRadarGui
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import java.io.ByteArrayInputStream
import java.io.Closeable
import java.io.DataInput
import java.io.DataInputStream
import java.io.DataOutput
import java.io.DataOutputStream
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiScreen

public class LSDGuiOperationMessage : IMessage {
   private final lateinit var op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDGuiOperationMessage.Operation
   @JvmStatic
   public LSDGuiOperationMessage.Companion Companion = LSDGuiOperationMessage.Companion(null);

   public open fun toBytes(buf: ByteBuf) {
      this.op.write(buf)
   }

   public open fun fromBytes(buf: ByteBuf) {
      this.op = LSDGuiOperationMessage.Operation.Companion.read(buf)
   }

   private constructor(op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDGuiOperationMessage.Operation)  {
      this.op = op
   }

   public companion object : IMessageHandler<LSDGuiOperationMessage, IMessage> {
      public open fun onMessage(message: LSDGuiOperationMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("received LSD GUI operation: ").append(LSDGuiOperationMessage.access$getOp$p(message).getClass().getSimpleName()).toString())
         LSDGuiOperationMessage.access$getOp$p(message).run()
         return null
      }

      public fun recordedDataNames(names: List<String>): LSDGuiOperationMessage {
         return LSDGuiOperationMessage(LSDGuiOperationMessage.Operation.RecordedDataNames(names), null)
      }

      public fun toastMaximumRecordingTimeHasReached(): LSDGuiOperationMessage {
         return LSDGuiOperationMessage(LSDGuiOperationMessage.Operation.ToastMaximumRecordingTimeHasReached.INSTANCE, null)
      }

      public fun toastEndOfRecordHasReached(): LSDGuiOperationMessage {
         return LSDGuiOperationMessage(LSDGuiOperationMessage.Operation.ToastEndOfRecordHasReached.INSTANCE, null)
      }
   }

   private sealed class Operation private constructor() {
      @JvmStatic
      public LSDGuiOperationMessage.Operation.Companion Companion = LSDGuiOperationMessage.Operation.Companion(null);

      public abstract fun write(buf: ByteBuf) {
      }

      public abstract fun run() {
      }

      public companion object {
         public fun read(buf: ByteBuf): com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDGuiOperationMessage.Operation {
var var10000: LSDGuiOperationMessage.Operation
            when (buf.readByte()) {
               0 -> var10000 = LSDGuiOperationMessage.Operation.RecordedDataNames(buf)
               1 -> var10000 = LSDGuiOperationMessage.Operation.ToastMaximumRecordingTimeHasReached.INSTANCE
               2 -> var10000 = LSDGuiOperationMessage.Operation.ToastEndOfRecordHasReached.INSTANCE
               else -> throw IllegalStateException(
                     "unsupported operation tag".toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
      }

      public class RecordedDataNames(names: List<String>) : LSDGuiOperationMessage.Operation {
         public final val names: List<String>

         public override fun write(buf: ByteBuf) {
            buf.writeByte(0)
            val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
            var var4: java.lang.Throwable = null as java.lang.Throwable

            try {
               val `$this$writeList$iv`: DataOutput = var2 as DataOutputStream
               val `list$iv`: java.util.List = this.names
               val `$this$writeCollection$iv$iv`: DataOutput = `$this$writeList$iv`
               `$this$writeList$iv`.writeInt(this.names.size())
               val var12: java.util.Iterator = `list$iv`.iterator()

               while (var12.hasNext()) {
                  `$this$writeCollection$iv$iv`.writeUTF(var12.next() as java.lang.String)
               }
            } catch (var19: java.lang.Throwable) {
               var4 = var19
               throw var19
            } finally {
               CloseableKt.closeFinally(var2, var4)
            }
         }

         public override fun run() {
            var var10000: GuiScreen = Minecraft.func_71410_x()
               .field_71462_r
            if (var10000 !is LSDEntityRadarGui) {
               var10000 = null
            }

            val var1: LSDEntityRadarGui = var10000 as LSDEntityRadarGui
            if (var10000 as LSDEntityRadarGui != null) {
               var1.onRecordedDataNames(this.names)
            }
         }

         init {
            Intrinsics.checkParameterIsNotNull(names, "names")
            super(null)
            this.names = names
         }

         public constructor(buf: ByteBuf) : Intrinsics.checkParameterIsNotNull(buf, "buf") {
            val var10001: ByteArray = buf.readBytes(buf.readableBytes()).array()
            Intrinsics.checkExpressionValueIsNotNull(var10001, "buf.readBytes(buf.readableBytes()).array()")
            val var28: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10001), 0, 1, null))
            var var4: java.lang.Throwable = null as java.lang.Throwable

            var var30: java.util.List
            try {
               val `$this$readCollectionTo$iv$iv`: DataInput = var28 as DataInputStream
               val `collection$iv$iv`: java.util.Collection = ArrayList()
               val `size$iv$iv`: Int = `$this$readCollectionTo$iv$iv`.readInt()
               var var31: Int = 0

               for (var15 in `size$iv$iv`..var31) {
                  `collection$iv$iv`.add(`$this$readCollectionTo$iv$iv`.readUTF())
               }

               var30 = `collection$iv$iv` as java.util.List
            } catch (var26: java.lang.Throwable) {
               var4 = var26
               throw var26
            } finally {
               CloseableKt.closeFinally(var28, var4)
            }

            this(var30)
         }
      }

      public object ToastEndOfRecordHasReached : LSDGuiOperationMessage.Operation() {
         @JvmStatic
         public LSDGuiOperationMessage.Operation.ToastEndOfRecordHasReached INSTANCE = LSDGuiOperationMessage.Operation.ToastEndOfRecordHasReached();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(2)
         }

         public override fun run() {
            ToastAlert.INSTANCE.addToast(TemplateToasts.ToastEndOfRecordHasReached)
         }
      }

      public object ToastMaximumRecordingTimeHasReached : LSDGuiOperationMessage.Operation() {
         public override fun write(buf: ByteBuf) {
            buf.writeByte(1)
         }

         public override fun run() {
            ToastAlert.INSTANCE.addToast(TemplateToasts.ToastMaximumRecordingTimeHasReached)
         }
      }
   }
}
