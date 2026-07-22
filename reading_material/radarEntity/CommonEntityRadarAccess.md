# 精读材料: CommonEntityRadarAccess
> 源文件: asm/radarEntity/CommonEntityRadarAccess.kt  总行数: 88

## 类声明
```
public abstract class CommonEntityRadarAccess {
private final val debugPointMap: ConcurrentHashMap<String, DebugPointInfo> = ConcurrentHashMap()
private final val debugPointUpdates: MutableSet<String> = Collections.newSetFromMap(ConcurrentHashMap())

```

## 算法密集方法（2个，建议逐行精读）

### `private final val debugPointMap: ConcurrentHashMap<String, DebugPointInfo> = ConcurrentHashMap()`  (行 12-34, 23行)
```kotlin
   private final val debugPointMap: ConcurrentHashMap<String, DebugPointInfo> = ConcurrentHashMap()
   private final val debugPointUpdates: MutableSet<String> = Collections.newSetFromMap(ConcurrentHashMap())

   public fun setDebugPoint(id: String, pos: Vec3D, name: String) {
      if (id.length() <= 0) {
         throw IllegalArgumentException(
            "id must not empty".toString()
         ) as java.lang.Throwable
      } else if (name.length() <= 0) {
         throw IllegalArgumentException(
            "name must not empty".toString()
         ) as java.lang.Throwable
      } else {
         val var11: DebugPointInfo = DebugPointInfo(this, name, id)
         var var10000: DebugPointInfo = this.debugPointMap.putIfAbsent(id, var11) as DebugPointInfo
         if (var10000 == null) {
            var10000 = var11
         }

         var10000.setName(name)
         var10000.setPos(pos)
      }
   }
```

### `protected open fun getUpdateMap(): Map<String, DebugPointData?> {`  (行 62-86, 25行)
```kotlin
   protected open fun getUpdateMap(): Map<String, DebugPointData?> {
      val var10000: java.util.Set = this.debugPointUpdates
      val `destination$iv$iv`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(var10000, 10)
      )
      val var6: java.util.Iterator = var10000.iterator()

      while (var6.hasNext()) {
         val it: java.lang.String = var6.next() as java.lang.String
         var var19: java.lang.String = it
         val var10001: DebugPointInfo = this.debugPointMap.get(it) as DebugPointInfo
         val var20: DebugPointData
         if (var10001 != null) {
            val var16: DebugPointData = DebugPointData(var10001)
            var19 = it
            var20 = var16
         } else {
            var20 = null
         }

         `destination$iv$iv`.add(TuplesKt.to(var19, var20))
      }

      return MapsKt.toMap(`destination$iv$iv` as java.util.List)
   }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public fun getAllDebugPoint(): Collection<DebugPointInfo> {` (行36)
- `public fun removeDebugPoint(id: String) {` (行41)
- `internal fun updateDebugPoint(id: String) {` (行48)
- `protected fun setDebugPoints(debugPoints: List<DebugPointData>) {` (行52)
