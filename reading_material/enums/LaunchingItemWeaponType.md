# 精读材料: LaunchingItemWeaponType
> 源文件: asm/enums/LaunchingItemWeaponType.kt  总行数: 55

## 算法密集方法（1个，建议逐行精读）

### `public sealed class LaunchingItemWeaponType private constructor() : IColoredText {`  (行 7-54, 48行)
```kotlin
public sealed class LaunchingItemWeaponType private constructor() : IColoredText {
   @JvmStatic
   public LaunchingItemWeaponType.Companion Companion = LaunchingItemWeaponType.Companion(null);

   public abstract fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
   }

   public abstract val memberID: Int

   public abstract val guiString: String

   public open val missileType: LaunchableMissileType?
      public open get() {
         return null
      }


   public open val weaponType: WeaponType?
      public open get() {
         return null
      }


   public companion object {
      public fun getType(memberID: Int): LaunchingItemWeaponType? {
         when (memberID / 100) {
            0 -> return null
            1 -> {
               val typex: LaunchableMissileType = LaunchableMissileType.Companion.getTypeOrNull(memberID % 100)
               if (typex != null) {
                  return LaunchingItemWeaponMissile(typex)
               }
            }
            2 -> {
               val type: WeaponType = WeaponType.Companion.getType((byte)(memberID % 100))
               if (type != null) {
                  return LaunchingItemWeapon(type)
               }
            }
            else -> {}
         }

         throw IllegalArgumentException(
            StringBuilder().append("LaunchingItemWeaponType getType Argument is Illegal : ").append(memberID).append('"').toString()
         ) as java.lang.Throwable
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
