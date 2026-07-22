# 精读材料: AddRequestTargetMessage
> 源文件: asm/network/li/AddRequestTargetMessage.kt  总行数: 235

## 类声明
```
public class AddRequestTargetMessage : TileEntityMessage {
private final var isTargetEntity: Boolean by Delegates.INSTANCE.notNull()
```

## 算法密集方法（3个，建议逐行精读）

### `public open fun onMessage(message: AddRequestTargetMessage, ctx: MessageContext): IMessage? {`  (行 99-129, 31行)
```kotlin
      public open fun onMessage(message: AddRequestTargetMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43_CD = AddRequestTargetMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            val var13: MissileTarget
            if (AddRequestTargetMessage.access$isTargetEntity$p(message)) {
               val var17: ServerRadarEntityData = var10000.getErAccess().getEntityDataFromTrack(AddRequestTargetMessage.access$getTrackNo$p(message))
               if (var17 == null) {
                  val var14: IMessageHandler = this
                  Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AddRequestTargetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append("EntityData#").append(AddRequestTargetMessage.access$getTrackNo$p(message)).append(" not found").toString()).toString())
                  return ShowToastInternalError()
               }

               var13 = MissileTargetEntityServer(var17)
            } else {
               var13 = MissileTargetPosition(
                  AddRequestTargetMessage.access$getTPos$p(message)
               )
            }

            return this.onMessage(var10000, var13).getFirst() as IMessage
         } else {
            val target: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AddRequestTargetMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(AddRequestTargetMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return ShowToastInternalError()
         }
      }
```

### `public fun onMessage(tileSC: TileUYK43_CD, target: MissileTarget): Pair<AddRequestTargetResultMessage, MissileLaunchingItem?> {`  (行 131-192, 62行)
```kotlin
      public fun onMessage(tileSC: TileUYK43_CD, target: MissileTarget): Pair<AddRequestTargetResultMessage, MissileLaunchingItem?> {
         if (target !is MissileTargetEntityServer) {
            if (target is MissileTargetPosition) {
               val var13: Pair = tileSC.addLaunchingItem(target as MissileTargetPosition.getTarget())
               val var9: CDResult = var13.component1() as CDResult
               val var10: MissileLaunchingItem = var13.component2() as MissileLaunchingItem
               return if (var9 != CDResult.PosNotSupported && var9 != CDResult.WCSFull)
                  TuplesKt.to(AddRequestTargetResultMessage(
                        var9,
                        StringBuilder().append('(').append(target as MissileTargetPosition.getTarget()
                                                .x).append(", ").append(target as MissileTargetPosition.getTarget()
                                          .y).append(", ").append(target as MissileTargetPosition.getTarget()
                                    .z).append(')').toString()
                     ), var10)
                  else
                  TuplesKt.to(AddRequestTargetResultMessage(var9), var10)
               } else {
               throw UnsupportedOperationException("MissileTargetEntityClient") as java.lang.Throwable
            }
         } else {
            val cdResult: ServerRadarEntityData = target as MissileTargetEntityServer.getTarget()
            var li: Any = CDResult.CantImpact
            val res: java.util.Iterator = MissileType.Companion.getMissiles().iterator()

            while (res.hasNext()) {
               li = tileSC.canHitTargetEntityByMissileWhenLaunch(cdResult, KotlinUtil.getCenterPos(tileSC), res.next() as LaunchableMissileType)
               if (li === CDResult.OK) {
                  break
               }
            }

            if (tileSC.isThereWeapon()) {
               li = CDResult.OK
            }

            if (ASMDebug.INSTANCE.getAddTargetLimitFreeEnabled()) {
               li = CDResult.OK
            }

            var var12: MissileLaunchingItem = null as MissileLaunchingItem
            if (li === CDResult.OK) {
               val var8: Pair = tileSC.addLaunchingItem(cdResult)
               val var15: CDResult = var8.component1() as CDResult
               var var16: MissileLaunchingItem = var8.component2() as MissileLaunchingItem
               li = var15
               if (var16 != null
                  && tileSC.getOperatingMode().isAuto()) {
                  var16 = this.setMissileType(var16, tileSC)
               }

               var12 = var16
            }

            return if (li === CDResult.AddedEntity)
               TuplesKt.to(AddRequestTargetResultMessage(
                     CDResult.AddedEntity,
                     StringBuilder().append(cdResult.getTrNo()).append(" : ").append(cdResult.getEntityName()).toString()
                  ), var12)
               else
               TuplesKt.to(AddRequestTargetResultMessage((CDResult)li), null)
            }
      }
```

### `public fun setMissileType(li: MissileLaunchingItem, tileSC: TileUYK43_CD): MissileLaunchingItem? {`  (行 194-232, 39行)
```kotlin
      public fun setMissileType(li: MissileLaunchingItem, tileSC: TileUYK43_CD): MissileLaunchingItem? {
         if (li.getTarget() !is MissileTargetEntity) {
            return null
         } else {
            val var10000: IRadarEntityData = li.getTarget() as MissileTargetEntity.getTarget()
            if (var10000 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData")
            } else {
               val targetEntity: ServerRadarEntityData = var10000 as ServerRadarEntityData
               if (var10000 as ServerRadarEntityData.getAlly()
                  != Ally.Enemy) {
                  return null
               } else if (targetEntity.getKind()
                  != TargetKind.Planes) {
                  return null
               } else {
                  val missileTypes: java.util.Set = LinkedHashSet()
                  val var6: java.util.Iterator = MissileType.Companion.getMissiles().iterator()

                  while (var6.hasNext()) {
                     val var10: LaunchableMissileType = var6.next() as LaunchableMissileType
                     if (!var10.getEffectiveRange().isEmpty()) {
                        val dis: Vec3D = TileUYK43_CD.canHitTargetEntityByMissileWhenLaunchWithDistance$default(tileSC, targetEntity, KotlinUtil.getCenterPos(tileSC), var10, 0, 0.0, 0, 56, null).component2() as Vec3D
                        if (dis != null
                           && var10.getEffectiveRangePow2().contains(Double.valueOf(dis.getNormPow2()))) {
                           missileTypes.add(var10)
                        }
                     }
                  }

                  if (!missileTypes.isEmpty()) {
                     tileSC.updateLIToAssign(SetsKt.setOf(MissileId.box-impl(li.getMissileId())), CollectionsKt.single(missileTypes) as LaunchableMissileType)
                  }

                  return TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(tileSC, li.getMissileId(), false, 2, null)
               }
            }
         }
      }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `private final var isTargetEntity: Boolean by Delegates.INSTANCE.notNull()` (行39)
- `private final set(<set-?>) {` (行44)
- `private final var trackNo: Int by Delegates.INSTANCE.notNull()` (行49)
- `private final set(<set-?>) {` (行54)
- `public AddRequestTargetMessage.Companion Companion = AddRequestTargetMessage.Companion(null);` (行61)
- `protected override fun read(buf: ByteBuf) {` (行72)
- `public constructor(tileSC: TileUYK43_CD, trackNo: Int) : Intrinsics.checkParameterIsNotNull(tileSC, "tileSC") {` (行81)
- `public constructor(tileSC: TileUYK43_CD, pos: Vec3D) : Intrinsics.checkParameterIsNotNull(tileSC, "tileSC") {` (行89)
