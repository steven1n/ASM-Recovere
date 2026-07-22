# 精读材料: LaunchingItemWeapon
> 源文件: asm/enums/LaunchingItemWeapon.kt  总行数: 68

## 算法密集方法（1个，建议逐行精读）

### `public data class LaunchingItemWeapon(weaponType: WeaponType) : LaunchingItemWeaponType {`  (行 7-67, 61行)
```kotlin
public data class LaunchingItemWeapon(weaponType: WeaponType) : LaunchingItemWeaponType {
   public open val weaponType: WeaponType

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return true
   }

   public open val color: Int
      public open get() {
         return this.getWeaponType().getColor()
      }


   public open val memberID: Int
      public open get() {
         return 200
            + this.getWeaponType().getMemberID()
         }


   public open val guiString: String
      public open get() {
         return this.getWeaponType().getGuiString()
      }


   init {
      Intrinsics.checkParameterIsNotNull(weaponType, "weaponType")
      super(null)
      this.weaponType = weaponType
   }

   public operator fun component1(): WeaponType {
      return this.getWeaponType()
   }

   public fun copy(
      weaponType: WeaponType = this.getWeaponType()
   ): LaunchingItemWeapon {
      return LaunchingItemWeapon(weaponType)
   }

   public override fun toString(): String {
      return StringBuilder().append("LaunchingItemWeapon(weaponType=").append(this.getWeaponType()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: WeaponType = this.getWeaponType()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is LaunchingItemWeapon
            && Intrinsics.areEqual(this.getWeaponType(), var1 as LaunchingItemWeapon.getWeaponType())
         } else {
         return true
      }
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
