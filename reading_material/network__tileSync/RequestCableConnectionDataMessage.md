# 精读材料: RequestCableConnectionDataMessage
> 源文件: asm/network/tileSync/RequestCableConnectionDataMessage.kt  总行数: 32

## 类声明
```
public class RequestCableConnectionDataMessage : IMessage {
@JvmStatic
public RequestCableConnectionDataMessage.Handler Handler = RequestCableConnectionDataMessage.Handler(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public RequestCableConnectionDataMessage.Handler Handler = RequestCableConnectionDataMessage.Handler(null);` (行13)
- `public open fun toBytes(buf: ByteBuf) {` (行18)
- `public open fun onMessage(message: RequestCableConnectionDataMessage, ctx: MessageContext): Nothing? {` (行23)
