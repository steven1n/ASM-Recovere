# 精读材料: TileUYK43
> 源文件: asm/machineI/uyk43/TileUYK43.kt  总行数: 128

## 类声明
```
public open class TileUYK43 : CustomTileEntity, ICableConnectableTile {
private final var mode: UYK43Type = UYK43Type.None
private final var init: Boolean = true
public open val info: CableConnectableInfo = CableConnectableInfo()

```

## 算法密集方法（2个，建议逐行精读）

### `public open fun getRenderBoundingBox(): AxisAlignedBB {`  (行 53-74, 22行)
```kotlin
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      var var10000: AxisAlignedBB
      when (this.func_145832_p() and 3) {
         0 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.25, (double)this.field_145848_d, (double)this.field_145849_e + 0.3, (double)this.field_145851_c + 0.75, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.9)
         }
         1 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.1, (double)this.field_145848_d, (double)this.field_145849_e + 0.25, (double)this.field_145851_c + 0.7, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.75)
         }
         2 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.25, (double)this.field_145848_d, (double)this.field_145849_e + 0.1, (double)this.field_145851_c + 0.75, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.7)
         }
         3 -> {
            var10000 = AxisAlignedBB.func_72330_a((double)this.field_145851_c + 0.3, (double)this.field_145848_d, (double)this.field_145849_e + 0.25, (double)this.field_145851_c + 0.9, (double)this.field_145848_d + 1.8, (double)this.field_145849_e + 0.75)
         }
         else -> throw IllegalStateException(
               "do nothing".toString()
            ) as java.lang.Throwable
      }

      return var10000
   }
```

### `open fun func_145839_a(p_145839_1_: NBTTagCompound) {`  (行 81-96, 16行)
```kotlin
   open fun func_145839_a(p_145839_1_: NBTTagCompound) {
      super.func_145839_a(p_145839_1_)
      if (p_145839_1_.func_74764_b("mode")) {
         val var3: Array<UYK43Type> = UYK43Type.values()
         val var4: Int = p_145839_1_.func_74762_e("mode")
         val newmode: UYK43Type = if (var4 >= 0
               && var4 <= ArraysKt.getLastIndex(var3))
            var3[var4]
            else
            UYK43Type.None
            if (this.mode != newmode) {
            this.setMode(newmode)
            this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, UYKModeSetMessage(this, newmode))
         }
      }
   }
```

## 简单方法（7个，getter/setter/短方法，折叠）
- `public open val info: CableConnectableInfo = CableConnectableInfo()` (行22)
- `public fun setMode(mode: UYK43Type) {` (行37)
- `public fun getMode(): UYK43Type {` (行48)
- `open fun func_145841_b(p_145841_1_: NBTTagCompound) {` (行76)
- `public fun createNewTileEntityWithMode(mode: UYK43Type, world: World): TileEntity {` (行98)
- `public override fun getCableExtendedLong(side: EnumFacing): Double {` (行104)
- `public constructor(mode: UYK43Type) : Intrinsics.checkParameterIsNotNull(mode, "mode") {` (行120)
