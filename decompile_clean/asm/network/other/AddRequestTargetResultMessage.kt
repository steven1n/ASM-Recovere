package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.TemplateToasts
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastAlert
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastSelectedTargetEntity
import com.gitlab.minecraft_defense_force.asm.gui.toastAlert.ToastSelectedTargetPos
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.CDResult
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics

public class AddRequestTargetResultMessage : IMessage {
   private final lateinit var result: CDResult
   private final lateinit var string: String
   @JvmStatic
   public AddRequestTargetResultMessage.Companion Companion = AddRequestTargetResultMessage.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
      this.result = CDResult.values()[buf.readInt()]
      when (AddRequestTargetResultMessage$WhenMappings.$EnumSwitchMapping$2[this.result.ordinal()]) {
         1, 2 -> {
            val var10001: ByteArray = buf.readBytes(buf.readInt()).array()
            this.string = java.lang.String(var10001, Charsets.UTF_8)
         }
         else -> {}
      }
   }

   public open fun toBytes(buf: ByteBuf) {
      buf.writeInt(this.result.ordinal())
      when (AddRequestTargetResultMessage$WhenMappings.$EnumSwitchMapping$3[this.result.ordinal()]) {
         1, 2 -> {
            if (this.string == null) {
               throw TypeCastException("null cannot be cast to non-null type java.lang.String")
            } else {
               val var10000: ByteArray = this.string.getBytes(Charsets.UTF_8)
               buf.writeInt(var10000.length)
               buf.writeBytes(var10000)
            }
         }
         else -> {}
      }
   }

   public constructor(result: CDResult) : Intrinsics.checkParameterIsNotNull(result, "result") {
      super()
this.result = result
      when (AddRequestTargetResultMessage$WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
         1, 2 -> throw IllegalArgumentException("the result is a CDResult with string but call without string. arg: $result") as java.lang.Throwable
         else -> {}
      }
   }

   public constructor(result: CDResult, string: String) : Intrinsics.checkParameterIsNotNull(result, "result") {
      Intrinsics.checkParameterIsNotNull(string, "string")
super()
this.result = result
this.string = string
      when (AddRequestTargetResultMessage$WhenMappings.$EnumSwitchMapping$1[result.ordinal()]) {
         1, 2 -> return
         else -> throw IllegalArgumentException("the result is not a CDResult with string but with string. arg: $result") as java.lang.Throwable
      }
   }

   public companion object : IMessageHandler<AddRequestTargetResultMessage, IMessage> {
      public open fun onMessage(message: AddRequestTargetResultMessage, ctx: MessageContext): IMessage? {
         when (AddRequestTargetResultMessage$Companion$WhenMappings.$EnumSwitchMapping$0[AddRequestTargetResultMessage.access$getResult$p(message).ordinal()]) {
            1 -> ToastAlert.INSTANCE.addToast(ToastSelectedTargetEntity(
                     AddRequestTargetResultMessage.access$getString$p(message)
                  ))
            2 -> ToastAlert.INSTANCE.addToast(ToastSelectedTargetPos(
                     AddRequestTargetResultMessage.access$getString$p(message)
                  ))
            3 -> ToastAlert.INSTANCE.addToast(TemplateToasts.WCS_FULL)
            4 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastSelectedTargetEntityisCantHit)
            5 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastCantPredict)
            6 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastPosNotSupported)
            7 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
            8 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
            else -> {}
         }

         return null
      }
   }
}
