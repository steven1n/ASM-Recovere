# 精读材料: AngPitchYawMessage
> 源文件: asm/network/tileSync/AngPitchYawMessage.kt  总行数: 84

## 类声明
```
public class AngPitchYawMessage : TileEntityMessage {
private final var pitch: Double by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: AngPitchYawMessage, ctx: MessageContext): IMessage? {`  (行 59-81, 23行)
```kotlin
      public open fun onMessage(message: AngPitchYawMessage, ctx: MessageContext): IMessage? {
         if (!ModAegisSystem.Companion.getProxy().getTheWorld().func_72938_d(AngPitchYawMessage.access$getPos$p(message)
                  .x, AngPitchYawMessage.access$getPos$p(message)
                  .z)
            .field_76636_d) {
            return null
         } else {
            var var10000: RotateModelTile2 = AngPitchYawMessage.access$getTileEntity(message, ctx)
            if (var10000 !is RotateModelTile2) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               var10000.setAngPitchYaw(AngPitchYawMessage.access$getPitch$p(message), AngPitchYawMessage.access$getYaw$p(message))
               return null
            } else {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AngPitchYawMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(AngPitchYawMessage.access$getPos$p(message)).append(" is not RotateModelTile2").toString()).toString())
               return null as IMessage
            }
         }
      }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `private final var pitch: Double by Delegates.INSTANCE.notNull()` (行20)
- `private final set(<set-?>) {` (行25)
- `private final var yaw: Double by Delegates.INSTANCE.notNull()` (行30)
- `private final set(<set-?>) {` (行35)
- `protected override fun write(buf: ByteBuf) {` (行40)
- `protected override fun read(buf: ByteBuf) {` (行45)
- `public constructor(tileEntity: RotateModelTile2, pitch: Double, yaw: Double) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行50)
