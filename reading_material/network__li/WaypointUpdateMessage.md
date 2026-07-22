# 精读材料: WaypointUpdateMessage
> 源文件: asm/network/li/WaypointUpdateMessage.kt  总行数: 150

## 类声明
```
public class WaypointUpdateMessage : TileEntityMessage {
private final var missileID: MissileId by Delegates.INSTANCE.notNull()
```

## 算法密集方法（2个，建议逐行精读）

### `public open fun onMessage(message: WaypointUpdateMessage, ctx: MessageContext): IMessage? {`  (行 77-111, 35行)
```kotlin
      public open fun onMessage(message: WaypointUpdateMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = WaypointUpdateMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is TileUYK43_CD) {
            val var11: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(WaypointUpdateMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(WaypointUpdateMessage.access$getPos$p(message)).append(" is not TileUYK43_CD").toString()).toString())
            return null as IMessage
         } else {
            var var10000: MissileLaunchingItemTcTM = TileUYK43_CD.getLaunchingItemByMissileId--F96kBE$default(tileEntity as TileUYK43_CD, WaypointUpdateMessage.access$getMissileID$p(message), false, 2, null)
            if (var10000 !is MissileLaunchingItemTcTM) {
               var10000 = null
            }

            var10000 = var10000
            if (var10000 != null) {
               val var12: java.util.List = var10000.getWaypoints()
               when (WaypointUpdateMessage$Companion$WhenMappings.$EnumSwitchMapping$0[WaypointUpdateMessage.access$getMode$p(message).ordinal()]) {
                  1 -> {
                     val var17: Vec3D = WaypointUpdateMessage.access$getVec$p(message)
                     if (var17 != null) {
                        var12.add(var17)
                     }
                  }
                  2 -> var12.remove(CollectionsKt.getLastIndex(var12))
                  else -> {}
               }

               tileEntity as TileUYK43_CD.upLLI(var10000)
               return null
            } else {
               throw IllegalStateException(
                  StringBuilder().append("WaypointUpdateMessage: MissileLaunchingItem#").append(MissileId.toString-impl(WaypointUpdateMessage.access$getMissileID$p(message))).append(" is not MissileLaunchingItemTcTM").toString().toString()
               ) as java.lang.Throwable
            }
         }
      }
```

### `private enum class WaypointUpdateType(memberID: Int) {`  (行 122-148, 27行)
```kotlin
   private enum class WaypointUpdateType(memberID: Int) {
      Add,
      Del;

      public final val memberID: Int
      @JvmStatic
      public WaypointUpdateMessage.WaypointUpdateType.Companion Companion = WaypointUpdateMessage.WaypointUpdateType.Companion(null);

      init {
         this.memberID = memberID
      }

      public companion object {
         public fun getType(memberID: Int): com.gitlab.minecraft_defense_force.asm.network.li.WaypointUpdateMessage.WaypointUpdateType {
            var var10000: WaypointUpdateMessage.WaypointUpdateType
            when (memberID) {
               1 -> var10000 = WaypointUpdateMessage.WaypointUpdateType.Add
               2 -> var10000 = WaypointUpdateMessage.WaypointUpdateType.Del
               else -> throw IllegalArgumentException(
                     StringBuilder().append("WaypointUpdateType, input :").append(memberID).append(" isn't Memver").toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `private final var missileID: MissileId by Delegates.INSTANCE.notNull()` (行23)
- `private final set(<set-?>) {` (行28)
- `public WaypointUpdateMessage.Companion Companion = WaypointUpdateMessage.Companion(null);` (行36)
- `protected override fun read(buf: ByteBuf) {` (行50)
- `private constructor(tileCD: TileUYK43_CD,` (行68)
- `public fun add(tileCD: TileUYK43_CD, missileID: MissileId, vec: Vec3D): WaypointUpdateMessage {` (行113)
- `public fun delete(tileCD: TileUYK43_CD, missileID: MissileId): WaypointUpdateMessage {` (行117)
