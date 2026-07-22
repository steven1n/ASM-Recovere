# 精读材料: TileAutoWeapon
> 源文件: asm/weapon/TileAutoWeapon.kt  总行数: 123

## 类声明
```
public abstract class TileAutoWeapon : RotateModelTile2, ICableUpdateTile, IGun {
public final var nullTime: Int
internal set

protected final var updateCnt: Int = 5
internal set

public abstract val launcherType: LauncherType
```

## 算法密集方法（1个，建议逐行精读）

### `public data class TargetLongPair<Data extends WeaponEntityData> @JvmOverloads  public constructor(target: Any? = ..., Long: Int = ...) {`  (行 65-121, 57行)
```kotlin
   public data class TargetLongPair<Data extends WeaponEntityData> @JvmOverloads  public constructor(target: Any? = ..., Long: Int = ...) {
      @JvmField
      @Nullable
      public final var target: Any?
         private set

      @JvmField
      public final var Long: Int
         private set

      init {
         this.target = (Data)target
         this.Long = Long
      }

      @JvmOverloads
      fun TargetLongPair(target: Data?) {
         this(target, 0, 2, null)
      }

      @JvmOverloads
      fun TargetLongPair() {
         this(null, 0, 3, null)
      }

      public operator fun component1(): Any? {
         return this.target
      }

      public operator fun component2(): Int {
         return this.Long
      }

      public fun copy(target: Any? = ..., Long: Int = ...): com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair<Any> {
         return TileAutoWeapon.TargetLongPair<>((Data)target, Long)
      }

      public override fun toString(): String {
         return StringBuilder().append("TargetLongPair(target=").append(this.target).append(", Long=").append(this.Long).append(")").toString()
      }

      public override fun hashCode(): Int {
         return (if (this.target != null) this.target.hashCode() else 0) * 31
            + this.Long
         }

      public override operator fun equals(other: Any?): Boolean {
         label23@
         if (this != var1) {
            return var1 is TileAutoWeapon.TargetLongPair
               && Intrinsics.areEqual(this.target, (var1 as TileAutoWeapon.TargetLongPair).target)
               && this.Long == (var1 as TileAutoWeapon.TargetLongPair).Long
            } else {
            return true
         }
      }
   }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `public open get() {` (行25)
- `public fun nullTileUP() {` (行34)
- `public abstract fun addBullet(`is`: ItemStack): Boolean {` (行38)
- `public override fun initEntity() {` (行41)
- `public abstract fun syncDataToClient() {` (行48)
- `open fun TileAutoWeapon() {` (行51)
- `override fun doSomethingPhase() {` (行57)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行61)
