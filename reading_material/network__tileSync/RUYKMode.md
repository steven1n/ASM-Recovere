# 精读材料: RUYKMode
> 源文件: asm/network/tileSync/RUYKMode.kt  总行数: 58

## 类声明
```
public class RUYKMode : TileEntityMessage {
@JvmStatic
public RUYKMode.Companion Companion = RUYKMode.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RUYKMode, ctx: MessageContext): IMessage? {`  (行 35-55, 21行)
```kotlin
      public open fun onMessage(message: RUYKMode, ctx: MessageContext): IMessage? {
         val tileUYK: TileEntity = RUYKMode.access$getTileEntity(message, ctx)
         val var10000: IMessage
         if (tileUYK is TileUYK43) {
            var10000 = UYKModeSetMessage(
               tileUYK,
               tileUYK as TileUYK43.getMode()
            )
         } else if (tileUYK is TileUYK44) {
            var10000 = UYK44ModeSetMessage(
               tileUYK as TileUYK44,
               tileUYK as TileUYK44.getMode()
            )
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RUYKMode.class).getSimpleName()).append(": ").append(StringBuilder().append(RUYKMode.access$getPos$p(message)).append(" is not TileUYK43 or TileUYK44").toString()).toString())
            var10000 = null as IMessage
         }

         return var10000
      }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public RUYKMode.Companion Companion = RUYKMode.Companion(null);` (行18)
- `protected override fun read(buf: ByteBuf) {` (行23)
- `public constructor(tileUYK43: TileUYK43) : Intrinsics.checkParameterIsNotNull(tileUYK43, "tileUYK43") {` (行26)
- `public constructor(tileUYK44: TileUYK44) : Intrinsics.checkParameterIsNotNull(tileUYK44, "tileUYK44") {` (行30)
