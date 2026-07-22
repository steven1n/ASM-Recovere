# 精读材料: TileUYK43_ADS
> 源文件: asm/machineI/uyk43/TileUYK43_ADS.kt  总行数: 35

## 类声明
```
public class TileUYK43_ADS : TileUYK43(UYK43Type.ADS), ICableUpdateTile {
public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
public open val portContainer: PortsContainer = PortsContainer()
public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_ADS> = ConnectionKt.SlavePort(this)
public final val uyq21Ports: InfinitySlavePorts<TileUYQ21, TileUYK43_ADS> = ConnectionKt.InfinitySlavePorts(this)
public final val radarPort: SlavePort<TileLSD, TileUYK43_ADS> = ConnectionKt.SlavePort(this)

```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK43_ADS : TileUYK43(UYK43Type.ADS), ICableUpdateTile {`  (行 14-34, 21行)
```kotlin
public class TileUYK43_ADS : TileUYK43(UYK43Type.ADS), ICableUpdateTile {
   public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_ADS> = ConnectionKt.SlavePort(this)
   public final val uyq21Ports: InfinitySlavePorts<TileUYQ21, TileUYK43_ADS> = ConnectionKt.InfinitySlavePorts(this)
   public final val radarPort: SlavePort<TileLSD, TileUYK43_ADS> = ConnectionKt.SlavePort(this)

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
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
