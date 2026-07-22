# 精读材料: SetLink11SettingMessage
> 源文件: asm/network/link11/SetLink11SettingMessage.kt  总行数: 88

## 类声明
```
public class SetLink11SettingMessage : TileEntityMessage {
private final lateinit var mode: Link11Mode

private final var number: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: SetLink11SettingMessage, ctx: MessageContext): IMessage? {`  (行 57-81, 25行)
```kotlin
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
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var number: Int by Delegates.INSTANCE.notNull()` (行24)
- `private final set(<set-?>) {` (行29)
- `protected override fun write(buf: ByteBuf) {` (行34)
- `protected override fun read(buf: ByteBuf) {` (行39)
- `public inline operator fun <T> invoke(link11Member: T, mode: Link11Mode, number: Int): SetLink11SettingMessage where T : ILink11Member, T : TileEntity {` (行83)
