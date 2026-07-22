# 精读材料: SwitchVLSPage
> 源文件: asm/network/other/SwitchVLSPage.kt  总行数: 59

## 类声明
```
public class SwitchVLSPage : TileEntityMessage {
private final var page: Int
@JvmStatic
public SwitchVLSPage.Companion Companion = SwitchVLSPage.Companion(null);

```

## 算法密集方法（1个，建议逐行精读）

### `public open fun onMessage(message: SwitchVLSPage, ctx: MessageContext): IMessage? {`  (行 34-56, 23行)
```kotlin
      public open fun onMessage(message: SwitchVLSPage, ctx: MessageContext): IMessage? {
         val var10000: GuiId
         if (SwitchVLSPage.access$getPage$p(message)
            == 0) {
            var10000 = GuiId.VLSPage0
         } else {
            if (SwitchVLSPage.access$getPage$p(message)
               != 1) {
               return null
            }

            var10000 = GuiId.VLSPage1
         }

         ctx.getServerHandler()
               .field_147369_b.openGui(ModAegisSystem.Companion.getInstance(), var10000.getId(), ctx.getServerHandler()
               .field_147369_b
               .field_70170_p, SwitchVLSPage.access$getPos$p(message)
               .x, SwitchVLSPage.access$getPos$p(message)
               .y, SwitchVLSPage.access$getPos$p(message)
               .z)
         return null
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public SwitchVLSPage.Companion Companion = SwitchVLSPage.Companion(null);` (行17)
- `protected override fun read(buf: ByteBuf) {` (行23)
- `public constructor(tileVLS: TileVLS, page: Int) : Intrinsics.checkParameterIsNotNull(tileVLS, "tileVLS") {` (行28)
