# 精读材料: TileEntityMessage
> 源文件: asm/network/TileEntityMessage.kt  总行数: 106

## 类声明
```
public abstract class TileEntityMessage : IMessage {
protected final lateinit var pos: Vec3I
private set

protected final var actsPos: Vec3I?
private set

```

## 算法密集方法（1个，建议逐行精读）

### `protected fun getWorld(ctx: MessageContext): World? {`  (行 52-74, 23行)
```kotlin
   protected fun getWorld(ctx: MessageContext): World? {
      val var3: World
      if (this.actsPos != null) {
         val var10000: IBlockAccess = KotlinUtil.getCurrentWorld(ctx) as IBlockAccess
         if (this.actsPos == null) {
            Intrinsics.throwNpe()
         }

         var var2: TileEntity = KotlinUtil.getTileEntity(var10000, this.actsPos)
         if (var2 !is TileUYK43_ACTS) {
            var2 = null
         }

         var3 = if (var2 as TileUYK43_ACTS != null)
            var2 as TileUYK43_ACTS.getActiveActsWorld()
            else
            null
         } else {
         var3 = KotlinUtil.getCurrentWorld(ctx)
      }

      return var3
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public open fun toBytes(buf: ByteBuf) {` (行23)
- `protected abstract fun write(buf: ByteBuf) {` (行37)
- `public open fun fromBytes(buf: ByteBuf) {` (行40)
- `protected abstract fun read(buf: ByteBuf) {` (行49)
- `protected fun getTileEntity(ctx: MessageContext): TileEntity? {` (行76)
- `open fun TileEntityMessage() {` (行89)
- `open fun TileEntityMessage(tileEntity: TileEntity) {` (行92)
