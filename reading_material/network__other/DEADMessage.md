# 精读材料: DEADMessage
> 源文件: asm/network/other/DEADMessage.kt  总行数: 25

## 类声明
```
public class DEADMessage : IMessage {
@JvmStatic
public DEADMessage.Companion Companion = DEADMessage.Companion(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public DEADMessage.Companion Companion = DEADMessage.Companion(null);` (行11)
- `public open fun toBytes(buf: ByteBuf) {` (行16)
- `public open fun onMessage(message: DEADMessage, ctx: MessageContext): IMessage {` (行20)
