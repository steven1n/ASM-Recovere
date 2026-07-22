# 精读材料: NBTDataMessage
> 源文件: asm/network/tileSync/NBTDataMessage.kt  总行数: 53

## 类声明
```
public class NBTDataMessage : TileEntityMessage {
private final var nbtTag: NBTTagCompound by Delegates.INSTANCE.notNull()
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（6个，getter/setter/短方法，折叠）
- `private final var nbtTag: NBTTagCompound by Delegates.INSTANCE.notNull()` (行16)
- `private final set(<set-?>) {` (行21)
- `protected override fun write(buf: ByteBuf) {` (行26)
- `protected override fun read(buf: ByteBuf) {` (行30)
- `public constructor(tile: TileEntity, nbt: NBTTagCompound) : Intrinsics.checkParameterIsNotNull(tile, "tile") {` (行35)
- `public open fun onMessage(message: NBTDataMessage, ctx: MessageContext): IMessage? {` (行43)
