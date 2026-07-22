# 精读材料: DebugShowConnectionsMessage
> 源文件: asm/network/other/DebugShowConnectionsMessage.kt  总行数: 84

## 类声明
```
public class DebugShowConnectionsMessage : TileEntityMessage {
@JvmStatic
public DebugShowConnectionsMessage.Handler Handler = DebugShowConnectionsMessage.Handler(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: DebugShowConnectionsMessage, ctx: MessageContext): Nothing? {`  (行 40-73, 34行)
```kotlin
      public open fun onMessage(message: DebugShowConnectionsMessage, ctx: MessageContext): Nothing? {
         var var10000: TileEntity = DebugShowConnectionsMessage.access$getTileEntity(message, ctx)
         if (var10000 != null) {
            var te: TileEntity = var10000
            val var8: EntityPlayerMP = ctx.getServerHandler()
               .field_147369_b
            if (var10000 is TileHitBox) {
               var8.func_145747_a(ChatComponentText(
                     StringBuilder().append(var10000 as TileHitBox.getClass().getSimpleName()).append(" so see core").toString()
                  ) as IChatComponent)
               var10000 = var10000 as TileHitBox.getCenterTile()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               te = var10000
            }

            if (te !is ICableConnectableTile) {
               val var9: IMessageHandler = this
               Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(DebugShowConnectionsMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(KotlinUtil.getVec(te)).append(" is not CableConnectableTile").toString()).toString())
               return null
            } else {
               var8.func_145747_a(ChatComponentText("§2=====server§2=======") as IChatComponent)
               val var12: ItemDebugConnections = ItemDebugConnections.INSTANCE
               var12.writeConnections(var8 as EntityPlayer, te)
               return null
            }
         } else {
            val player: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(DebugShowConnectionsMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(DebugShowConnectionsMessage.access$getPos$p(message)).append(" is not TileEntity").toString()).toString())
            return null
         }
      }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public DebugShowConnectionsMessage.Handler Handler = DebugShowConnectionsMessage.Handler(null);` (行26)
- `protected override fun read(buf: ByteBuf) {` (行31)
- `public constructor(tileEntity: TileEntity) : Intrinsics.checkParameterIsNotNull(tileEntity, "tileEntity") {` (行35)
- `private final get() {` (行76)
