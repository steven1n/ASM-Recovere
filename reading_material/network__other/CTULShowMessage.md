# 精读材料: CTULShowMessage
> 源文件: asm/network/other/CTULShowMessage.kt  总行数: 60

## 类声明
```
public class CTULShowMessage : IMessage {
@JvmStatic
public CTULShowMessage.Companion Companion = CTULShowMessage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: CTULShowMessage, ctx: MessageContext): IMessage? {`  (行 29-57, 29行)
```kotlin
      public open fun onMessage(message: CTULShowMessage, ctx: MessageContext): IMessage? {
         val var10000: EntityPlayer = ModAegisSystem.Companion.getProxy().getPlayer()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         val player: EntityPlayer = var10000
         var10000.func_145747_a(ChatComponentText("-----------------------") as IChatComponent)
         var10000.func_145747_a(ChatComponentText("## Cable Tick update List Cli ##") as IChatComponent)
         val var5: java.util.Iterator = TickEventManager.INSTANCE.getClientParts().getCableTickUpdateList().entrySet().iterator()

         while (var5.hasNext()) {
            val CUi: Entry = var5.next() as Entry
            if (CUi is TileEntity) {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append(' ').append(CUi.getClass().getSimpleName()).append(" at ").append(KotlinUtil.getVec(CUi as TileEntity)).toString()
                  ) as IChatComponent)
            } else {
               player.func_145747_a(ChatComponentText(
                     StringBuilder().append(' ').append(CUi.getClass().getSimpleName()).append("(not TE)").toString()
                  ) as IChatComponent)
            }
         }

         player.func_145747_a(ChatComponentText(
               StringBuilder().append("  CTUL Cli   Size=").append(TickEventManager.INSTANCE.getClientParts().getCableTickUpdateListSize()).toString()
            ) as IChatComponent)
         return null
      }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public CTULShowMessage.Companion Companion = CTULShowMessage.Companion(null);` (行20)
- `public open fun toBytes(buf: ByteBuf) {` (行25)
