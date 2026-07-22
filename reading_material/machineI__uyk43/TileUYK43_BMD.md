# 精读材料: TileUYK43_BMD
> 源文件: asm/machineI/uyk43/TileUYK43_BMD.kt  总行数: 30

## 类声明
```
public class TileUYK43_BMD : TileUYK43(UYK43Type.BMD), ICableUpdateTile {
public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
public open val portContainer: PortsContainer = PortsContainer()
public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_BMD> = ConnectionKt.SlavePort(this)

```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK43_BMD : TileUYK43(UYK43Type.BMD), ICableUpdateTile {`  (行 11-29, 19行)
```kotlin
public class TileUYK43_BMD : TileUYK43(UYK43Type.BMD), ICableUpdateTile {
   public open val info: CableConnectableInfo = CableConnectableInfo(SignalKind.Gray)
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_BMD> = ConnectionKt.SlavePort(this)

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
