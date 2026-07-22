# 精读材料: GunLaunchingItem
> 源文件: asm/toolStruct/GunLaunchingItem.kt  总行数: 384

## 类声明
```
public class GunLaunchingItem private constructor(gunLIId: GunLIId,
phase: GunLaunchItemPhase,
target: MissileTarget,
weaponType: WeaponType? = ...,
manualFiringPlayer: EntityPlayer? = ...,
gunPos: Vec3I? = ...,
isRemote: Boolean
) :
```

## 算法密集方法（5个，建议逐行精读）

### `public final get() {`  (行 65-79, 15行)
```kotlin
      public final get() {
         val var1: MissileTarget = this.getTarget()
         val var10000: Vec3D
         if (var1 is MissileTargetEntity) {
            var10000 = this.getTarget() as MissileTargetEntity.getTarget().getEntityPos()
         } else {
            if (var1 !is MissileTargetPosition) {
               throw NoWhenBranchMatchedException()
            }

            var10000 = this.getTarget() as MissileTargetPosition.getTarget()
         }

         return var10000
      }
```

### `public fun gun(tileCD: TileUYK43_CD): TileNavalGun? {`  (行 82-102, 21行)
```kotlin
   public fun gun(tileCD: TileUYK43_CD): TileNavalGun? {
      val var4: java.util.Iterator = tileCD.getTileNavGuns().iterator()

      var var10000: Any
      while (true) {
         if (var4.hasNext()) {
            val `element$iv`: Any = var4.next()
            if (!Intrinsics.areEqual(KotlinUtil.getVec(`element$iv` as TileNavalGun), this.gunPos)) {
               continue
            }

            var10000 = `element$iv`
            break
         }

         var10000 = null
         break
      }

      return var10000 as TileNavalGun
   }
```

### `public fun setWorldSwap(tileSC: TileUYK43_CD): GunLaunchingItem {`  (行 124-175, 52行)
```kotlin
   public fun setWorldSwap(tileSC: TileUYK43_CD): GunLaunchingItem {
      val newLI: MissileTarget = this.getTarget()
      val var7: MissileTarget
      if (newLI is MissileTargetPosition) {
         var7 = this.getTarget()
      } else {
         if (newLI !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var7 = MissileTargetEntityClient(newTargetData)
            } else {
               var7 = this.getTarget()
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.getTarget() as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var7 = var10000
         }
      }

      val var8: GunLaunchingItem = GunLaunchingItem.copy-z9c0goE$default(this, 0, null, var7, null, null, null, tileSC.func_145831_w().field_72995_K, 59, null)
      val var9: MissileTarget = var8.getTarget()
      if (var9 is MissileTargetPosition) {
         if (Intrinsics.areEqual(var8.getTarget(), this.getTarget()) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between GunLaunchingItem#").append(GunLIId.toString-impl(this.gunLIId)).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var9 is MissileTargetEntity
         && (
            this.getTarget() !is MissileTargetEntity
               || var8.getTarget() as MissileTargetEntity.getTarget().getTrNo()
                  != this.getTarget() as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between GunLaunchingItem#").append(GunLIId.toString-impl(this.gunLIId)).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      return var8
   }
```

### `public fun isTracking(): Boolean {`  (行 225-239, 15行)
```kotlin
   public fun isTracking(): Boolean {
      val var1: MissileTarget = this.getTarget()
      val var10000: Boolean
      if (var1 is MissileTargetEntity) {
         var10000 = this.getTarget() as MissileTargetEntity.getTarget().getStatus().isVisibleFromRadar()
      } else {
         if (var1 !is MissileTargetPosition) {
            throw NoWhenBranchMatchedException()
         }

         var10000 = true
      }

      return var10000
   }
```

### `public fun readData(input: DataInput): GunLaunchingItem {`  (行 366-381, 16行)
```kotlin
      public fun readData(input: DataInput): GunLaunchingItem {
         return GunLaunchingItem(
            InlineTypesKt.readGunLIId(input),
            GunLaunchItemPhase.Companion.getType(input.readByte()),
            MissileTarget.Companion.readData(input),
            WeaponType.Companion.getTypeOrNull(input.readByte()),
            null,
            if (input.readBoolean())
               UtilKt.readVec3I(input)
               else
               null,
            true,
            16,
            null
         )
      }
```

## 简单方法（28个，getter/setter/短方法，折叠）
- `public final get() {` (行58)
- `private inline fun printMk() {` (行104)
- `private fun checkNextPhase(value: GunLaunchItemPhase) {` (行111)
- `public fun standByWith(launchingItemWeaponType: WeaponType): GunLaunchingItem {` (行190)
- `public fun ready(): GunLaunchingItem {` (行194)
- `public fun fired(gun: TileNavalGun): GunLaunchingItem {` (行198)
- `public fun setPhaseHit(): GunLaunchingItem {` (行202)
- `public fun setHidden(): GunLaunchingItem {` (行209)
- `public fun setLost(): GunLaunchingItem {` (行213)
- `public fun manualFire(manualFiringPlayer: EntityPlayer?): GunLaunchingItem {` (行217)
- `public fun manualReady(manualFiringPlayer: EntityPlayer?, gun: TileNavalGun): GunLaunchingItem {` (行221)
- `public override fun hashCode(): Int {` (行241)
- `public fun serverTick(cd: TileUYK43_CD) {` (行248)
- `public open get() {` (行261)
- `public open get() {` (行267)
- `public open get() {` (行273)
- `public override operator fun equals(other: Any?): Boolean {` (行278)
- `public override fun toString(): String {` (行286)
- `private fun writeObject(out: ObjectOutputStream) {` (行291)
- `public fun writeData(out: DataOutput) {` (行305)
- `public fun toStringWithHash(): String {` (行316)
- `public fun idAndHash(): String {` (行320)
- `fun GunLaunchingItem(targetEntity: ServerRadarEntityData, id: Int) {` (行339)
- `fun GunLaunchingItem(targetEntity: ClientRadarEntityData, id: Int) {` (行343)
- `fun GunLaunchingItem(targetPos: Vec3D, id: Int, isRemote: Boolean) {` (行347)
- `fun GunLaunchingItem(target: MissileTarget, id: Int, isRemote: Boolean) {` (行351)
- `public constructor(launchingItem: GunLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {` (行355)
- `override fun clone() {` (行359)
