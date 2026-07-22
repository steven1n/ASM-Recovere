# 精读材料: GunLaunchItemPhase
> 源文件: asm/enums/GunLaunchItemPhase.kt  总行数: 109

## 算法密集方法（2个，建议逐行精读）

### `fun {`  (行 39-60, 22行)
```kotlin
   fun {
      try {
         val var2: Array<GunLaunchItemPhase> = values()
         val var3: Int = var2.length

         repeat(var3) { var1 ->
            val e: GunLaunchItemPhase = var2[var1]
            val newPhases: java.util.Set = var2[var1].nextPhasesCreator()
            val var10001: Field = ReflectJvmMapping.getJavaField(GunLaunchItemPhase$Companion$nextPhases$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
            if (var10001 == null) {
               Intrinsics.throwNpe()
            }

            var10001.setAccessible(true)
            var10001.set(e, newPhases)
         }
      } catch (var7: NoSuchFieldException) {
         throw RuntimeException(var7) as java.lang.Throwable
      } catch (var8: IllegalAccessException) {
         throw RuntimeException(var8) as java.lang.Throwable
      }
   }
```

### `public fun getType(ordinal: Int): GunLaunchItemPhase {`  (行 88-106, 19行)
```kotlin
      public fun getType(ordinal: Int): GunLaunchItemPhase {
         var var10000: GunLaunchItemPhase
         when (ordinal) {
            0 -> var10000 = GunLaunchItemPhase.Add
            1 -> var10000 = GunLaunchItemPhase.StandBy
            2 -> var10000 = GunLaunchItemPhase.Ready
            3 -> var10000 = GunLaunchItemPhase.Fire
            4 -> var10000 = GunLaunchItemPhase.Hit
            5 -> var10000 = GunLaunchItemPhase.Hidden
            6 -> var10000 = GunLaunchItemPhase.Lost
            7 -> var10000 = GunLaunchItemPhase.ManualFire
            8 -> var10000 = GunLaunchItemPhase.ManualReady
            else -> throw IllegalArgumentException(
                  StringBuilder().append("invalid oridinal: ").append(ordinal).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
```

## 简单方法（3个，getter/setter/短方法，折叠）
- `public open get() {` (行63)
- `public fun isBefore(that: GunLaunchItemPhase): Boolean {` (行68)
- `public fun isAfter(that: GunLaunchItemPhase): Boolean {` (行72)
