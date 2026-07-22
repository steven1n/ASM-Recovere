# 精读材料: TileNORA
> 源文件: asm/machineO/nora1/TileNORA.kt  总行数: 73

## 类声明
```
public class TileNORA : CustomTileEntity, ICableUpdateTile {
private final var enabled: Boolean = true
public open val portContainer: PortsContainer = PortsContainer()
public final val uykPort: MasterPort<TileNORA, TileUYK44SatelliteTR> =
MasterPort(this, TileUYK44SatelliteTR::class.java, SignalKind.White, TileNORA$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

public open val info: CableConnectableInfo
```

## 算法密集方法（0个，建议逐行精读）

## 简单方法（8个，getter/setter/短方法，折叠）
- `public open get() {` (行29)
- `public override fun initEntity() {` (行34)
- `fun func_145843_s() {` (行39)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行46)
- `fun func_145844_m(): Packet {` (行51)
- `public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {` (行57)
- `override fun doSomethingPhase() {` (行65)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行69)
