# 精读材料: RPowerMessage
> 源文件: asm/network/tileSync/RPowerMessage.kt  总行数: 46

## 类声明
```
public class RPowerMessage : TileEntityMessage {
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RPowerMessage, ctx: MessageContext): IMessage? {`  (行 28-43, 16行)
```kotlin
      public open fun onMessage(message: RPowerMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            val tileEntity: TileEntity = RPowerMessage.access$getTileEntity(message, ctx)
            if (tileEntity !is IPower) {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RPowerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RPowerMessage.access$getPos$p(message)).append(" is not IPower").toString()).toString())
               return null as IMessage
            } else {
               return PowerMessage(
                  tileEntity as IPower, tileEntity as IPower.getPower()
               )
            }
         } else {
            return null
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `protected override fun write(buf: ByteBuf) {` (行17)
- `protected override fun read(buf: ByteBuf) {` (行20)
- `public constructor(power: IPower) : Intrinsics.checkParameterIsNotNull(power, "power") {` (行23)
