package com.gitlab.minecraft_defense_force.asm.network.link11

import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.datalink.ILink11Member
import com.gitlab.minecraft_defense_force.asm.network.KotlinUtilKt
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.TileEntityMessage
import com.gitlab.minecraft_defense_force.asm.toolStruct.Link11Mode
import cpw.mods.fml.common.network.simpleimpl.IMessage
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler
import cpw.mods.fml.common.network.simpleimpl.MessageContext
import cpw.mods.fml.relauncher.Side
import io.netty.buffer.ByteBuf
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.properties.Delegates
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import net.minecraft.tileentity.TileEntity

public class SetLink11SettingMessage : TileEntityMessage {
   private final lateinit var mode: Link11Mode

   private final var number: Int by Delegates.INSTANCE.notNull()
      private final get() {
         return this.number$delegate.getValue(this, $$delegatedProperties[0]) as java.lang.Number.intValue()
      }

      private final set(<set-?>) {
         this.number$delegate.setValue(this, $$delegatedProperties[0], Integer.valueOf(var1))
      }


   protected override fun write(buf: ByteBuf) {
      buf.writeInt(this.mode.ordinal())
      buf.writeInt(this.number)
   }

   protected override fun read(buf: ByteBuf) {
      this.mode = Link11Mode.values()[buf.readInt()]
      this.number = buf.readInt()
   }

   @Deprecated(message = "", level = DeprecationLevel.ERROR)
   @PublishedApi
   internal constructor(link11Member: ILink11Member, mode: Link11Mode, number: Int, dummy: Int) : Intrinsics.checkParameterIsNotNull(
         link11Member, "link11Member"
      ) {
      Intrinsics.checkParameterIsNotNull(mode, "mode")
      super(link11Member as TileEntity)
      this.number$delegate = Delegates.INSTANCE.notNull()
      this.mode = mode
      this.number = number
   }

   public companion object : IMessageHandler<SetLink11SettingMessage, IMessage> {
      public open fun onMessage(message: SetLink11SettingMessage, ctx: MessageContext): IMessage? {
         val link11Member: TileEntity = SetLink11SettingMessage.access$getTileEntity(message, ctx)
         if (link11Member !is ILink11Member) {
            val var8: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(SetLink11SettingMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(SetLink11SettingMessage.access$getPos$p(message)).append(" is not ILink11Member").toString()).toString())
            return null as IMessage
         } else {
            if (ctx.side === Side.SERVER) {
               if (DefaultImpls.setLink11SettingWithChannelProcess$default(link11Member as ILink11Member, SetLink11SettingMessage.access$getMode$p(message), SetLink11SettingMessage.access$getNumber$p(message), ctx.getServerHandler()
                     .field_147369_b, false, 8, null)) {
                  KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, SetLink11SettingMessage(
                        link11Member as ILink11Member,
                        link11Member as ILink11Member.getLink11mode(),
                        link11Member as ILink11Member.getLink11ChannelNum(),
                        -1
                     ), link11Member)
               }
            } else {
               link11Member as ILink11Member.setLink11SettingForcibly(SetLink11SettingMessage.access$getMode$p(message), SetLink11SettingMessage.access$getNumber$p(message))
            }

            link11Member.func_70296_d()
            return null
         }
      }

      public inline operator fun <T> invoke(link11Member: T, mode: Link11Mode, number: Int): SetLink11SettingMessage where T : ILink11Member, T : TileEntity {
         return SetLink11SettingMessage(link11Member as ILink11Member, mode, number, 1)
      }
   }
}
