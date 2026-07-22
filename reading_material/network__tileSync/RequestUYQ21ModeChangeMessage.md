# 精读材料: RequestUYQ21ModeChangeMessage
> 源文件: asm/network/tileSync/RequestUYQ21ModeChangeMessage.kt  总行数: 58

## 类声明
```
public class RequestUYQ21ModeChangeMessage : TileEntityMessage {
private final lateinit var mode: UYQ21Mode
@JvmStatic
public RequestUYQ21ModeChangeMessage.Companion Companion = RequestUYQ21ModeChangeMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RequestUYQ21ModeChangeMessage, ctx: MessageContext): IMessage? {`  (行 40-55, 16行)
```kotlin
      public open fun onMessage(message: RequestUYQ21ModeChangeMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYQ21 = RequestUYQ21ModeChangeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYQ21) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setMode(RequestUYQ21ModeChangeMessage.access$getMode$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestUYQ21ModeChangeMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestUYQ21ModeChangeMessage.access$getPos$p(message)).append(" is not UYQ21").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public RequestUYQ21ModeChangeMessage.Companion Companion = RequestUYQ21ModeChangeMessage.Companion(null);` (行18)
- `protected override fun read(buf: ByteBuf) {` (行24)
- `public constructor(tileEntity: TileUYQ21, mode: UYQ21Mode) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行33)
