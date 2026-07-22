# 精读材料: ConnectionHandlerCommon
> 源文件: asm/cable/serializer/ConnectionHandlerCommon.kt  总行数: 100

## 类声明
```
public abstract class ConnectionHandlerCommon {
public final val sideShort: String

public final var bCheck: Int
internal set

public final var needUpdate: Boolean
```

## 算法密集方法（1个，建议逐行精读）

### `open fun ConnectionHandlerCommon(side: Side) {`  (行 84-98, 15行)
```kotlin
   open fun ConnectionHandlerCommon(side: Side) {
      Intrinsics.checkParameterIsNotNull(side, "side")
super()
this.side = side
var var10001: java.lang.String
      when (ConnectionHandlerCommon$WhenMappings.$EnumSwitchMapping$0[this.side.ordinal()]) {
         1 -> var10001 = "Cli"
         2 -> var10001 = "Ser"
         else -> throw NoWhenBranchMatchedException()
      }

      this.sideShort = var10001
      this.cableTickUpdateList = LinkedHashMap<>()
      this.cables = LinkedHashMap<>()
   }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行22)
- `public final get() {` (行32)
- `public fun registerCableTickUpdate(CUi: ICableUpdateTile) {` (行37)
- `public fun unRegisterCableTickUpdate(CUi: ICableUpdateTile) {` (行45)
- `public fun unRegisterCableTickUpdateWithPos(x: Int, y: Int, z: Int) {` (行59)
- `public fun resetCableTickUpdate() {` (行63)
- `public fun registerCable(cable: TileCable) {` (行68)
- `public fun unRegisterCable(cable: TileCable) {` (行72)
- `public open fun setUpdate() {` (行76)
- `public open fun updateCable() {` (行80)
