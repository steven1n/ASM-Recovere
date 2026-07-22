# 精读材料: TileUYK44MissileVLS
> 源文件: asm/machineI/uyk44/TileUYK44MissileVLS.kt  总行数: 32

## 类声明
```
public class TileUYK44MissileVLS : TileUYK44(UYK44Type.MissileVLS), ICableUpdateTile {
public open val portContainer: PortsContainer = PortsContainer()
public final val vlsPort: SlavePort<TileVLS, TileUYK44MissileVLS> = ConnectionKt.SlavePort(this)
public final val wcsPort: MasterPort<TileUYK44MissileVLS, TileUYK43_WCS>

```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK44MissileVLS : TileUYK44(UYK44Type.MissileVLS), ICableUpdateTile {`  (行 12-31, 20行)
```kotlin
public class TileUYK44MissileVLS : TileUYK44(UYK44Type.MissileVLS), ICableUpdateTile {
   public open val portContainer: PortsContainer = PortsContainer()
   public final val vlsPort: SlavePort<TileVLS, TileUYK44MissileVLS> = ConnectionKt.SlavePort(this)
   public final val wcsPort: MasterPort<TileUYK44MissileVLS, TileUYK43_WCS>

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
