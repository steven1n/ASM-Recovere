# 精读材料: CableKind
> 源文件: asm/cable/CableKind.kt  总行数: 25

## 算法密集方法（1个，建议逐行精读）

### `public enum class CableKind(meta: Int, info: CableConnectableInfo) {`  (行 3-24, 22行)
```kotlin
public enum class CableKind(meta: Int, info: CableConnectableInfo) {
   White,
   Gray,
   Black;

   public final val meta: Int
   public final val info: CableConnectableInfo

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      SignalKind.Companion.init$ASM__1_7_10_()
   }

   init {
      this.meta = meta
      this.info = info
   }

   public companion object
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
