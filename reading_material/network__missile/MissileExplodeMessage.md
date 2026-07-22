# 精读材料: MissileExplodeMessage
> 源文件: asm/network/missile/MissileExplodeMessage.kt  总行数: 77

## 类声明
```
public class MissileExplodeMessage : TileEntityMessage {
private final var missileID: MissileId by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: MissileExplodeMessage, ctx: MessageContext): IMessage? {`  (行 58-74, 17行)
```kotlin
      public open fun onMessage(message: MissileExplodeMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("(cli)onMessage Receive : Explode Missile. MissileItem").append(MissileId.toString-impl(MissileExplodeMessage.access$getMissileID$p(message))).toString())
         var var10000: TileLauncherBase = MissileExplodeMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLauncherBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setCellMissileStatus(MissileExplodeMessage.access$getCell$p(message), CellMissileStatus.Explode)
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileExplodeMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(MissileExplodeMessage.access$getPos$p(message)).append(" is not TileLauncherBase").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `private final var missileID: MissileId by Delegates.INSTANCE.notNull()` (行20)
- `private final set(<set-?>) {` (行25)
- `private final var cell: Int by Delegates.INSTANCE.notNull()` (行30)
- `private final set(<set-?>) {` (行35)
- `protected override fun write(buf: ByteBuf) {` (行40)
- `protected override fun read(buf: ByteBuf) {` (行45)
- `fun MissileExplodeMessage(tileEntity: TileLauncherBase, missileID: Int, Cell: Int) {` (行50)
