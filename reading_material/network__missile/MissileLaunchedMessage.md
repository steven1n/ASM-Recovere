# 精读材料: MissileLaunchedMessage
> 源文件: asm/network/missile/MissileLaunchedMessage.kt  总行数: 127

## 类声明
```
public class MissileLaunchedMessage : TileEntityMessage {
private final var missileID: MissileId by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: MissileLaunchedMessage, ctx: MessageContext): IMessage? {`  (行 83-124, 42行)
```kotlin
      public open fun onMessage(message: MissileLaunchedMessage, ctx: MessageContext): IMessage? {
         Logger.info(StringBuilder().append("(cli)onMessage Receive : Launched Missile. MissileItem").append(MissileId.toString-impl(MissileLaunchedMessage.access$getMissileID$p(message))).toString())
         var var10000: TileLauncherBase = MissileLaunchedMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLauncherBase) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var10000.setCellMissileStatus(MissileLaunchedMessage.access$getCell$p(message), CellMissileStatus.Lunched)
            var10000.setCellItem(MissileLaunchedMessage.access$getCell$p(message), MissileType.Companion.getCanister(MissileLaunchedMessage.access$getMissileType$p(message)))
            if (var10000 is TileVLS) {
               val var13: TileUYK43_CD = var10000 as TileVLS.getTileCD()
               if (var13 == null) {
                  val var10: IMessageHandler = this
                  Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileLaunchedMessage.class).getSimpleName()).append(": ").append("tileVLS has not UYK43_CD").toString())
                  return null as IMessage
               }

               var10000 as TileVLS.setLaunched(MissileLaunchedMessage.access$getCell$p(message))
               val var14: World = MissileLaunchedMessage.access$getWorld(message, ctx)
               var var15: Entity = if (var14 != null)
                  var14.func_73045_a(MissileLaunchedMessage.access$getEntityID$p(message))
                  else
                  null
                  if (var15 !is EntityMissile) {
                  var15 = null
               }

               val var9: EntityMissile = var15 as EntityMissile
               if (var15 as EntityMissile != null) {
                  var9.setTileSVIC-Nva2VqY(var13, var10000, MissileLaunchedMessage.access$getMissileID$p(message), MissileLaunchedMessage.access$getCell$p(message))
               }
            }

            return null
         } else {
            val tileCD: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(MissileLaunchedMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(MissileLaunchedMessage.access$getPos$p(message)).append(" is not TileLauncherBase").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（9个，getter/setter/短方法，折叠）
- `private final var missileID: MissileId by Delegates.INSTANCE.notNull()` (行27)
- `private final set(<set-?>) {` (行32)
- `private final var entityID: Int by Delegates.INSTANCE.notNull()` (行37)
- `private final set(<set-?>) {` (行42)
- `private final var cell: Int by Delegates.INSTANCE.notNull()` (行47)
- `private final set(<set-?>) {` (行52)
- `protected override fun write(buf: ByteBuf) {` (行59)
- `protected override fun read(buf: ByteBuf) {` (行66)
- `fun MissileLaunchedMessage(tileLauncher: TileLauncherBase, missileID: Int, entityID: Int, Cell: Int, type: MissileType) {` (行73)
