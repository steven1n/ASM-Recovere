# 精读材料: AddRequestTargetResultMessage
> 源文件: asm/network/other/AddRequestTargetResultMessage.kt  总行数: 89

## 类声明
```
public class AddRequestTargetResultMessage : IMessage {
private final lateinit var result: CDResult
private final lateinit var string: String
@JvmStatic
public AddRequestTargetResultMessage.Companion Companion = AddRequestTargetResultMessage.Companion(null);

```

## 算法密集方法（2个，建议逐行精读）

### `public open fun toBytes(buf: ByteBuf) {`  (行 31-45, 15行)
```kotlin
   public open fun toBytes(buf: ByteBuf) {
      buf.writeInt(this.result.ordinal())
      when (AddRequestTargetResultMessage$WhenMappings.$EnumSwitchMapping$3[this.result.ordinal()]) {
         1, 2 -> {
            if (this.string == null) {
               throw TypeCastException("null cannot be cast to non-null type java.lang.String")
            } else {
               val var10000: ByteArray = this.string.getBytes(Charsets.UTF_8)
               buf.writeInt(var10000.length)
               buf.writeBytes(var10000)
            }
         }
         else -> {}
      }
   }
```

### `public open fun onMessage(message: AddRequestTargetResultMessage, ctx: MessageContext): IMessage? {`  (行 68-86, 19行)
```kotlin
      public open fun onMessage(message: AddRequestTargetResultMessage, ctx: MessageContext): IMessage? {
         when (AddRequestTargetResultMessage$Companion$WhenMappings.$EnumSwitchMapping$0[AddRequestTargetResultMessage.access$getResult$p(message).ordinal()]) {
            1 -> ToastAlert.INSTANCE.addToast(ToastSelectedTargetEntity(
                     AddRequestTargetResultMessage.access$getString$p(message)
                  ))
            2 -> ToastAlert.INSTANCE.addToast(ToastSelectedTargetPos(
                     AddRequestTargetResultMessage.access$getString$p(message)
                  ))
            3 -> ToastAlert.INSTANCE.addToast(TemplateToasts.WCS_FULL)
            4 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastSelectedTargetEntityisCantHit)
            5 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastCantPredict)
            6 -> ToastAlert.INSTANCE.addToast(TemplateToasts.ToastPosNotSupported)
            7 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
            8 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
            else -> {}
         }

         return null
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public AddRequestTargetResultMessage.Companion Companion = AddRequestTargetResultMessage.Companion(null);` (行18)
- `public constructor(result: CDResult) : Intrinsics.checkParameterIsNotNull(result, "result") {` (行47)
- `public constructor(result: CDResult, string: String) : Intrinsics.checkParameterIsNotNull(result, "result") {` (行56)
