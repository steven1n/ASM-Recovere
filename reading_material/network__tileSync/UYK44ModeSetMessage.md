# 精读材料: UYK44ModeSetMessage
> 源文件: asm/network/tileSync/UYK44ModeSetMessage.kt  总行数: 58

## 类声明
```
public class UYK44ModeSetMessage : TileEntityMessage {
private final lateinit var newmode: UYK44Type

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: UYK44ModeSetMessage, ctx: MessageContext): IMessage? {`  (行 36-55, 20行)
```kotlin
      public open fun onMessage(message: UYK44ModeSetMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK44 = UYK44ModeSetMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK44) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            if (ctx.side === Side.SERVER) {
               KotlinUtilKt.sendPacketPlayersLoadingTheBlock(PacketHandlerASM.INSTANCE, message, var10000)
            }

            var10000.setMode(UYK44ModeSetMessage.access$getNewmode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(UYK44ModeSetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(UYK44ModeSetMessage.access$getPos$p(message)).append(" is not uyk44").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun write(buf: ByteBuf) {` (行21)
- `protected override fun read(buf: ByteBuf) {` (行25)
- `public constructor(tileUYK44: TileUYK44, newmode: UYK44Type) : Intrinsics.checkParameterIsNotNull(tileUYK44, "tileUYK44") {` (行29)
