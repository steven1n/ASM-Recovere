# 精读材料: ShowToastInternalError
> 源文件: asm/network/other/ShowToastInternalError.kt  总行数: 28

## 类声明
```
public class ShowToastInternalError : IMessage {
@JvmStatic
public ShowToastInternalError.Companion Companion = ShowToastInternalError.Companion(null);

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（3个，getter/setter/短方法，折叠）
- `public ShowToastInternalError.Companion Companion = ShowToastInternalError.Companion(null);` (行13)
- `public open fun toBytes(buf: ByteBuf) {` (行18)
- `public open fun onMessage(message: ShowToastInternalError, ctx: MessageContext): IMessage? {` (行22)
