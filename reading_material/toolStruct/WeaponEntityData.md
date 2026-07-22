# 精读材料: WeaponEntityData
> 源文件: asm/toolStruct/WeaponEntityData.kt  总行数: 43

## 算法密集方法（1个，建议逐行精读）

### `public sealed class WeaponEntityData private constructor() {`  (行 5-42, 38行)
```kotlin
public sealed class WeaponEntityData private constructor() {
   public final val pos: Vec3D
      public final get() {
         return Vec3D(
            this.getPosX(),
            this.getPosY(),
            this.getPosZ()
         )
      }


   public abstract val posX: Double

   public abstract val posY: Double

   public abstract val posZ: Double

   public abstract val height: Float

   public abstract val lastTickPosX: Double

   public abstract val lastTickPosY: Double

   public abstract val lastTickPosZ: Double

   public abstract val prevPosX: Double

   public abstract val prevPosY: Double

   public abstract val prevPosZ: Double

   public abstract val entityString: String

   public abstract val isDead: Boolean

   public abstract fun canAttackWithItem(): Boolean {
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
