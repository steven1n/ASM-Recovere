# 精读材料: ShowToastLIFireResult
> 源文件: asm/network/li/ShowToastLIFireResult.kt  总行数: 33

## 类声明
```
public class ShowToastLIFireResult(toast: TemplateToasts) : IMessage {
public final val toast: TemplateToasts

```

## 算法密集方法（1个，建议逐行精读）

### `public class ShowToastLIFireResult(toast: TemplateToasts) : IMessage {`  (行 11-32, 22行)
```kotlin
public class ShowToastLIFireResult(toast: TemplateToasts) : IMessage {
   public final val toast: TemplateToasts

   public open fun fromBytes(buf: ByteBuf) {
   }

   public open fun toBytes(buf: ByteBuf) {
   }

   init {
      Intrinsics.checkParameterIsNotNull(toast, "toast")
      super()
      this.toast = toast
   }

   public companion object : IMessageHandler<ShowToastLIFireResult, IMessage> {
      public open fun onMessage(message: ShowToastLIFireResult, ctx: MessageContext): IMessage? {
         ToastAlert.INSTANCE.addToast(message.getToast())
         return null
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
