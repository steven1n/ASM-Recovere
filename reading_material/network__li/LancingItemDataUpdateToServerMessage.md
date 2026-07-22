# 精读材料: LancingItemDataUpdateToServerMessage
> 源文件: asm/network/li/LancingItemDataUpdateToServerMessage.kt  总行数: 230

## 类声明
```
public class LancingItemDataUpdateToServerMessage : TileEntityMessage {
private final lateinit var missileIds: Set<MissileId>
private final lateinit var mode: MissileLaunchSyncManual
private final var type: LaunchableMissileType?
@JvmStatic
private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
@JvmStatic
public LancingItemDataUpdateToServerMessage.Companion Companion = LancingItemDataUpdateToServerMessage.Companion(null);
```

## 算法密集方法（3个，建议逐行精读）

### `public LancingItemDataUpdateToServerMessage.Companion Companion = LancingItemDataUpdateToServerMessage.Companion(null);`  (行 36-77, 42行)
```kotlin
   public LancingItemDataUpdateToServerMessage.Companion Companion = LancingItemDataUpdateToServerMessage.Companion(null);

   protected override fun write(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataOutputStream = var2 as DataOutputStream
         it.writeInt(this.mode.getMemberID())
         when (LancingItemDataUpdateToServerMessage$WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()]) {
            1 -> {
               it.writeInt(MissileTypeKt.getMemberID(this.type))
               val var20: DataOutput = it
               val var21: java.util.Collection = this.missileIds
               var20.writeInt(this.missileIds.size())
               val var23: java.util.Iterator = var21.iterator()

               while (var23.hasNext()) {
                  InlineTypesKt.writeMissileId-NIApQ8w(var20, var23.next() as MissileId.unbox-impl())
               }
               break
            }
            2, 3, 4 -> {
               val `$this$writeCollection$iv`: DataOutput = it
               val `list$iv`: java.util.Collection = this.missileIds
               `$this$writeCollection$iv`.writeInt(this.missileIds.size())
               val var10: java.util.Iterator = `list$iv`.iterator()

               while (var10.hasNext()) {
                  InlineTypesKt.writeMissileId-NIApQ8w(`$this$writeCollection$iv`, var10.next() as MissileId.unbox-impl())
               }
            }
            5, 6, 7 -> {}
            else -> {}
         }
      } catch (var17: java.lang.Throwable) {
         var4 = var17
         throw var17
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }
```

### `protected override fun read(buf: ByteBuf) {`  (行 79-123, 45行)
```kotlin
   protected override fun read(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var25: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dis: DataInputStream = var25 as DataInputStream
         this.mode = MissileLaunchSyncManual.Companion.getMode(var25 as DataInputStream.readInt())
         when (LancingItemDataUpdateToServerMessage$WhenMappings.$EnumSwitchMapping$1[this.mode.ordinal()]) {
            1 -> {
               this.type = LaunchableMissileType.Companion.getTypeOrNull(dis.readInt())
               val var28: DataInput = dis
               val var34: java.util.Collection = LinkedHashSet()
               val var41: Int = var28.readInt()
               var var45: Int = 0

               for (var46 in var41..var45) {
                  var34.add(MissileId.box-impl(InlineTypesKt.readMissileId(var28)))
               }

               this.missileIds = var34 as MutableSet<MissileId>
               break
            }
            2, 3, 4 -> {
               val `$this$readCollectionTo$iv`: DataInput = dis
               val var32: java.util.Collection = LinkedHashSet()
               val `size$iv`: Int = `$this$readCollectionTo$iv`.readInt()
               var var43: Int = 0

               for (var15 in `size$iv`..var43) {
                  var32.add(MissileId.box-impl(InlineTypesKt.readMissileId(`$this$readCollectionTo$iv`)))
               }

               this.missileIds = var32 as MutableSet<MissileId>
            }
            5, 6, 7 -> {}
            else -> {}
         }
      } catch (var23: java.lang.Throwable) {
         var4 = var23
         throw var23
      } finally {
         CloseableKt.closeFinally(var25, var4)
      }
   }
```

### `public open fun onMessage(message: LancingItemDataUpdateToServerMessage, ctx: MessageContext): IMessage? {`  (行 150-199, 50行)
```kotlin
      public open fun onMessage(message: LancingItemDataUpdateToServerMessage, ctx: MessageContext): IMessage? {
         var var10000: TileUYK43_CD = LancingItemDataUpdateToServerMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileUYK43_CD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            val var7: MissileLaunchSyncManual = LancingItemDataUpdateToServerMessage.access$getMode$p(message)
            when (LancingItemDataUpdateToServerMessage$Companion$WhenMappings.$EnumSwitchMapping$0[var7.ordinal()]) {
               1 -> {
                  var10000.updateLIToAssign(LancingItemDataUpdateToServerMessage.access$getMissileIds$p(message), LancingItemDataUpdateToServerMessage.access$getType$p(message))
                  return null
               }
               2 -> {
                  var10000.updateLIToCancel(LancingItemDataUpdateToServerMessage.access$getMissileIds$p(message))
                  return null
               }
               3 -> {
                  var10000.updateLIToDestroy(LancingItemDataUpdateToServerMessage.access$getMissileIds$p(message))
                  return null
               }
               4 -> {
                  var10000.cleanLaunchingItems()
                  return null
               }
               5, 6 -> {
                  if (if (var7 === MissileLaunchSyncManual.FireRecommendingOnly)
                     var10000.fireOfCan({ it ->
                           it.isRecommendingFire()
                        })
                     else
                     TileUYK43_CD.fireOfCan$default(var10000, null, 1, null)) {
                     return ShowToastLIFireResult(TemplateToasts.ToastTargetCantHit)
                  }

                  return null
               }
               7 -> {
                  var10000.salvo(LancingItemDataUpdateToServerMessage.access$getMissileIds$p(message))
                  return null
               }
               else -> throw NoWhenBranchMatchedException()
            }
         } else {
            val mode: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(LancingItemDataUpdateToServerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(LancingItemDataUpdateToServerMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `private constructor(tileSC: TileUYK43_CD, mode: MissileLaunchSyncManual) : super(tileSC) {` (行125)
- `private constructor(tileSC: TileUYK43_CD, missileIds: Set<MissileId>, mode: MissileLaunchSyncManual) : super(tileSC) {` (行130)
- `private constructor(tileSC: TileUYK43_CD, missileIds: Set<MissileId>, type: LaunchableMissileType?) : super(tileSC) {` (行136)
- `public fun clean(tileSC: TileUYK43_CD): LancingItemDataUpdateToServerMessage {` (行201)
- `public fun fire(tileSC: TileUYK43_CD): LancingItemDataUpdateToServerMessage {` (行205)
- `public fun fireRecommendingOnly(tileSC: TileUYK43_CD): LancingItemDataUpdateToServerMessage {` (行209)
- `public fun destroy(tileSC: TileUYK43_CD, missileIds: Set<MissileId>): LancingItemDataUpdateToServerMessage {` (行213)
- `public fun cancel(tileSC: TileUYK43_CD, missileIds: Set<MissileId>): LancingItemDataUpdateToServerMessage {` (行217)
- `public fun assign(tileSC: TileUYK43_CD, missileIds: Set<MissileId>, type: LaunchableMissileType?): LancingItemDataUpdateToServerMessage {` (行221)
- `public fun salvo(tileSC: TileUYK43_CD, missileIds: Set<MissileId>): LancingItemDataUpdateToServerMessage {` (行225)
