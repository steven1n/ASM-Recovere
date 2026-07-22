# 精读材料: TileUYK43_GunFCS
> 源文件: asm/machineI/uyk43/TileUYK43_GunFCS.kt  总行数: 47

## 类声明
```
public class TileUYK43_GunFCS : TileUYK43(UYK43Type.GunFCS), ICableUpdateTile, IGunController<TileUYK43_GunFCS> {
public open val portContainer: PortsContainer = PortsContainer()
public final val wcsPort: MasterPort<TileUYK43_GunFCS, TileUYK43_WCS> =
MasterPort(this, TileUYK43_WCS::class.java, SignalKind.Gray, TileUYK43_GunFCS$wcsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
public final val uyk44GunPort1: SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS> = ConnectionKt.SlavePort(this)
public final val uyk44GunPort2: SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS> = ConnectionKt.SlavePort(this)
public open val uyk44GunPorts: Sequence<SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS>> = SequencesKt.sequenceOf(this.uyk44GunPort1, this.uyk44GunPort2)
public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray))
```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK43_GunFCS : TileUYK43(UYK43Type.GunFCS), ICableUpdateTile, IGunController<TileUYK43_GunFCS> {`  (行 14-46, 33行)
```kotlin
public class TileUYK43_GunFCS : TileUYK43(UYK43Type.GunFCS), ICableUpdateTile, IGunController<TileUYK43_GunFCS> {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val wcsPort: MasterPort<TileUYK43_GunFCS, TileUYK43_WCS> =
      MasterPort(this, TileUYK43_WCS::class.java, SignalKind.Gray, TileUYK43_GunFCS$wcsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      public final val uyk44GunPort1: SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS> = ConnectionKt.SlavePort(this)
   public final val uyk44GunPort2: SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS> = ConnectionKt.SlavePort(this)
   public open val uyk44GunPorts: Sequence<SlavePort<TileUYK44GunFCS, TileUYK43_GunFCS>> = SequencesKt.sequenceOf(this.uyk44GunPort1, this.uyk44GunPort2)
   public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray))

   public open val uyk43Cd: TileUYK43_CD?
      public open get() {
         val var10000: TileUYK43_WCS = this.wcsPort.getOtherPeer() as TileUYK43_WCS
         return if (var10000 != null)
            var10000.getUyk43Cd()
            else
            null
         }


   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
