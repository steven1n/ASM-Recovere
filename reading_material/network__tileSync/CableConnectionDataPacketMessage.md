# 精读材料: CableConnectionDataPacketMessage
> 源文件: asm/network/tileSync/CableConnectionDataPacketMessage.kt  总行数: 54

## 类声明
```
public class CableConnectionDataPacketMessage : IMessage {
public final lateinit var data: ByteArray
internal set

public final var packetId: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（6个，getter/setter/短方法，折叠）
- `public final var packetId: Int by Delegates.INSTANCE.notNull()` (行16)
- `public final set(<set-?>) {` (行21)
- `public CableConnectionDataPacketMessage.Handler Handler = CableConnectionDataPacketMessage.Handler(null);` (行27)
- `public open fun toBytes(buf: ByteBuf) {` (行35)
- `public constructor(packetId: Int, data: ByteArray) : Intrinsics.checkParameterIsNotNull(data, "data") {` (行40)
- `public open fun onMessage(message: CableConnectionDataPacketMessage, ctx: MessageContext): Nothing? {` (行48)
