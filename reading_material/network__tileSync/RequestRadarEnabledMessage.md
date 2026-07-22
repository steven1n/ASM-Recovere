# 精读材料: RequestRadarEnabledMessage
> 源文件: asm/network/tileSync/RequestRadarEnabledMessage.kt  总行数: 50

## 类声明
```
public class RequestRadarEnabledMessage : TileEntityMessage {
@JvmStatic
public RequestRadarEnabledMessage.Companion Companion = RequestRadarEnabledMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RequestRadarEnabledMessage, ctx: MessageContext): IMessage? {`  (行 31-47, 17行)
```kotlin
      public open fun onMessage(message: RequestRadarEnabledMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            val tileEntity: TileEntity = RequestRadarEnabledMessage.access$getTileEntity(message, ctx)
            if (tileEntity !is TileUYK43_CD) {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestRadarEnabledMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestRadarEnabledMessage.access$getPos$p(message)).append(" is not TileCD").toString()).toString())
               return null as IMessage
            } else {
               return RadarEnabledMessage(
                  tileEntity as TileUYK43_CD,
                  tileEntity as TileUYK43_CD.getRadarEnabled()
               )
            }
         } else {
            return null
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public RequestRadarEnabledMessage.Companion Companion = RequestRadarEnabledMessage.Companion(null);` (行18)
- `protected override fun read(buf: ByteBuf) {` (行23)
- `public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {` (行26)
