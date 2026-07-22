# 精读材料: TileSurfaceRadarBase
> 源文件: asm/radar/TileSurfaceRadarBase.kt  总行数: 106

## 类声明
```
public abstract class TileSurfaceRadarBase : RotateModelTile, ICableUpdateTile, IPowerControlledByUser, IRadarAntenna {
public open val portContainer: PortsContainer = PortsContainer()
public final val uykPort: MasterPort<TileSurfaceRadarBase, TileUYK44SurfaceRadar> =
MasterPort(this, TileUYK44SurfaceRadar::class.java, SignalKind.White, TileSurfaceRadarBase$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

public abstract val radarType: RadarType

```

## 算法密集方法（1个，建议逐行精读）

### `public override fun doSomethingPhase() {`  (行 28-46, 19行)
```kotlin
   public override fun doSomethingPhase() {
      var var3: TileUYK43_CD
      run label21@{
         val var10000: TileUYK44SurfaceRadar = this.uykPort.getOtherPeer() as TileUYK44SurfaceRadar
         if (var10000 != null) {
            val var2: MasterPort = var10000.getCdPort()
            if (var2 != null) {
               var3 = var2.getOtherPeer() as TileUYK43_CD
               return@label21
            }
         }

         var3 = null
      }

      if (var3 == null) {
         this.setRotateONOFFSer(false)
      }
   }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `open fun func_145843_s() {` (行48)
- `public override fun initEntity() {` (行54)
- `public open get() {` (行65)
- `public open set(value) {` (行69)
- `public open get() {` (行75)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行80)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行89)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行94)
- `override fun canChangePower(): Boolean {` (行98)
- `override fun getPowerName(): java.lang.String {` (行102)
