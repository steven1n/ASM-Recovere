# 精读材料: MissileRequestSyncMessage
> 源文件: asm/network/missile/MissileRequestSyncMessage.kt  总行数: 75

## 类声明
```
public class MissileRequestSyncMessage : IMessage {
private final var entityId: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public constructor(entityId: Int) : this.entityId = entityId`  (行 35-73, 39行)
```kotlin
   public constructor(entityId: Int) : this.entityId = entityId
   public companion object : IMessageHandler<MissileRequestSyncMessage, IMessage> {
      public open fun onMessage(missileRequestSyncMessage: MissileRequestSyncMessage, messageContext: MessageContext): IMessage? {
         val var10000: Entity = messageContext.getServerHandler()
               .field_147369_b
               .field_70170_p.func_73045_a(MissileRequestSyncMessage.access$getEntityId$p(missileRequestSyncMessage))
         if (var10000 == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.missile.entity.EntityMissile")
         } else {
            val missile: EntityMissile = var10000 as EntityMissile
            val var4: IMessage
            if (var10000 as EntityMissile.getTileCD()
                  != null
               && var10000 as EntityMissile.getTileLauncher()
                  != null) {
               val var5: MissileLaunchedMessage = MissileLaunchedMessage
               val var10002: TileLauncherBase = missile.getTileLauncher()
               if (var10002 == null) {
                  Intrinsics.throwNpe()
               }

               val var10003: Int = missile.getMissileID()
               val var10004: Int = missile.func_145782_y()
               val var10005: Int = missile.getCell()
               val var10006: LaunchableMissileType = missile.getMissileType()
               if (var10006 == null) {
                  Intrinsics.throwNpe()
               }

               var5./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, var10006, null)
               var4 = var5
            } else {
               var4 = null
            }

            return var4
         }
      }
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `private final var entityId: Int by Delegates.INSTANCE.notNull()` (行17)
- `private final set(<set-?>) {` (行22)
- `public open fun fromBytes(byteBuf: ByteBuf) {` (行27)
- `public open fun toBytes(byteBuf: ByteBuf) {` (行31)
