# 精读材料: RotateONOFFMessage
> 源文件: asm/network/tileSync/RotateONOFFMessage.kt  总行数: 69

## 类声明
```
public class RotateONOFFMessage : TileEntityMessage {
private final var onOff: Boolean by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RotateONOFFMessage, ctx: MessageContext): IMessage? {`  (行 45-66, 22行)
```kotlin
      public open fun onMessage(message: RotateONOFFMessage, ctx: MessageContext): IMessage? {
         if (ctx.side === Side.SERVER) {
            PacketHandlerASM.sendPacketAll(message)
         }

         var var10000: RotateModelTileBase = RotateONOFFMessage.access$getTileEntity(message, ctx)
         if (var10000 !is RotateModelTileBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setRotateONOFF(RotateONOFFMessage.access$getOnOff$p(message))
            var10000.func_145844_m()
            var10000.func_70296_d()
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RotateONOFFMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RotateONOFFMessage.access$getPos$p(message)).append(" is not RotateModelTileBase").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var onOff: Boolean by Delegates.INSTANCE.notNull()` (行20)
- `private final set(<set-?>) {` (行25)
- `protected override fun write(buf: ByteBuf) {` (行30)
- `protected override fun read(buf: ByteBuf) {` (行34)
- `public constructor(tileEntity: TileEntity, onOff: Boolean) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行38)
