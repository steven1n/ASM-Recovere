# 精读材料: OperatingModeMessage
> 源文件: asm/network/tileSync/OperatingModeMessage.kt  总行数: 62

## 类声明
```
public class OperatingModeMessage : TileEntityMessage {
public final var operatingMode: OperatingMode = OperatingMode.Manual
internal set

@JvmStatic
public OperatingModeMessage.Companion Companion = OperatingModeMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: OperatingModeMessage, ctx: MessageContext): IMessage? {`  (行 38-59, 22行)
```kotlin
      public open fun onMessage(message: OperatingModeMessage, ctx: MessageContext): IMessage? {
         var var10000: TileEntity = OperatingModeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         val tileCD: TileUYK43_CD = var10000 as TileUYK43_CD
         if (var10000 as TileUYK43_CD != null) {
            tileCD.setOperatingMode(message.getOperatingMode())
         }

         if (tileCD != null) {
            tileCD.setUpdateLI(true)
         }

         val var4: Side = ctx.side
         if (var4.isServer()) {
            PacketHandlerASM.sendPacketAll(message)
         }

         return null
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public OperatingModeMessage.Companion Companion = OperatingModeMessage.Companion(null);` (行20)
- `protected override fun read(buf: ByteBuf) {` (行26)
- `public constructor(tileCD: TileUYK43_CD, operatingMode: OperatingMode) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {` (行30)
