# 精读材料: CMath
> 源文件: asm/toolStruct/CMath.kt  总行数: 150

## 算法密集方法（5个，建议逐行精读）

### `public fun sin(t: Double): Double {`  (行 48-61, 14行)
```kotlin
public fun sin(t: Double): Double {
   var tx: Double = t
   var m: Double = 1.0
   if (t > Math.PI) {
      tx = CMath.wrapAngleToPiPiDouble(t)
   }

   if (tx < 0) {
      tx = -tx
      m = -1.0
   }

   return sinMap[(int)Math.round(tx / Math.PI * (double)3600) % 3600] * m
}
```

### `public fun cos(t: Double): Double {`  (行 63-65, 3行)
```kotlin
public fun cos(t: Double): Double {
   return CMath.sin(t + PI_2)
}
```

### `public fun wrapAngleToAngleRange(fromAng: Double, angSpeed: Double, angRange: AngleRange): Double {`  (行 93-114, 22行)
```kotlin
public fun wrapAngleToAngleRange(fromAng: Double, angSpeed: Double, angRange: AngleRange): Double {
   val toAng: Double = fromAng + angSpeed
   if (angRange.contains(fromAng + angSpeed)) {
      return toAng
   } else {
      return if (angRange.getMax()
            < angRange.getMin())
         (
            if (angSpeed < 0)
               angRange.getMax()
               else
               angRange.getMin()
         )
         else
         (
            if (0 < angSpeed)
               angRange.getMax()
               else
               angRange.getMin()
         )
      }
}
```

### `public fun resolveQuadraticEquation(a: Double, b: Double, c: Double): Set<Double> {`  (行 124-138, 15行)
```kotlin
public fun resolveQuadraticEquation(a: Double, b: Double, c: Double): Set<Double> {
   val d: Double = b * b - 4 * a * c
   label16@
   if (b * b - 4 * a * c < 0) {
      return SetsKt.emptySet()
   } else {
      return if (d == 0.0)
         SetsKt.setOf(Double.valueOf(-b / ((double)2 * a)))
         else
         SetsKt.setOf(arrayOf(
               Double.valueOf((-b + Math.sqrt(d)) / ((double)2 * a)),
               Double.valueOf((-b - Math.sqrt(d)) / ((double)2 * a))
            ))
      }
}
```

### `fun {`  (行 140-149, 10行)
```kotlin
fun {
   val sinMap: DoubleArray = DoubleArray(3600)
   var i: Int = 0

   for (var5 in 3600..i) {
      sinMap[i] = Math.sin((double)i / (double)3600 * Math.PI)
   }

   sinMap = sinMap
}
```

## 简单方法（4个，getter/setter/短方法，折叠）
- `public fun wrapAngleToPiPiDouble(ang: Double): Double {` (行67)
- `public fun wrapAngleTo360180Double(ang: Double): Double {` (行80)
- `public fun doubleInt(d: Double): Int {` (行116)
- `public fun resolveLinearEquation(a: Double, b: Double): Double {` (行120)
