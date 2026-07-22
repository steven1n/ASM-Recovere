# 精读材料: LaunchingMessage
> 源文件: asm/network/missile/LaunchingMessage.kt  总行数: 106

## 类声明
```
public class LaunchingMessage : TileEntityMessage {
private final var moduleNum: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（2个，建议逐行精读）

### `protected override fun read(buf: ByteBuf) {`  (行 59-73, 15行)
```kotlin
   protected override fun read(buf: ByteBuf) {
      this.moduleNum = buf.readInt()
      this.cell = buf.readInt()
      var var10001: LaunchableMissileType = MissileType.Companion.getType(buf.readInt())
      if (var10001 !is LaunchableMissileType) {
         var10001 = null
      }

      var10001 = var10001
      if (var10001 != null) {
         this.missileType = var10001
      } else {
         throw IllegalArgumentException("LaunchingMessage getMissileType() not LaunchableMissileType") as java.lang.Throwable
      }
   }
```

### `public open fun onMessage(message: LaunchingMessage, ctx: MessageContext): IMessage? {`  (行 88-103, 16行)
```kotlin
      public open fun onMessage(message: LaunchingMessage, ctx: MessageContext): IMessage? {
         var var10000: TileVLS = LaunchingMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileVLS) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.launch(LaunchingMessage.access$getModuleNum$p(message), LaunchingMessage.access$getCell$p(message), LaunchingMessage.access$getMissileType$p(message))
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(LaunchingMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(LaunchingMessage.access$getPos$p(message)).append(" is not TileVLS").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `private final var moduleNum: Int by Delegates.INSTANCE.notNull()` (行20)
- `private final set(<set-?>) {` (行25)
- `private final var cell: Int by Delegates.INSTANCE.notNull()` (行30)
- `private final set(<set-?>) {` (行35)
- `private final var missileType: LaunchableMissileType by Delegates.INSTANCE.notNull()` (行40)
- `private final set(<set-?>) {` (行45)
- `public LaunchingMessage.Companion Companion = LaunchingMessage.Companion(null);` (行51)
- `public constructor(tileV: TileVLS, module: Module, cell: Int, missileType: LaunchableMissileType) : Intrinsics.checkParameterIsNotNull(tileV, "tileV") {` (行75)
