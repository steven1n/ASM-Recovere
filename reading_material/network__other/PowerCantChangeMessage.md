# 精读材料: PowerCantChangeMessage
> 源文件: asm/network/other/PowerCantChangeMessage.kt  总行数: 64

## 类声明
```
public class PowerCantChangeMessage : IMessage {
private final lateinit var powername: String
private final lateinit var reason: String
@JvmStatic
public PowerCantChangeMessage.Companion Companion = PowerCantChangeMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun toBytes(buf: ByteBuf) {`  (行 24-39, 16行)
```kotlin
   public open fun toBytes(buf: ByteBuf) {
      if (this.powername == null) {
         throw TypeCastException("null cannot be cast to non-null type java.lang.String")
      } else {
         var var10000: ByteArray = this.powername.getBytes(Charsets.UTF_8)
         buf.writeInt(var10000.length)
         buf.writeBytes(var10000)
         if (this.reason == null) {
            throw TypeCastException("null cannot be cast to non-null type java.lang.String")
         } else {
            var10000 = this.reason.getBytes(Charsets.UTF_8)
            buf.writeInt(var10000.length)
            buf.writeBytes(var10000)
         }
      }
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public PowerCantChangeMessage.Companion Companion = PowerCantChangeMessage.Companion(null);` (行15)
- `public constructor(powername: String) : Intrinsics.checkParameterIsNotNull(powername, "powername") {` (行41)
- `public constructor(powername: String, reason: String) : Intrinsics.checkParameterIsNotNull(powername, "powername") {` (行47)
- `public open fun onMessage(message: PowerCantChangeMessage, ctx: MessageContext): IMessage? {` (行55)
