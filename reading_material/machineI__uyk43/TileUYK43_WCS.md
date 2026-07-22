# 精读材料: TileUYK43_WCS
> 源文件: asm/machineI/uyk43/TileUYK43_WCS.kt  总行数: 87

## 类声明
```
public class TileUYK43_WCS : TileUYK43(UYK43Type.WCS), ICableUpdateTile, IGunController<TileUYK43_WCS> {
public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray, SignalKind.White))
public open val portContainer: PortsContainer = PortsContainer()
public final val cdPort: MasterPort<TileUYK43_WCS, TileUYK43_CD> =
MasterPort(this, TileUYK43_CD::class.java, SignalKind.Gray, TileUYK43_WCS$cdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
public final val uyk44GunPort: SlavePort<TileUYK44GunFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
public final val gunFcsPort: SlavePort<TileUYK43_GunFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
public final val ciwsPorts: InfinitySlavePorts<TileUYK44CIWS, TileUYK43_WCS> = ConnectionKt.InfinitySlavePorts(this)
```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK43_WCS : TileUYK43(UYK43Type.WCS), ICableUpdateTile, IGunController<TileUYK43_WCS> {`  (行 20-86, 67行)
```kotlin
public class TileUYK43_WCS : TileUYK43(UYK43Type.WCS), ICableUpdateTile, IGunController<TileUYK43_WCS> {
   public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray, SignalKind.White))
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: MasterPort<TileUYK43_WCS, TileUYK43_CD> =
      MasterPort(this, TileUYK43_CD::class.java, SignalKind.Gray, TileUYK43_WCS$cdPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      public final val uyk44GunPort: SlavePort<TileUYK44GunFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   public final val gunFcsPort: SlavePort<TileUYK43_GunFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   public final val ciwsPorts: InfinitySlavePorts<TileUYK44CIWS, TileUYK43_WCS> = ConnectionKt.InfinitySlavePorts(this)
   private final val harpoonMissilePort0: SlavePort<TileUYK44HarpoonMissile, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   private final val harpoonMissilePort1: SlavePort<TileUYK44HarpoonMissile, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   public final val harpoonMissilePorts: Sequence<SlavePort<TileUYK44HarpoonMissile, TileUYK43_WCS>> =
      SequencesKt.sequenceOf(this.harpoonMissilePort0, this.harpoonMissilePort1)
      private final val missileFCSPort0: SlavePort<TileUYK44MissileFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   private final val missileFCSPort1: SlavePort<TileUYK44MissileFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   private final val missileFCSPort2: SlavePort<TileUYK44MissileFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   private final val missileFCSPort3: SlavePort<TileUYK44MissileFCS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   public final val missileFCSPorts: Sequence<SlavePort<TileUYK44MissileFCS, TileUYK43_WCS>> =
      SequencesKt.sequenceOf(this.missileFCSPort0, this.missileFCSPort1, this.missileFCSPort2, this.missileFCSPort3)
      private final val missileVLSPort0: SlavePort<TileUYK44MissileVLS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   private final val missileVLSPort1: SlavePort<TileUYK44MissileVLS, TileUYK43_WCS> = ConnectionKt.SlavePort(this)
   public final val missileVLSPorts: Sequence<SlavePort<TileUYK44MissileVLS, TileUYK43_WCS>> =
      SequencesKt.sequenceOf(this.missileVLSPort0, this.missileVLSPort1)
      public final val uyq21Ports: InfinitySlavePorts<TileUYQ21, TileUYK43_WCS> = ConnectionKt.InfinitySlavePorts(this)
   public final val wcsPort: MasterPort<TileUYK43_WCS, TileUYK43_ACTS> =
      MasterPort(this, TileUYK43_ACTS::class.java, SignalKind.Gray, TileUYK43_WCS$wcsPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
      public open val uyk44GunPorts: Sequence<SlavePort<TileUYK44GunFCS, TileUYK43_WCS>> = SequencesKt.sequenceOf(this.uyk44GunPort)
   @JvmStatic
   private SignalKind signalWithUyk41Cd = SignalKind.Gray;
   @JvmStatic
   public TileUYK43_WCS.Companion Companion = TileUYK43_WCS.Companion(null);

   private final val tileCD: TileUYK43_CD?
      private final get() {
         return this.cdPort.getOtherPeer() as TileUYK43_CD
      }


   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public open val uyk43Cd: TileUYK43_CD?
      public open get() {
         return this.cdPort.getOtherPeer() as TileUYK43_CD
      }


   public override fun doSomethingPhase() {
      if (this.uyk44GunPort.getHasConnection()
         && this.gunFcsPort.getHasConnection()) {
         TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      }

      this.uyk44GunPort.setAccept(!this.gunFcsPort.getHasConnection())
   }

   public companion object {
      public final val signalWithUyk41Cd: SignalKind
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
