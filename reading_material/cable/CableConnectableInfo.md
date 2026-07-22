# 精读材料: CableConnectableInfo
> 源文件: asm/cable/CableConnectableInfo.kt  总行数: 33

## 类声明
```
public class CableConnectableInfo(connectableSignals: Set<SignalKind>) {
public final val connectableSignals: Set<SignalKind>

```

## 算法密集方法（1个，建议逐行精读）

### `public class CableConnectableInfo(connectableSignals: Set<SignalKind>) {`  (行 6-32, 27行)
```kotlin
public class CableConnectableInfo(connectableSignals: Set<SignalKind>) {
   public final val connectableSignals: Set<SignalKind>

   init {
      Intrinsics.checkParameterIsNotNull(connectableSignals, "connectableSignals")
      super()
      this.connectableSignals = connectableSignals

      for (connectableSignal in this.connectableSignals) {
         if (connectableSignal == null) {
            throw IllegalArgumentException("one of connectableSignals is null!!!!".toString()) as java.lang.Throwable
         }
      }
   }

   public constructor(vararg connectableSignals: SignalKind) : Intrinsics.checkParameterIsNotNull(connectableSignals, "connectableSignals") {
      val v: java.util.Set = LinkedHashSet()
      val var7: Array<SignalKind> = connectableSignals
      val var8: Int = connectableSignals.length

      repeat(var8) { var9 ->
         v.add(var7[var9])
      }

      this(v)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
