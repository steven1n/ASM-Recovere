# 精读材料: TileUYK44
> 源文件: asm/machineI/uyk44/TileUYK44.kt  总行数: 86

## 类声明
```
public abstract class TileUYK44 : CustomTileEntity, ICableConnectableTile {
@Deprecated(message = "", level = DeprecationLevel.ERROR)
private final var _mode: UYK44Type

public open val info: CableConnectableInfo
```

## 算法密集方法（1个，建议逐行精读）

### `open fun func_145839_a(p_145839_1_: NBTTagCompound) {`  (行 63-78, 16行)
```kotlin
   open fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      if (p_145839_1_.func_74764_b("mode")) {
         val var3: Array<UYK44Type> = UYK44Type.values()
         val var4: Int = p_145839_1_.func_74762_e("mode")
         val newmode: UYK44Type = if (var4 >= 0
               && var4 <= ArraysKt.getLastIndex(var3))
            var3[var4]
            else
            UYK44Type.None
            if (this.getMode()
            != newmode) {
            this._mode = newmode
         }
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public open get() {` (行21)
- `public final get() {` (行27)
- `public final set(mode) {` (行31)
- `public override fun initEntity() {` (行42)
- `public override fun getCableExtendedLong(side: EnumFacing): Double {` (行54)
- `open fun func_145841_b(p_145841_1_: NBTTagCompound) {` (行58)
- `open fun TileUYK44(mode: UYK44Type) {` (行80)
