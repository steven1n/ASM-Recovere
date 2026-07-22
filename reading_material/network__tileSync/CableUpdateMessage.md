# 精读材料: CableUpdateMessage
> 源文件: asm/network/tileSync/CableUpdateMessage.kt  总行数: 24

## 类声明
```
public class CableUpdateMessage : IMessage {
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public open fun fromBytes(buf: ByteBuf) {` (行11)
- `public open fun toBytes(buf: ByteBuf) {` (行14)
- `public open fun onMessage(message: CableUpdateMessage, ctx: MessageContext): IMessage? {` (行18)
