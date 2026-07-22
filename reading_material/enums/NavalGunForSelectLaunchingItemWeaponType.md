# 精读材料: NavalGunForSelectLaunchingItemWeaponType
> 源文件: asm/enums/NavalGunForSelectLaunchingItemWeaponType.kt  总行数: 34

## 算法密集方法（1个，建议逐行精读）

### `public object NavalGunForSelectLaunchingItemWeaponType : LaunchingItemWeaponType() {`  (行 6-33, 28行)
```kotlin
public object NavalGunForSelectLaunchingItemWeaponType : LaunchingItemWeaponType() {
   @JvmStatic
   public NavalGunForSelectLaunchingItemWeaponType INSTANCE = NavalGunForSelectLaunchingItemWeaponType();

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return true
   }

   public open val memberID: Int
      public open get() {
         throw IllegalStateException(
            "serialize not implemented".toString()
         ) as java.lang.Throwable
      }


   public open val guiString: String
      public open get() {
         return "NavalGun"
      }


   public open val color: Int
      public open get() {
         return 0
      }

}
```

## 简单方法（0个，getter/setter/短方法，折叠）
