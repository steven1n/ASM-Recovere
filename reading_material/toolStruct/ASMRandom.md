# 精读材料: ASMRandom
> 源文件: asm/toolStruct/ASMRandom.kt  总行数: 43

## 类声明
```
public class ASMRandom : Random {
```

## 算法密集方法（1个，建议逐行精读）

### `fun {`  (行 25-37, 13行)
```kotlin
   fun {
      val random: Random = Random()
      var i: Int = 0

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var2: Short = 255
      while (true) {
         if (i <= var2) break
         RAMS[i] = random.nextDouble()

         i++
      }
   }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun getRandomDouble(max: Double, min: Double): Double {` (行6)
- `public fun getRandomDouble(max: Double): Double {` (行15)
