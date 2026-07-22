# 精读材料: ClearRadarDataMessage
> 源文件: asm/network/radar/ClearRadarDataMessage.kt  总行数: 62

## 类声明
```
public class ClearRadarDataMessage : TileEntityMessage {
@JvmStatic
public ClearRadarDataMessage.Companion Companion = ClearRadarDataMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: ClearRadarDataMessage, ctx: MessageContext): IMessage? {`  (行 32-59, 28行)
```kotlin
      public open fun onMessage(message: ClearRadarDataMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43_CD = ctx.getServerHandler()
               .field_147369_b
               .field_70170_p.func_147438_o(ClearRadarDataMessage.access$getPos$p(message)
               .x, ClearRadarDataMessage.access$getPos$p(message)
               .y, ClearRadarDataMessage.access$getPos$p(message)
               .z)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 == null) {
            val var8: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(ClearRadarDataMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(ClearRadarDataMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         } else {
            val era: ServerEntityRadarAccess = var10000.getErAccess()
            era.clearNowRadarData()
            val `$i$f$packetErrorLog`: java.util.Iterator = era.getShareRequestedEDP().iterator()

            while (`$i$f$packetErrorLog`.hasNext()) {
               era.sendRadarDataNewMessageTo(`$i$f$packetErrorLog`.next() as EntityPlayerMP)
            }

            return null
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public ClearRadarDataMessage.Companion Companion = ClearRadarDataMessage.Companion(null);` (行19)
- `protected override fun read(buf: ByteBuf) {` (行24)
- `public constructor(tileUYK43Cd: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileUYK43Cd, "tileUYK43Cd") {` (行27)
