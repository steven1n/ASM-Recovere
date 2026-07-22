# 精读材料: GunManualFirePermissionMessage
> 源文件: asm/network/gunLi/GunManualFirePermissionMessage.kt  总行数: 153

## 类声明
```
public class GunManualFirePermissionMessage : TileEntityMessage {
private final var gunLIId: GunLIId by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: GunManualFirePermissionMessage, ctx: MessageContext): IMessage? {`  (行 79-150, 72行)
```kotlin
      public open fun onMessage(message: GunManualFirePermissionMessage, ctx: MessageContext): IMessage? {
         val authority: java.lang.Boolean = GunManualFirePermissionMessage.access$getAuthority$p(message)
         if (authority == null) {
            Minecraft.func_71410_x().field_71439_g.func_145747_a(ChatComponentText(
                  StringBuilder().append("Gun Manual Fire get : ").append(CommonVars.INSTANCE.getGunManualFirePermission()).toString()
               ) as IChatComponent)
         } else if (ctx.side === Side.CLIENT) {
            if (authority.booleanValue()) {
               val tileUYQ21: TileEntity = GunManualFirePermissionMessage.access$getTileEntity(message, ctx)
               if (tileUYQ21 is TileUYQ21) {
                  CommonVars.INSTANCE.setGunManualFirePermission-xJElf_c(GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message)))
                  val var10000: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
                  if (var10000 != null) {
                     val var10001: GuiId = GuiId.GunManualFire
                     val var10002: World = tileUYQ21 as TileUYQ21.func_145831_w()
                     KotlinUtil.openGui(var10000, var10001, var10002, tileUYQ21.field_145851_c, tileUYQ21.field_145848_d, tileUYQ21.field_145849_e)
                  }
               }
            } else {
               CommonVars.INSTANCE.setGunManualFirePermission-xJElf_c(null as GunLIId)
            }

            val var10: StringBuilder = StringBuilder()
            val var13: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
            if (var13 == null) {
               Intrinsics.throwNpe()
            }

            Logger.info(var10.append(var13.func_70005_c_()).append("  Gun Manual Fire Permission : ").append(GunLIId.toString-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message))).append("  set to ").append(GunManualFirePermissionMessage.access$getAuthority$p(message)).toString())
         } else if (!authority.booleanValue()) {
            var var11: TileUYQ21 = GunManualFirePermissionMessage.access$getTileEntity(message, ctx)
            if (var11 !is TileUYQ21) {
               var11 = null
            }

            var11 = var11
            if (var11 == null) {
               return null
            }

            val tileCD: TileUYK43_CD = var11.getTileCD()
            if (tileCD is TileUYK43_CD) {
               val realLI: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(tileCD.getGunLI().getContainer(), GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message)), false, 2, null) as GunLaunchingItem
               val var9: GunLIId
               if (realLI != null
                  && (
                     realLI.getPhase() === GunLaunchItemPhase.ManualFire
                        || realLI.getPhase() === GunLaunchItemPhase.ManualReady
                  )
                  && Intrinsics.areEqual(realLI.getManualFiringPlayer(), ctx.getServerHandler()
                        .field_147369_b)) {
                  LIContainer.replaseLaunchingItem$default(tileCD.getGunLI().getContainer(), realLI.ready(), false, 2, null)
                  var9 = GunLIId.box-impl(GunManualFirePermissionMessage.access$getGunLIId$p(message))
               } else {
                  var9 = null as GunLIId
               }

               if (var9 != null) {
                  return GunManualFirePermissionMessage(
                     var11,
                     var9.unbox-impl(),
                     Boolean.valueOf(false),
                     null
                  )
               }

               return null
            }
         }

         return null
      }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var gunLIId: GunLIId by Delegates.INSTANCE.notNull()` (行34)
- `private final set(<set-?>) {` (行39)
- `public GunManualFirePermissionMessage.Companion Companion = GunManualFirePermissionMessage.Companion(null);` (行46)
- `protected override fun write(buf: ByteBuf) {` (行60)
- `fun GunManualFirePermissionMessage(tileUYQ21: TileUYQ21, gunLIId: Int, authority: java.lang.Boolean) {` (行72)
