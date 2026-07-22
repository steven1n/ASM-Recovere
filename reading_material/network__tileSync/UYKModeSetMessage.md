# 精读材料: UYKModeSetMessage
> 源文件: asm/network/tileSync/UYKModeSetMessage.kt  总行数: 70

## 类声明
```
public class UYKModeSetMessage : TileEntityMessage {
private final var mode: UYK43Type by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: UYKModeSetMessage, ctx: MessageContext): IMessage? {`  (行 48-67, 20行)
```kotlin
      public open fun onMessage(message: UYKModeSetMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43 = UYKModeSetMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            if (ctx.side === Side.SERVER) {
               KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, message, var10000)
            }

            var10000.setMode(UYKModeSetMessage.access$getMode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(UYKModeSetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(UYKModeSetMessage.access$getPos$p(message)).append(" is not uyk43").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var mode: UYK43Type by Delegates.INSTANCE.notNull()` (行22)
- `private final set(<set-?>) {` (行27)
- `protected override fun write(buf: ByteBuf) {` (行32)
- `protected override fun read(buf: ByteBuf) {` (行36)
- `public constructor(tileEntity: TileEntity, mode: UYK43Type) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行40)
