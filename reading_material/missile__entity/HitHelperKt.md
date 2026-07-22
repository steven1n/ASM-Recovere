# 精读材料: HitHelperKt
> 源文件: asm/missile/entity/HitHelperKt.kt  总行数: 39

## 算法密集方法（1个，建议逐行精读）

### `public fun checkHit(missilePos: Vec3D, missileMotion: Vec3D, targetPos: Vec3D, targetMotion: Vec3D): HitResult? {`  (行 7-38, 32行)
```kotlin
public fun checkHit(missilePos: Vec3D, missileMotion: Vec3D, targetPos: Vec3D, targetMotion: Vec3D): HitResult? {
   val vA: Vec3D = if (missileMotion.getNormPow2() == 0.0)
      Vec3D(0, 0, 0)
      else
      missileMotion.normalized()
      val vB: Vec3D = if (targetMotion.getNormPow2() == 0.0)
      Vec3D(0, 0, 0)
      else
      targetMotion.normalized()
      val pApB: Vec3D = targetPos.minus(missilePos)
   val pApBvA: Double = pApB.dot(vA)
   val pApBvB: Double = pApB.dot(vB)
   val vAvB: Double = vA.dot(vB)
   val s: Double = (pApBvA - pApBvB * vAvB) / (1 - vAvB * vAvB)
   val t: Double = (pApBvA * vAvB - pApBvB) / (1 - vAvB * vAvB)
   if (!KotlinUtil.expand(RangesKt.rangeTo(0.0, missileMotion.getNorm()), 10.0).contains(Double.valueOf(s))) {
      return null
   } else {
      val hitA: Vec3D = missilePos.plus(vA.times(s))
      val hitB: Vec3D = targetPos.plus(vB.times(t))
      var distance: Double = hitA.minus(hitB).getNorm()
      if (t < 0) {
         distance = Math.max(distance, -t)
      }

      if (t > targetMotion.getNorm()) {
         distance = Math.max(distance, t - targetMotion.getNorm())
      }

      return if (distance > 10) null else HitResult(hitB, hitA, distance)
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
