# 精读材料: RequestSpawnDemoEntity
> 源文件: asm/network/other/RequestSpawnDemoEntity.kt  总行数: 71

## 类声明
```
public class RequestSpawnDemoEntity : TileEntityMessage {
private final var flagSpawn: Boolean by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: RequestSpawnDemoEntity, ctx: MessageContext): IMessage? {`  (行 47-68, 22行)
```kotlin
      public open fun onMessage(message: RequestSpawnDemoEntity, ctx: MessageContext): IMessage? {
         val tileACTS: TileEntity = RequestSpawnDemoEntity.access$getTileEntity(message, ctx)
         var var10000: TileEntity = tileACTS
         if (tileACTS !is TileUYK43_ACTS) {
            var10000 = null
         }

         val actsWorld: ActsWorld = if (var10000 as TileUYK43_ACTS != null)
            var10000 as TileUYK43_ACTS.getActiveActsWorld()
            else
            null
            if (actsWorld != null) {
            if (RequestSpawnDemoEntity.access$getFlagSpawn$p(message)) {
               Random()
               actsWorld.func_72838_d(DemoEntity(actsWorld, 10000.0, 5000.0, 10000.0))
            } else {
               DemoEntity.Companion.removeAllDemoEntities(KotlinUtil.getVec(actsWorld.getTileACTS()))
            }
         }

         return null
      }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var flagSpawn: Boolean by Delegates.INSTANCE.notNull()` (行19)
- `private final set(<set-?>) {` (行24)
- `public RequestSpawnDemoEntity.Companion Companion = RequestSpawnDemoEntity.Companion(null);` (行30)
- `protected override fun write(buf: ByteBuf) {` (行36)
- `public constructor(tileACTS: TileUYK43_ACTS, flagSpawn: Boolean) : Intrinsics.checkParameterIsNotNull(tileACTS, "tileACTS") {` (行40)
