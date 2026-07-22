# 精读材料: MSetSeat
> 源文件: asm/network/tileSync/MSetSeat.kt  总行数: 96

## 类声明
```
public class MSetSeat : TileEntityMessage {
private final var seatId: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: MSetSeat, ctx: MessageContext): IMessage? {`  (行 64-93, 30行)
```kotlin
      public open fun onMessage(message: MSetSeat, ctx: MessageContext): IMessage? {
         val world: World = ModAegisSystem.Companion.getProxy().getTheWorld()
         val tileEntity: TileEntity = MSetSeat.access$getTileEntity(message, ctx)
         if (tileEntity !is ISeat) {
            val var9: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MSetSeat.class).getSimpleName()).append(": ").append(StringBuilder().append(MSetSeat.access$getPos$p(message)).append(" is not ISeat").toString()).toString())
            return null as IMessage
         } else {
            var var10000: EntitySeat = world.func_73045_a(MSetSeat.access$getSeatEntityID$p(message))
            if (var10000 !is EntitySeat) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               if (MSetSeat.access$getSeatId$p(message)
                  == -1) {
                  tileEntity as ISeat.setSeat(var10000)
               } else {
                  tileEntity as ISeat.setSeat(MSetSeat.access$getSeatId$p(message), var10000)
               }

               return null
            } else {
               val `$this$packetErrorLog$iv`: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MSetSeat.class).getSimpleName()).append(": ").append(StringBuilder().append("entity#").append(MSetSeat.access$getSeatEntityID$p(message)).append(" is not EntitySeat").toString()).toString())
               return null as IMessage
            }
         }
      }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `private final var seatId: Int by Delegates.INSTANCE.notNull()` (行22)
- `private final set(<set-?>) {` (行27)
- `private final var seatEntityID: Int by Delegates.INSTANCE.notNull()` (行32)
- `private final set(<set-?>) {` (行37)
- `public MSetSeat.Companion Companion = MSetSeat.Companion(null);` (行43)
- `protected override fun read(buf: ByteBuf) {` (行50)
- `public constructor(tile: ISeat, seatEID: Int) : Intrinsics.checkParameterIsNotNull(tile, "tile") {` (行55)
