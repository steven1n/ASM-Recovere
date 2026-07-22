# 精读材料: Connection
> 源文件: asm/cable/Connection.kt  总行数: 60

## 类声明
```
public class Connection<Master extends TileEntity & ICableUpdateTile, Slave extends TileEntity & ICableUpdateTile> {
public final val from: MasterPort<Any, Any>
public final val to: SlavePort<Any, Any>
public final val signalKind: SignalKind

```

## 算法密集方法（1个，建议逐行精读）

### `public fun isValid(): Boolean {`  (行 21-47, 27行)
```kotlin
   public fun isValid(): Boolean {
      if (this.from.getMe().func_145837_r()) {
         return false
      } else if (this.to.getMe().func_145837_r()) {
         return false
      } else if (!this.from.getAccept()) {
         return false
      } else if (!this.to.getAccept()) {
         return false
      } else {
         var var10000: World = this.from.getMe().func_145831_w()
         if (KotlinUtil.getTileEntity(var10000 as IBlockAccess, KotlinUtil.getVec(this.from.getMe()))
            != this.from.getMe()) {
            return false
         } else {
            var10000 = this.to.getMe().func_145831_w()
            return KotlinUtil.getTileEntity(var10000 as IBlockAccess, KotlinUtil.getVec(this.to.getMe())) === this.to.getMe()
               && SequencesKt.firstOrNull(SequencesKt.filter(SequencesKt.flatMap(KotlinUtil.getNearCable(this.from.getMe()), { it: TileCable ->
                              return it.getElement(Connection.this.getSignalKind(), Connection.this.getTo().getMe().getClass())
                           } as Function1),
                        { it: Slave ->
                           return it === Connection.this.getTo().getMe()
                        } as Function1))
                  != null
               }
      }
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun disconnect() {` (行16)
- `public constructor(from: MasterPort<Any, Any>, to: SlavePort<Any, Any>, signalKind: SignalKind) : Intrinsics.checkParameterIsNotNull(from, "from") {` (行49)
