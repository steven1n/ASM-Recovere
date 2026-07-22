# 精读材料: SetASMDebug
> 源文件: asm/network/other/SetASMDebug.kt  总行数: 71

## 类声明
```
public class SetASMDebug : IMessage {
private final lateinit var asmDebugType: ASMDebugType
private final var authority: Boolean?
@JvmStatic
public SetASMDebug.Companion Companion = SetASMDebug.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public SetASMDebug.Companion Companion = SetASMDebug.Companion(null);`  (行 19-34, 16行)
```kotlin
   public SetASMDebug.Companion Companion = SetASMDebug.Companion(null);

   public open fun fromBytes(buf: ByteBuf) {
this.asmDebugType = ASMDebugType.Companion.getDebugTypeFromInt(buf.readInt())
var var10001: java.lang.Boolean
      when (buf.readByte()) {
         0 -> var10001 = null
         1 -> var10001 = Boolean.valueOf(true)
         2 -> var10001 = Boolean.valueOf(false)
         else -> throw IllegalArgumentException(
               StringBuilder().append("SetASMDebug: buf ").append(buf).append(" isn't Supported!").toString()
            ) as java.lang.Throwable
      }

      this.authority = var10001
   }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public open fun toBytes(buf: ByteBuf) {` (行36)
- `public constructor(asmDebugType: ASMDebugType, authority: Boolean?) : Intrinsics.checkParameterIsNotNull(asmDebugType, "asmDebugType") {` (行48)
- `public open fun onMessage(message: SetASMDebug, ctx: MessageContext): IMessage? {` (行55)
