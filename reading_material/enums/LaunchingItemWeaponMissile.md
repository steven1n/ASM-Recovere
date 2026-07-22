# 精读材料: LaunchingItemWeaponMissile
> 源文件: asm/enums/LaunchingItemWeaponMissile.kt  总行数: 99

## 算法密集方法（1个，建议逐行精读）

### `public data class LaunchingItemWeaponMissile(missileType: LaunchableMissileType) : LaunchingItemWeaponType {`  (行 6-98, 93行)
```kotlin
public data class LaunchingItemWeaponMissile(missileType: LaunchableMissileType) : LaunchingItemWeaponType {
   public open val missileType: LaunchableMissileType

   public override fun canUseFor(launchingItem: MissileLaunchingItem): Boolean {
      return this.getMissileType().canUseFor(launchingItem)
   }

   public open val color: Int
      public open get() {
         val var1: LaunchableMissileType = this.getMissileType()
         val var10000: Int
         if (Intrinsics.areEqual(var1, MissileTypeESSM.INSTANCE)) {
            var10000 = colorForESSM
         } else if (Intrinsics.areEqual(var1, MissileTypeSM2.INSTANCE)) {
            var10000 = colorForSM2
         } else if (Intrinsics.areEqual(var1, MissileTypeTcTM.INSTANCE)) {
            var10000 = colorForTcTM
         } else if (Intrinsics.areEqual(var1, MissileTypeVLA.INSTANCE)) {
            var10000 = colorForVLA
         } else if (Intrinsics.areEqual(var1, MissileTypeSRBOC.INSTANCE)) {
            var10000 = colorForSRBOC
         } else if (Intrinsics.areEqual(var1, MissileTypeSM3.INSTANCE)) {
            var10000 = colorForSM3
         } else {
            if (!Intrinsics.areEqual(var1, MissileTypeSM2Block4.INSTANCE)) {
               throw NoWhenBranchMatchedException()
            }

            var10000 = colorForSM2Block4
         }

         return var10000
      }


   public open val memberID: Int
      public open get() {
         return 100
            + this.getMissileType().getMemberID()
         }


   public open val guiString: String
      public open get() {
         return this.getMissileType().toString()
      }


   init {
      Intrinsics.checkParameterIsNotNull(missileType, "missileType")
      super(null)
      this.missileType = missileType
   }

   public operator fun component1(): LaunchableMissileType {
      return this.getMissileType()
   }

   public fun copy(
      missileType: LaunchableMissileType = this.getMissileType()
   ): LaunchingItemWeaponMissile {
      return LaunchingItemWeaponMissile(missileType)
   }

   public override fun toString(): String {
      return StringBuilder().append("LaunchingItemWeaponMissile(missileType=").append(this.getMissileType()).append(")").toString()
   }

   public override fun hashCode(): Int {
      val var10000: LaunchableMissileType = this.getMissileType()
      return if (var10000 != null) var10000.hashCode() else 0
   }

   public override operator fun equals(other: Any?): Boolean {
      label21@
      if (this != var1) {
         return var1 is LaunchingItemWeaponMissile
            && Intrinsics.areEqual(this.getMissileType(), var1 as LaunchingItemWeaponMissile.getMissileType())
         } else {
         return true
      }
   }

   public companion object {
      public final val colorForESSM: Int
      public final val colorForSM2: Int
      public final val colorForSM2Block4: Int
      public final val colorForSM3: Int
      public final val colorForSRBOC: Int
      public final val colorForTcTM: Int
      public final val colorForVLA: Int
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
