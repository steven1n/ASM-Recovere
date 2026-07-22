# 精读材料: RequestNBTDataMessage
> 源文件: asm/network/tileSync/RequestNBTDataMessage.kt  总行数: 41

## 类声明
```
public class RequestNBTDataMessage : TileEntityMessage {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `protected override fun write(buf: ByteBuf) {` (行16)
- `protected override fun read(buf: ByteBuf) {` (行19)
- `public constructor(tile: TileEntity) : Intrinsics.checkParameterIsNotNull(tile, "tile") {` (行22)
- `public open fun onMessage(message: RequestNBTDataMessage, ctx: MessageContext): IMessage? {` (行27)
