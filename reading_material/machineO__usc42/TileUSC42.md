# 精读材料: TileUSC42
> 源文件: asm/machineO/usc42/TileUSC42.kt  总行数: 96

## 类声明
```
public class TileUSC42 : RotateModelTile2, ICableUpdateTile, IPowerControlledByUser {
public open var power: Boolean
internal final set

public open val portContainer: PortsContainer = PortsContainer()
public final val uykPort: MasterPort<TileUSC42, TileUYK44DataLINK11> =
MasterPort(this, TileUYK44DataLINK11::class.java, SignalKind.White, TileUSC42$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（11个，getter/setter/短方法，折叠）
- `fun func_145843_s() {` (行31)
- `public override fun initEntity() {` (行37)
- `public open get() {` (行48)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行54)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行59)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行65)
- `public open get() {` (行71)
- `override fun doSomethingPhase() {` (行76)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行80)
- `override fun canChangePower(): Boolean {` (行84)
- `override fun getPowerName(): java.lang.String {` (行88)
