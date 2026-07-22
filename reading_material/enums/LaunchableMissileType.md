# 精读材料: LaunchableMissileType
> 源文件: asm/enums/LaunchableMissileType.kt  总行数: 106

## 算法密集方法（2个，建议逐行精读）

### `public open fun predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {`  (行 45-47, 3行)
```kotlin
   public open fun predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {
      return 0.0
   }
```

### `public fun getType(ordinal: Int): LaunchableMissileType {`  (行 80-94, 15行)
```kotlin
      public fun getType(ordinal: Int): LaunchableMissileType {
         var var10000: LaunchableMissileType = MissileType.Companion.getType(ordinal)
         if (var10000 !is LaunchableMissileType) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            return var10000
         } else {
            throw IllegalStateException(
               "invalid oridinal".toString()
            ) as java.lang.Throwable
         }
      }
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public LaunchableMissileType.Companion Companion = LaunchableMissileType.Companion(null);` (行36)
- `public open fun toStringGUI(): String {` (行49)
- `public open fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {` (行53)
- `public fun getTypeOrNull(ordinal: Int): LaunchableMissileType? {` (行96)
