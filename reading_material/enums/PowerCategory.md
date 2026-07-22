# 精读材料: PowerCategory
> 源文件: asm/enums/PowerCategory.kt  总行数: 37

## 算法密集方法（1个，建议逐行精读）

### `public enum class PowerCategory(memberID: Int) {`  (行 4-36, 33行)
```kotlin
public enum class PowerCategory(memberID: Int) {
   Radar,
   Network,
   WeaponMissile,
   WeaponGun,
   Gui;

   public final val memberID: Int
   @JvmStatic
   public PowerCategory.Companion Companion = PowerCategory.Companion(null);

   init {
      this.memberID = memberID
   }

   public companion object {
      public fun getType(ordinal: Byte): PowerCategory {
         var var10000: PowerCategory
         when (ordinal) {
            0 -> var10000 = PowerCategory.Radar
            1 -> var10000 = PowerCategory.Network
            2 -> var10000 = PowerCategory.WeaponMissile
            3 -> var10000 = PowerCategory.WeaponGun
            4 -> var10000 = PowerCategory.Gui
            else -> throw IllegalArgumentException(
                  StringBuilder().append("PowerCategory getType Argument is Illegal : ").append(ordinal).toString()
               ) as java.lang.Throwable
         }

         return var10000
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
