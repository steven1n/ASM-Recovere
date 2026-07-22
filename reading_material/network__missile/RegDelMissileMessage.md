# 精读材料: RegDelMissileMessage
> 源文件: asm/network/missile/RegDelMissileMessage.kt  总行数: 195

## 类声明
```
public class RegDelMissileMessage : TileEntityMessage {
private final var missileId: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（2个，建议逐行精读）

### `public constructor(tileEntity: TileUYK43_CD, missile: EntityMissile, targetPos: Vec3D, register: Boolean) : Intrinsics.checkParameterIsNotNull(`  (行 90-104, 15行)
```kotlin
   public constructor(tileEntity: TileUYK43_CD, missile: EntityMissile, targetPos: Vec3D, register: Boolean) : Intrinsics.checkParameterIsNotNull(
         tileEntity, "tileEntity"
      ) {
      Intrinsics.checkParameterIsNotNull(missile, "missile")
      Intrinsics.checkParameterIsNotNull(targetPos, "targetPos")
      super(tileEntity)
      this.missileId$delegate = Delegates.INSTANCE.notNull()
      this.targetETrNo$delegate = Delegates.INSTANCE.notNull()
      this.targetPos$delegate = Delegates.INSTANCE.notNull()
      this.register$delegate = Delegates.INSTANCE.notNull()
      this.missileId = missile.func_145782_y()
      this.targetETrNo = -1
      this.targetPos = targetPos
      this.register = register
   }
```

### `public open fun onMessage(message: RegDelMissileMessage, ctx: MessageContext): IMessage? {`  (行 107-192, 86行)
```kotlin
      public open fun onMessage(message: RegDelMissileMessage, ctx: MessageContext): IMessage? {
         val world: World = KotlinUtil.getCurrentWorld(ctx)
         var var10000: TileUYK43_CD = RegDelMissileMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            var var39: Entity = world.func_73045_a(RegDelMissileMessage.access$getMissileId$p(message))
            if (var39 !is EntityMissile) {
               var39 = null
            }

            var var40: EntityMissile = var39 as EntityMissile
            if (var39 as EntityMissile == null) {
               val `message$iv`: java.lang.Iterable = KotlinUtil.getLoadedEntitiesList(world)
               val `$i$f$packetErrorLog`: java.util.Collection = ArrayList()
               val var11: java.util.Iterator = `message$iv`.iterator()

               while (var11.hasNext()) {
                  val `element$iv$iv`: Any = var11.next()
                  if (`element$iv$iv` is EntityMissile) {
                     `$i$f$packetErrorLog`.add(`element$iv$iv`)
                  }
               }

               val var26: java.util.Iterator = `$i$f$packetErrorLog` as java.util.List.iterator()

               run label85@{
                  while (var26.hasNext()) {
                     val var31: Any = var26.next()
                     if (var31 as EntityMissile.func_145782_y()
                        == RegDelMissileMessage.access$getMissileId$p(message)) {
                        var41 = var31
                        return@label85
                     }
                  }

                  var41 = null
               }

               val var32: EntityMissile = var41 as EntityMissile
               Logger.error("ASM ERROR! M_MRD Can't get EM byID")
               val itx: EntityMissile = var41 as EntityMissile
               if (var41 as EntityMissile != null) {
                  Logger.info("ASM M_MRD get EM by for loop!")
                  var40 = itx
               } else {
                  var40 = null
               }
            }

            if (var40 != null) {
               if (RegDelMissileMessage.access$getRegister$p(message)) {
                  Logger.info("(cli)onMessage Request Receive : Register Missile.")
                  if (RegDelMissileMessage.access$getTargetETrNo$p(message)
                     != -1) {
                     val var43: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(RegDelMissileMessage.access$getTargetETrNo$p(message))
                     if (var43 == null) {
                        val var25: IMessageHandler = this
                        Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RegDelMissileMessage.class).getSimpleName()).append(": ").append(StringBuilder().append("ServerRadarEntityData#").append(RegDelMissileMessage.access$getTargetETrNo$p(message)).append(" not found.").toString()).toString())
                        return null as IMessage
                     }

                     var10000.registerMissileCli(var40, var43)
                  } else {
                     var10000.registerMissileCli(var40, RegDelMissileMessage.access$getTargetPos$p(message))
                  }
               } else {
                  Logger.info("(cli)onMessage Request Receive : UnRegister Missile.")
                  var10000.unregisterMissileCli(var40)
               }

               return null
            } else {
               val var18: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RegDelMissileMessage.class).getSimpleName()).append(": ").append(StringBuilder().append("missile(entity#").append(RegDelMissileMessage.access$getMissileId$p(message)).append(") not found").toString()).toString())
               return null as IMessage
            }
         } else {
            val missile: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RegDelMissileMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(RegDelMissileMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `private final var missileId: Int by Delegates.INSTANCE.notNull()` (行27)
- `private final set(<set-?>) {` (行32)
- `private final var targetETrNo: Int by Delegates.INSTANCE.notNull()` (行37)
- `private final set(<set-?>) {` (行42)
- `private final var targetPos: Vec3D by Delegates.INSTANCE.notNull()` (行47)
- `private final set(<set-?>) {` (行52)
- `private final var register: Boolean by Delegates.INSTANCE.notNull()` (行57)
- `private final set(<set-?>) {` (行62)
- `public RegDelMissileMessage.Companion Companion = RegDelMissileMessage.Companion(null);` (行68)
- `protected override fun read(buf: ByteBuf) {` (行79)
