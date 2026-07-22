# 精读材料: RequestLink11Setting
> 源文件: asm/network/link11/RequestLink11Setting.kt  总行数: 58

## 类声明
```
public class RequestLink11Setting : TileEntityMessage {
@JvmStatic
public RequestLink11Setting.Companion Companion = RequestLink11Setting.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RequestLink11Setting, ctx: MessageContext): IMessage? {`  (行 31-55, 25行)
```kotlin
      public open fun onMessage(message: RequestLink11Setting, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            var var10000: TileUYK43_CD = RequestLink11Setting.access$getTileEntity(message, ctx)
            if (var10000 !is TileUYK43_CD) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               val var8: SetLink11SettingMessage.Companion = SetLink11SettingMessage.Companion
               return SetLink11SettingMessage(
                  var10000 as ILink11Member,
                  var10000.getLink11mode(),
                  var10000.getLink11ChannelNum(),
                  1
               )
            } else {
               val `this_$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RequestLink11Setting.class).getSimpleName()).append(": ").append(StringBuilder().append(RequestLink11Setting.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
               return null as IMessage
            }
         } else {
            return null
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public RequestLink11Setting.Companion Companion = RequestLink11Setting.Companion(null);` (行18)
- `protected override fun read(buf: ByteBuf) {` (行23)
- `public constructor(tileCD: TileUYK43_CD) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {` (行26)
