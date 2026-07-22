# 精读材料: GunMessage
> 源文件: asm/network/tileSync/GunMessage.kt  总行数: 40

## 类声明
```
public class GunMessage : TileEntityMessage {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `protected override fun write(buf: ByteBuf) {` (行16)
- `protected override fun read(buf: ByteBuf) {` (行19)
- `public constructor(gun: IGun) : Intrinsics.checkParameterIsNotNull(gun, "gun") {` (行22)
- `public open fun onMessage(message: GunMessage, ctx: MessageContext): IMessage? {` (行27)
