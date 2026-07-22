# 精读材料: MissileLaunchingItemViewOfGunLI
> 源文件: asm/toolStruct/MissileLaunchingItemViewOfGunLI.kt  总行数: 356

## 类声明
```
public class MissileLaunchingItemViewOfGunLI : MissileLaunchingItem {
private final var gunLIId: GunLIId
internal final var tileCD: TileUYK43_CD?
protected open val tag: Int = 2
@JvmStatic
public MissileLaunchingItemViewOfGunLI.Companion Companion = MissileLaunchingItemViewOfGunLI.Companion(null);

```

## 算法密集方法（4个，建议逐行精读）

### `public open get() {`  (行 49-88, 40行)
```kotlin
      public open get() {
         var var3: GunLaunchItemPhase
         run label40@{
            if (this.tileCD != null) {
               val var10000: GunLIController = this.tileCD.getGunLI()
               if (var10000 != null) {
                  val var1: LIContainer = var10000.getContainer()
                  if (var1 != null) {
                     val var2: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(var1, GunLIId.box-impl(this.gunLIId), false, 2, null) as GunLaunchingItem
                     if (var2 != null) {
                        var3 = var2.getPhase()
                        return@label40
                     }
                  }
               }
            }

            var3 = null
         }

         var var4: MissileLaunchItemPhase
         if (var3 == null) {
            var4 = MissileLaunchItemPhase.GunStandBy
         } else {
            when (MissileLaunchingItemViewOfGunLI$WhenMappings.$EnumSwitchMapping$0[var3.ordinal()]) {
               1 -> var4 = MissileLaunchItemPhase.GunStandBy
               2 -> var4 = MissileLaunchItemPhase.GunStandBy
               3 -> var4 = MissileLaunchItemPhase.GunStandBy
               4 -> var4 = MissileLaunchItemPhase.GunFire
               5 -> var4 = MissileLaunchItemPhase.GunHit
               6 -> var4 = MissileLaunchItemPhase.GunHidden
               7 -> var4 = MissileLaunchItemPhase.GunLost
               8 -> var4 = MissileLaunchItemPhase.GunManualFire
               9 -> var4 = MissileLaunchItemPhase.GunManualReady
               else -> throw NoWhenBranchMatchedException()
            }
         }

         return var4
      }
```

### `public open get() {`  (行 97-115, 19行)
```kotlin
      public open get() {
         if (this.tileCD != null) {
            val var10000: GunLIController = this.tileCD.getGunLI()
            if (var10000 != null) {
               val var6: LIContainer = var10000.getContainer()
               if (var6 != null) {
                  val var7: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(var6, GunLIId.box-impl(this.gunLIId), false, 2, null) as GunLaunchingItem
                  if (var7 != null) {
                     val var8: WeaponType = var7.getWeaponType()
                     if (var8 != null) {
                        return LaunchingItemWeapon(var8)
                     }
                  }
               }
            }
         }

         return null as LaunchingItemWeaponType
      }
```

### `public override fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {`  (行 134-193, 60行)
```kotlin
   public override fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {
      val newLI: MissileTarget = this.getTarget()
      val var9: MissileTarget
      if (newLI is MissileTargetPosition) {
         var9 = this.getTarget()
      } else {
         if (newLI !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var9 = MissileTargetEntityClient(newTargetData)
            } else {
               var9 = this.getTarget()
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var9 = var10000
         }
      }

      val var10: MissileLaunchingItemViewOfGunLI = MissileLaunchingItemViewOfGunLI(
         var9,
         this.getMissileId(),
         tileSC.func_145831_w().field_72995_K,
         this.gunLIId,
         null
      )
      val var11: MissileTarget = var10.getTarget()
      if (var11 is MissileTargetPosition) {
         if (Intrinsics.areEqual(var10.getTarget(), this.getTarget()) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between MissileLaunchingItem#").append(MissileId.toString-impl(this.getMissileId())).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var11 is MissileTargetEntity
         && (
            this.getTarget() !is MissileTargetEntity
               || var10.getTarget() as MissileTargetEntity.getTarget().getTrNo()
                  != this.getTarget() as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between LaunchingItem#").append(MissileId.toString-impl(this.getMissileId())).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      var10.setTargetEntityAllyBuff(this.getTargetEntityAllyBuff())
      var10.tileCD = tileSC
      return var10
   }
```

### `public override fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {`  (行 195-209, 15行)
```kotlin
   public override fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {
      val var10000: MissileLaunchingItem
      if (toLI is MissileLaunchingItemViewOfGunLI) {
         val it: MissileLaunchingItemViewOfGunLI = toLI as MissileLaunchingItemViewOfGunLI
         (toLI as MissileLaunchingItemViewOfGunLI).gunLIId = this.gunLIId
         it.tileCD = this.tileCD
         var10000 = toLI
      } else {
         val var8: MissileLaunchingItemViewOfGunLI = MissileLaunchingItemViewOfGunLI(toLI, this.gunLIId, null)
         var8.tileCD = this.tileCD
         var10000 = var8
      }

      return var10000
   }
```

## 简单方法（29个，getter/setter/短方法，折叠）
- `public MissileLaunchingItemViewOfGunLI.Companion Companion = MissileLaunchingItemViewOfGunLI.Companion(null);` (行40)
- `protected open set(value) {` (行90)
- `protected open set(value) {` (行117)
- `protected open get() {` (行124)
- `protected open set(value) {` (行128)
- `public open fun setWeapon(launchingItemWeaponType: LaunchingItemWeaponType): Nothing {` (行211)
- `public open fun setMissile(msType: LaunchableMissileType): Nothing {` (行216)
- `public open fun setMissile(EM1: EntityMissile): Nothing {` (行221)
- `public open fun unsetMissile(): Nothing {` (行226)
- `public open fun setLaunching(): Nothing {` (行231)
- `public open fun setLaunched(EM: EntityMissile): Nothing {` (行236)
- `public open fun setSTARE(): Nothing {` (行241)
- `public open fun destroy(): Nothing {` (行246)
- `public open fun setPhaseDestroy(): Nothing {` (行251)
- `public open fun sePhaseHit(): Nothing {` (行256)
- `public open fun setLost(): Nothing {` (行261)
- `public open fun setHidden(): Nothing {` (行266)
- `public override fun hashCode(): Int {` (行271)
- `public override fun serverTick(cd: TileUYK43_CD) {` (行278)
- `public override operator fun equals(other: Any?): Boolean {` (行282)
- `public override fun toString(): String {` (行290)
- `private fun writeObject(out: ObjectOutputStream) {` (行295)
- `public override fun writeData(out: DataOutput) {` (行309)
- `public override fun toStringWithHash(): String {` (行318)
- `public override fun idAndHash(): String {` (行322)
- `public open fun salvoClone(missileId: MissileId): MissileLaunchingItemViewOfGunLI {` (行326)
- `fun MissileLaunchingItemViewOfGunLI(target: MissileTarget, launchingId: Int, isRemote: Boolean, gunLIId: Int) {` (行332)
- `fun MissileLaunchingItemViewOfGunLI(base: MissileLaunchingItem, gunLIId: Int) {` (行337)
- `public fun readDataMain(input: DataInput): MissileLaunchingItemViewOfGunLI {` (行342)
