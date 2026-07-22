# 精读材料: MissileStareMessage
> 源文件: asm/network/missile/MissileStareMessage.kt  总行数: 77

## 类声明
```
public class MissileStareMessage : TileEntityMessage {
private final var missileID: MissileId by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: MissileStareMessage, ctx: MessageContext): IMessage? {`  (行 58-74, 17行)
```kotlin
      public open fun onMessage(message: MissileStareMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("(cli)onMessage Receive : STARE Missile. MissileItem").append(MissileId.toString-impl(MissileStareMessage.access$getMissileID$p(message))).toString())
         var var10000: TileLauncherBase = MissileStareMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLauncherBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setCellMissileStatus(MissileStareMessage.access$getCell$p(message), CellMissileStatus.STARE)
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileStareMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(MissileStareMessage.access$getPos$p(message)).append(" is not TileLauncherBase").toString()).toString())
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
- `fun MissileStareMessage(tileLauncher: TileLauncherBase, Cell: Int, missileID: Int) {` (行50)
