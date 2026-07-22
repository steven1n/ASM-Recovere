# 精读材料: AllyShareMessage
> 源文件: asm/network/radar/AllyShareMessage.kt  总行数: 164

## 类声明
```
public class AllyShareMessage : IMessage {
private final lateinit var pos: Vec3I

private final var trackNo: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: AllyShareMessage, ctx: MessageContext): IMessage? {`  (行 89-161, 73行)
```kotlin
      public open fun onMessage(message: AllyShareMessage, ctx: MessageContext): IMessage? {
         if (ctx.side == null) {
            Intrinsics.throwNpe()
         }

         var var10000: World
         when (AllyShareMessage$Companion$WhenMappings.$EnumSwitchMapping$0[ctx.side.ordinal()]) {
            1 -> var10000 = ModAegisSystem.Companion.getProxy().getTheWorld()
            2 -> var10000 = ctx.getServerHandler()
                  .field_147369_b
                  .field_70170_p
            else -> throw NoWhenBranchMatchedException()
         }

         var var11: TileEntity = KotlinUtil.getTileEntity(var10000 as IBlockAccess, AllyShareMessage.access$getPos$p(message))
         if (var11 !is TileUYK43_CD) {
            var11 = null
         }

         val var12: TileUYK43_CD = var11 as TileUYK43_CD
         if (var11 as TileUYK43_CD != null) {
            var var8: EntityBasicInfo = null as EntityBasicInfo
            if (ctx.side == null) {
               Intrinsics.throwNpe()
            }

            var var13: CommonEntityRadarAccess
            when (AllyShareMessage$Companion$WhenMappings.$EnumSwitchMapping$1[ctx.side.ordinal()]) {
               1 -> var13 = ModAegisSystem.Companion.getProxy().getRadarData()
               2 -> var13 = var12.getErAccess()
               else -> throw NoWhenBranchMatchedException()
            }

            if (var13 == null) {
               throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.IEntityRadarAccess<*>")
            } else {
               val var9: IEntityRadarAccess = var13 as IEntityRadarAccess
               val var10: IRadarEntityData = var13 as IEntityRadarAccess.getEntityDataFromTrack(AllyShareMessage.access$getTrackNo$p(message))
               var13 as IEntityRadarAccess.setDataUpdate(true)
               if (var10 is SingleServerRadarEntityData) {
                  if (var9 == null) {
                     throw TypeCastException(
                        "null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess"
                     )
                  }

                  var8 = var9 as ServerEntityRadarAccess.getEntityBasicInfo(var10 as SingleServerRadarEntityData.getEntityID())
                  KotlinUtilKt.sendPacketPlayers(PacketHandlerASM.INSTANCE, message, var12.getErAccess().getShareRequestedEDP())
               }

               if (var8 != null) {
                  var8.setAlly(AllyShareMessage.access$getAlly$p(message))
               }

               if (var10 != null) {
                  var10.setAlly(AllyShareMessage.access$getAlly$p(message))
               }

               val var14: Side = ctx.side
               if (var14.isServer()
                  && var12.getOperatingMode().isAuto()
                  && var10 is ServerRadarEntityData) {
                  var12.tryAddTargetAuto(var10 as ServerRadarEntityData)
               }

               return null
            }
         } else {
            val tr: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(AllyShareMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(AllyShareMessage.access$getPos$p(message)).append(" is not UYK43_CD").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `private final var trackNo: Int by Delegates.INSTANCE.notNull()` (行39)
- `private final set(<set-?>) {` (行44)
- `public AllyShareMessage.Companion Companion = AllyShareMessage.Companion(null);` (行51)
- `public open fun fromBytes(buf: ByteBuf) {` (行59)
- `public constructor(ERA: ServerEntityRadarAccess, trackNo: Int, Ally: Ally) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {` (行70)
- `public constructor(ERA: ClientEntityRadarAccess, trackNo: Int, Ally: Ally) : Intrinsics.checkParameterIsNotNull(ERA, "ERA") {` (行79)
