# 精读材料: MissileTypeKt
> 源文件: asm/enums/MissileTypeKt.kt  总行数: 70

## 算法密集方法（1个，建议逐行精读）

### `public fun LaunchableMissileType?.predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {`  (行 53-58, 6行)
```kotlin
public fun LaunchableMissileType?.predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {
   return if (`$this$predictedSpeed` != null)
      `$this$predictedSpeed`.predictedSpeed(age, missilePos, targetPos)
      else
      0.0
   }
```

## 简单方法（6个，getter/setter/短方法，折叠）
- `public fun MissileType?.toString(): String {` (行6)
- `public final get() {` (行18)
- `public final get() {` (行27)
- `public final get() {` (行36)
- `public final get() {` (行45)
- `public fun LaunchableMissileType?.toStringGUI(): String {` (行60)
