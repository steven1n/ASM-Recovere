# 精读材料: ActsModeSet
> 源文件: asm/network/other/ActsModeSet.kt  总行数: 54

## 类声明
```
public class ActsModeSet : TileEntityMessage {
private final lateinit var mode: ActsMode
@JvmStatic
public ActsModeSet.Companion Companion = ActsModeSet.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: ActsModeSet, ctx: MessageContext): IMessage? {`  (行 36-51, 16行)
```kotlin
      public open fun onMessage(message: ActsModeSet, ctx: MessageContext): IMessage? {
         val tile: TileEntity = ActsModeSet.access$getTileEntity(message, ctx)
         if (tile is TileUYK43_ACTS) {
            when (ActsModeSet$Companion$WhenMappings.$EnumSwitchMapping$0[ActsModeSet.access$getMode$p(message).ordinal()]) {
               1 -> ActsManager.INSTANCE.stopActs(tile as TileUYK43_ACTS)
               2 -> ActsManager.INSTANCE.startActs(tile as TileUYK43_ACTS)
               else -> {}
            }
         }

         if (ctx.side === Side.SERVER) {
            PacketHandlerASM.sendPacketAll(message)
         }

         return null
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public ActsModeSet.Companion Companion = ActsModeSet.Companion(null);` (行19)
- `protected override fun read(buf: ByteBuf) {` (行25)
- `public constructor(tileACTS: TileUYK43_ACTS, mode: ActsMode) : Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS") {` (行29)
