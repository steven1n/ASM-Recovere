# 精读材料: TileUYK44DataLINK11
> 源文件: asm/machineI/uyk44/TileUYK44DataLINK11.kt  总行数: 34

## 类声明
```
public class TileUYK44DataLINK11 : TileUYK44(UYK44Type.DataLINK11), ICableUpdateTile {
public open val portContainer: PortsContainer = PortsContainer()
public final val usc42Port: SlavePort<TileUSC42, TileUYK44DataLINK11> = ConnectionKt.SlavePort(this)
public final val uyk43Port: MasterPort<TileUYK44DataLINK11, TileUYK43_LINK> =
MasterPort(this, TileUYK43_LINK::class.java, SignalKind.Gray, TileUYK44DataLINK11$uyk43Port$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK44DataLINK11 : TileUYK44(UYK44Type.DataLINK11), ICableUpdateTile {`  (行 13-33, 21行)
```kotlin
public class TileUYK44DataLINK11 : TileUYK44(UYK44Type.DataLINK11), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val usc42Port: SlavePort<TileUSC42, TileUYK44DataLINK11> = ConnectionKt.SlavePort(this)
   public final val uyk43Port: MasterPort<TileUYK44DataLINK11, TileUYK43_LINK> =
      MasterPort(this, TileUYK43_LINK::class.java, SignalKind.Gray, TileUYK44DataLINK11$uyk43Port$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)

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
