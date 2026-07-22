package com.gitlab.minecraft_defense_force.asm.network.other

import com.gitlab.minecraft_defense_force.asm.ASMDebug
import com.gitlab.minecraft_defense_force.asm.debug.ASMDebugType
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import net.minecraft.client.Minecraft
import net.minecraft.client.entity.EntityClientPlayerMP
import net.minecraft.util.ChatComponentText
import net.minecraft.util.IChatComponent

public class SetASMDebug : IMessage {
   private final lateinit var asmDebugType: ASMDebugType
   private final var authority: Boolean?
   @JvmStatic
   public SetASMDebug.Companion Companion = SetASMDebug.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
this.asmDebugType = ASMDebugType.Companion.getDebugTypeFromInt(buf.readInt())
var var10001: java.lang.Boolean
      when (buf.readByte()) {
         0 -> var10001 = null
         1 -> var10001 = Boolean.valueOf(true)
         2 -> var10001 = Boolean.valueOf(false)
         else -> throw IllegalArgumentException(
               StringBuilder().append("SetASMDebug: buf ").append(buf).append(" isn't Supported!").toString()
            ) as java.lang.Throwable
      }

      this.authority = var10001
   }

   public open fun toBytes(buf: ByteBuf) {
      buf.writeInt(this.asmDebugType.getDebugTypeId())
      val var2: java.lang.Boolean = this.authority
      if (this.authority == null) {
         buf.writeByte(0)
      } else if (Intrinsics.areEqual(this.authority, Boolean.valueOf(true))) {
         buf.writeByte(1)
      } else if (Intrinsics.areEqual(var2, Boolean.valueOf(false))) {
         buf.writeByte(2)
      }
   }

   public constructor(asmDebugType: ASMDebugType, authority: Boolean?) : Intrinsics.checkParameterIsNotNull(asmDebugType, "asmDebugType") {
      super()
      this.asmDebugType = asmDebugType
      this.authority = authority
   }

   public companion object : IMessageHandler<SetASMDebug, IMessage> {
      public open fun onMessage(message: SetASMDebug, ctx: MessageContext): IMessage? {
         val authority: java.lang.Boolean = SetASMDebug.access$getAuthority$p(message)
         if (authority != null) {
            ASMDebug.INSTANCE.setDebugEnabled(SetASMDebug.access$getAsmDebugType$p(message), authority.booleanValue())
         }

         Minecraft.func_71410_x().field_71439_g.func_145747_a(ChatComponentText(
               StringBuilder().append("C: ASMDebug ").append(SetASMDebug.access$getAsmDebugType$p(message)).append(" : ").append(if (ASMDebug.INSTANCE.getDebugEnabled(SetASMDebug.access$getAsmDebugType$p(message)))
                        "enable"
                        else
                        "disable").toString()
            ) as IChatComponent)
         return null
      }
   }
}
