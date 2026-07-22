# 精读材料: TileUYK44SatelliteTR
> 源文件: asm/machineI/uyk44/TileUYK44SatelliteTR.kt  总行数: 34

## 类声明
```
public class TileUYK44SatelliteTR : TileUYK44(UYK44Type.SatelliteTR), ICableUpdateTile {
public open val portContainer: PortsContainer = PortsContainer()
public final val norPort: SlavePort<TileNORA, TileUYK44SatelliteTR> = ConnectionKt.SlavePort(this)
public final val cdPort: MasterPort<TileUYK44SatelliteTR, TileUYK43_CD> =
MasterPort(this, TileUYK43_CD::class.java, SignalKind.Gray, TileUYK44SatelliteTR$cdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK44SatelliteTR : TileUYK44(UYK44Type.SatelliteTR), ICableUpdateTile {`  (行 13-33, 21行)
```kotlin
public class TileUYK44SatelliteTR : TileUYK44(UYK44Type.SatelliteTR), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val norPort: SlavePort<TileNORA, TileUYK44SatelliteTR> = ConnectionKt.SlavePort(this)
   public final val cdPort: MasterPort<TileUYK44SatelliteTR, TileUYK43_CD> =
      MasterPort(this, TileUYK43_CD::class.java, SignalKind.Gray, TileUYK44SatelliteTR$cdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.initEntity()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      super.func_145843_s()
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
