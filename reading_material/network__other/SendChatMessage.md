# 精读材料: SendChatMessage
> 源文件: asm/network/other/SendChatMessage.kt  总行数: 37

## 类声明
```
public class SendChatMessage : IMessage {
private final lateinit var st: String
@JvmStatic
public SendChatMessage.Companion Companion = SendChatMessage.Companion(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（4个，getter/setter/短方法，折叠）
- `public SendChatMessage.Companion Companion = SendChatMessage.Companion(null);` (行14)
- `public open fun toBytes(buf: ByteBuf) {` (行21)
- `public constructor(st: String) : Intrinsics.checkParameterIsNotNull(st, "st") {` (行25)
- `public open fun onMessage(message: SendChatMessage, ctx: MessageContext): IMessage? {` (行31)
