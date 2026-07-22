# 精读材料: SyncAutoWeaponMessage
> 源文件: asm/network/tileSync/SyncAutoWeaponMessage.kt  总行数: 62

## 类声明
```
public class SyncAutoWeaponMessage : TileEntityMessage {
public final var bulletStack: Int
internal set

@JvmStatic
public SyncAutoWeaponMessage.Companion Companion = SyncAutoWeaponMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: SyncAutoWeaponMessage, ctx: MessageContext): IMessage? {`  (行 36-51, 16行)
```kotlin
      public open fun onMessage(message: SyncAutoWeaponMessage, ctx: MessageContext): IMessage? {
         var var10000: TileEntity = SyncAutoWeaponMessage.access$getTileEntity(message, ctx)
         if (var10000 !is ISimpleBulletWeapon) {
            var10000 = null
         }

         val var7: ISimpleBulletWeapon = var10000 as ISimpleBulletWeapon
         if (var10000 as ISimpleBulletWeapon != null) {
            var7.setBulletStack(message.getBulletStack())
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(SyncAutoWeaponMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(SyncAutoWeaponMessage.access$getPos$p(message)).append(" is not TileAutoWeapon").toString()).toString())
            return null as IMessage
         }
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public SyncAutoWeaponMessage.Companion Companion = SyncAutoWeaponMessage.Companion(null);` (行20)
- `protected override fun write(buf: ByteBuf) {` (行26)
- `public constructor(autoweapon: ISimpleBulletWeapon, marker: Int) : Intrinsics.checkParameterIsNotNull(autoweapon, "autoweapon") {` (行30)
