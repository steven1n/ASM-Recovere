# 精读材料: TileSPY1D
> 源文件: asm/radar/TileSPY1D.kt  总行数: 109

## 类声明
```
public abstract class TileSPY1D : CustomTileEntity, ICableUpdateTile, IPower {
public final val enabled: Boolean = true
private final var pos: Vec3D?

public open var power: Boolean
internal final set

public open val portContainer: PortsContainer = PortsContainer()
```

## 算法密集方法（1个，建议逐行精读）

### `public fun getPosDiff(meta: Int): Vec3D {`  (行 102-106, 5行)
```kotlin
      public fun getPosDiff(meta: Int): Vec3D {
         return Mat3x3D.Companion.rotateMatrix(Math.toRadians(-Tool.INSTANCE.getAngFromMeta_Math(meta)
                     + (double)90
                     + (double)45), 0.0, 1.0, 0.0).times(Vec3D(0, 0.5, 2.5))
      }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public TileSPY1D.Companion Companion = TileSPY1D.Companion(null);` (行35)
- `public override fun initEntity() {` (行43)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行54)
- `open fun func_145839_a(p_145839_1_: NBTTagCompound) {` (行59)
- `open fun func_145841_b(p_145841_1_: NBTTagCompound) {` (行65)
- `public fun getPos(): Vec3D {` (行70)
- `public fun getPowerCategory(): PowerCategory {` (行83)
- `open fun TileSPY1D() {` (行87)
- `override fun doSomethingPhase() {` (行93)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行97)
