# 精读材料: DebugGetInfoMessage
> 源文件: asm/network/other/DebugGetInfoMessage.kt  总行数: 57

## 类声明
```
public class DebugGetInfoMessage : TileEntityMessage {
@JvmStatic
public DebugGetInfoMessage.Handler Handler = DebugGetInfoMessage.Handler(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（5个，getter/setter/短方法，折叠）
- `public DebugGetInfoMessage.Handler Handler = DebugGetInfoMessage.Handler(null);` (行20)
- `protected override fun read(buf: ByteBuf) {` (行25)
- `public constructor(tileEntity: TileEntity) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行29)
- `public open fun onMessage(message: DebugGetInfoMessage, ctx: MessageContext): Nothing? {` (行34)
- `private final get() {` (行49)
