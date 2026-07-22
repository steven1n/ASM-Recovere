# 精读材料: RadarEnabledMessage
> 源文件: asm/network/tileSync/RadarEnabledMessage.kt  总行数: 61

## 类声明
```
public class RadarEnabledMessage : TileEntityMessage {
private final var radarEnabled: Boolean by Delegates.INSTANCE.notNull()
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（6个，getter/setter/短方法，折叠）
- `private final var radarEnabled: Boolean by Delegates.INSTANCE.notNull()` (行18)
- `private final set(<set-?>) {` (行23)
- `public RadarEnabledMessage.Companion Companion = RadarEnabledMessage.Companion(null);` (行29)
- `protected override fun read(buf: ByteBuf) {` (行35)
- `public constructor(tileCD: TileUYK43_CD, radarEnabled: Boolean) : Intrinsics.checkParameterIsNotNull(tileCD, "tileCD") {` (行39)
- `public open fun onMessage(message: RadarEnabledMessage, ctx: MessageContext): IMessage? {` (行46)
