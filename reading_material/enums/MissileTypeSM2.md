# 精读材料: MissileTypeSM2
> 源文件: asm/enums/MissileTypeSM2.kt  总行数: 143

## 算法密集方法（1个，建议逐行精读）

### `public object MissileTypeSM2 : LaunchableMissileType(`  (行 6-142, 137行)
```kotlin
public object MissileTypeSM2 : LaunchableMissileType(
      "SM2", 1, 24400.0, 0.0, 2740.0, 160000.0, RangesKt.rangeTo(20000.0, 160000.0), 30000.0, 0.0, 11.0, 0, 0, 3336
   ) {
   @JvmStatic
   public MissileTypeSM2 INSTANCE = MissileTypeSM2();

   public override fun predictedSpeed(age: Double, missilePos: Vec3D, targetPos: Vec3D): Double {
      val var10000: Double
      if (age <= 175.0) {
         var10000 = 1.37E-4 * age * age + 0.122 * age + 0.0495
      } else if (age <= 750) {
         val alt: Double = if (age < 750)
            targetPos.y
               + targetPos.minus(missilePos).getNormOnXZ()
                  / 50.0
               + 600
            else
            missilePos.y
            var10000 = if (alt < 6000)
            (-2.66E-5 + 2.25E-8 * alt - 3.15E-12 * alt * alt + 1.04E-16 * alt * alt * alt) * age * age * age
               + (-0.00328 + 2.11E-6 * alt - 6.4E-10 * alt * alt + 5.11E-14 * alt * alt * alt) * age * age
               + (0.586 - 3.08E-4 * alt + 6.69E-8 * alt * alt - 4.25E-12 * alt * alt * alt) * age
               + (19.3 + 0.00369 * alt - 6.93E-7 * alt * alt + 3.97E-11 * alt * alt * alt)
            else
            (
               if (alt < 11000)
                  (3.72E-4 - 1.24E-7 * alt + 1.41E-11 * alt * alt - 5.29E-16 * alt * alt * alt) * age * age * age
                     + (-0.0322 + 1.04E-5 * alt - 1.19E-9 * alt * alt + 4.56E-14 * alt * alt * alt) * age * age
                     + (0.0319 + 6.83E-5 * alt - 7.26E-9 * alt * alt + 2.76E-13 * alt * alt * alt) * age
                     + (23.2 + 9.06E-4 * alt - 1.31E-7 * alt * alt + 5.36E-12 * alt * alt * alt)
                  else
                  (
                     if (alt < 18000)
                        (-6.57E-5 + 2.27E-8 * alt - 2.07E-12 * alt * alt - 5.4E-17 * alt * alt * alt) * age * age * age
                           + (0.0195 - 5.79E-6 * alt + 4.85E-10 * alt * alt - 1.2E-14 * alt * alt * alt) * age * age
                           + (-1.11 + 3.38E-4 * alt - 2.6E-8 * alt * alt + 6.1E-13 * alt * alt * alt) * age
                           + (38.9 - 0.00332 * alt + 2.43E-7 * alt * alt - 5.52E-12 * alt * alt * alt)
                        else
                        (3.36E-4 - 6.01E-8 * alt + 3.25E-12 * alt * alt - 5.53E-17 * alt * alt * alt) * age * age * age
                           + (-0.0724 + 1.19E-5 * alt - 6.06E-10 * alt * alt + 9.91E-15 * alt * alt * alt) * age * age
                           + (3.71 - 5.48E-4 * alt + 2.71E-8 * alt * alt - 4.34E-13 * alt * alt * alt) * age
                           + (-6.82 + 0.00483 * alt - 2.35E-7 * alt * alt + 3.71E-12 * alt * alt * alt)
                  )
            )
         } else if (age <= 1000) {
         val var7: Double = if (age < 750)
            targetPos.y
               + targetPos.minus(missilePos).getNormOnXZ()
                  / 50.0
               + 600
            else
            missilePos.y
            var10000 = if (var7 < 6000)
            (-6.3E-7 + 3.07E-8 * var7 + 1.37E-12 * var7 * var7 - 2.42E-16 * var7 * var7 * var7) * age * age * age
               + (0.0193 - 1.52E-5 * var7 + 1.79E-9 * var7 * var7 + 2.48E-14 * var7 * var7 * var7) * age * age
               + (-1.51 + 7.18E-4 * var7 - 1.05E-7 * var7 * var7 + 8.32E-13 * var7 * var7 * var7) * age
               + (34.6 + 0.00898 * var7 - 9.38E-7 * var7 * var7 - 5.8E-11 * var7 * var7 * var7)
            else
            (
               if (var7 < 14000)
                  (0.00122 - 4.22E-7 * var7 + 5.05E-11 * var7 * var7 - 1.74E-15 * var7 * var7 * var7) * age * age * age
                     + (-0.101 + 3.78E-5 * var7 - 4.36E-9 * var7 * var7 + 1.44E-13 * var7 * var7 * var7) * age * age
                     + (1.19 - 7.07E-4 * var7 + 7.7E-8 * var7 * var7 - 2.38E-12 * var7 * var7 * var7) * age
                     + (56.7 - 0.00522 * var7 + 5.85E-7 * var7 * var7 - 1.82E-11 * var7 * var7 * var7)
                  else
                  (
                     if (var7 < 16000)
                        (-0.953 + 1.92E-4 * var7 - 1.28E-8 * var7 * var7 + 2.85E-13 * var7 * var7 * var7) * age * age * age
                           + (24.1 - 0.00478 * var7 + 3.13E-7 * var7 * var7 - 6.81E-12 * var7 * var7 * var7) * age * age
                           + (710 - 0.143 * var7 + 9.63E-6 * var7 * var7 - 2.16E-10 * var7 * var7 * var7) * age
                           + (-4093 + 0.827 * var7 - 5.51E-5 * var7 * var7 - 1.22E-9 * var7 * var7 * var7)
                        else
                        (
                           if (var7 < 22000)
                              (-0.0342 + 5.51E-6 * var7 - 2.97E-10 * var7 * var7 + 5.32E-15 * var7 * var7 * var7) * age * age * age
                                 + (2.79 - 4.52E-4 * var7 + 2.44E-8 * var7 * var7 - 4.4E-13 * var7 * var7 * var7) * age * age
                                 + (-69.9 + 0.0114 * var7 - 6.17E-7 * var7 * var7 + 1.11E-11 * var7 * var7 * var7) * age
                                 + (449 - 0.0657 * var7 + 3.56E-6 * var7 * var7 - 6.32E-11 * var7 * var7 * var7)
                              else
                              (-0.18 + 2.34E-5 * var7 - 1.01E-9 * var7 * var7 + 1.44E-14 * var7 * var7 * var7) * age * age * age
                                 + (8.81 - 0.00116 * var7 + 5.07E-8 * var7 * var7 - 7.33E-13 * var7 * var7 * var7) * age * age
                                 + (141 - 0.0171 * var7 + 6.87E-7 * var7 * var7 - 9.22E-12 * var7 * var7 * var7) * age
                                 + (-1229 + 0.162 * var7 - 6.48E-6 * var7 * var7 + 9.49E-11 * var7 * var7 * var7)
                        )
                  )
            )
         } else {
         val var8: Double = if (age < 750)
            targetPos.y
               + targetPos.minus(missilePos).getNormOnXZ()
                  / 50.0
               + 600
            else
            missilePos.y
            var10000 = if (var8 < 6000)
            (-2.49E-4 + 2.3E-7 * var8 - 4.07E-11 * var8 * var8 + 2.21E-15 * var8 * var8 * var8) * age * age * age
               + (0.00911 - 6.66E-6 * var8 - 1.22E-9 * var8 * var8 + 3.43E-13 * var8 * var8 * var8) * age * age
               + (-1.74 + 9.01E-4 * var8 - 1.32E-7 * var8 * var8 + 1.3E-12 * var8 * var8 * var8) * age
               + (11.4 + 0.0286 * var8 - 5.75E-6 * var8 * var8 + 3.09E-10 * var8 * var8 * var8)
            else
            (
               if (var8 < 14000)
                  (0.00122 - 4.22E-7 * var8 + 5.05E-11 * var8 * var8 - 1.74E-15 * var8 * var8 * var8) * age * age * age
                     + (-0.101 + 3.78E-5 * var8 - 4.36E-9 * var8 * var8 + 1.44E-13 * var8 * var8 * var8) * age * age
                     + (1.19 - 7.07E-4 * var8 + 7.7E-8 * var8 * var8 - 2.38E-12 * var8 * var8 * var8) * age
                     + (56.7 - 0.00522 * var8 + 5.85E-7 * var8 * var8 - 1.82E-11 * var8 * var8 * var8)
                  else
                  (
                     if (var8 < 16000)
                        (-0.953 + 1.92E-4 * var8 - 1.28E-8 * var8 * var8 + 2.85E-13 * var8 * var8 * var8) * age * age * age
                           + (24.1 - 0.00478 * var8 + 3.13E-7 * var8 * var8 - 6.81E-12 * var8 * var8 * var8) * age * age
                           + (710 - 0.143 * var8 + 9.63E-6 * var8 * var8 - 2.16E-10 * var8 * var8 * var8) * age
                           + (-4093 + 0.827 * var8 - 5.51E-5 * var8 * var8 - 1.22E-9 * var8 * var8 * var8)
                        else
                        (
                           if (var8 < 22000)
                              (-0.0398 + 5.58E-6 * var8 - 2.59E-10 * var8 * var8 + 3.98E-15 * var8 * var8 * var8) * age * age * age
                                 + (2.25 - 3.18E-4 * var8 + 1.5E-8 * var8 * var8 - 2.33E-13 * var8 * var8 * var8) * age * age
                                 + (-24.6 + 0.0034 * var8 - 1.57E-7 * var8 * var8 + 2.43E-12 * var8 * var8 * var8) * age
                                 + (-263 + 0.0459 * var8 - 2.39E-6 * var8 * var8 + 4.3E-11 * var8 * var8 * var8)
                              else
                              (-0.222 + 2.9E-5 * var8 - 1.26E-9 * var8 * var8 + 1.82E-14 * var8 * var8 * var8) * age * age * age
                                 + (4.77 - 6.47E-4 * var8 + 2.92E-8 * var8 * var8 - 4.37E-13 * var8 * var8 * var8) * age * age
                                 + (-6.91 + 0.00147 * var8 - 8.8E-8 * var8 * var8 + 1.61E-12 * var8 * var8 * var8) * age
                                 + (7341 - 0.927 * var8 + 3.92E-5 * var8 * var8 - 5.5E-10 * var8 * var8 * var8)
                        )
                  )
            )
         }

      return var10000
   }

   public override fun toStringGUI(): String {
      return "SM-2"
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
