# 精读材料: PowerMessage
> 源文件: asm/network/tileSync/PowerMessage.kt  总行数: 92

## 类声明
```
public class PowerMessage : TileEntityMessage {
private final var power: Boolean by Delegates.INSTANCE.notNull()
```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: PowerMessage, ctx: MessageContext): IMessage? {`  (行 49-89, 41行)
```kotlin
      public open fun onMessage(message: PowerMessage, ctx: MessageContext): IMessage? {
         val tileEntity: TileEntity = PowerMessage.access$getTileEntity(message, ctx)
         if (tileEntity !is IPower) {
            val var8: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(PowerMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(PowerMessage.access$getPos$p(message)).append(" is not IPower").toString()).toString())
            return null as IMessage
         } else {
            var power: Boolean = tileEntity as IPower.getPower()

            try {
               tileEntity as IPower.setPower(PowerMessage.access$getPower$p(message))
               if (tileEntity as IPower.getPower()
                  == PowerMessage.access$getPower$p(message)) {
                  tileEntity.func_70296_d()
                  power = tileEntity as IPower.getPower()
               } else if (tileEntity is IPowerControlledByUser) {
                  val var9: IMessage = PowerCantChangeMessage(
                     tileEntity as IPowerControlledByUser.getPowerName()
                  )
                  val var10: EntityPlayerMP = ctx.getServerHandler()
                     .field_147369_b
                  PacketHandlerASM.sendPacketEPM(var9, var10)
               }
            } catch (var7: PowerCantChangeException) {
               if (tileEntity is IPowerControlledByUser) {
                  val var10002: java.lang.String = tileEntity as IPowerControlledByUser.getPowerName()
                  val var10003: java.lang.String = var7.getLocalizedMessage()
                  val var10000: IMessage = PowerCantChangeMessage(var10002, var10003)
                  val var10001: EntityPlayerMP = ctx.getServerHandler()
                     .field_147369_b
                  PacketHandlerASM.sendPacketEPM(var10000, var10001)
               }
            }

            if (ctx.side === Side.SERVER) {
               PacketHandlerASM.sendPacketAll(PowerMessage(tileEntity as IPower, power))
            }

            return null
         }
      }
```

## 简单方法（5个，getter/setter/短方法，折叠）
- `private final var power: Boolean by Delegates.INSTANCE.notNull()` (行24)
- `private final set(<set-?>) {` (行29)
- `protected override fun write(buf: ByteBuf) {` (行34)
- `protected override fun read(buf: ByteBuf) {` (行38)
- `public constructor(power: IPower, onOff: Boolean) : Intrinsics.checkParameterIsNotNull(power, "power") {` (行42)
