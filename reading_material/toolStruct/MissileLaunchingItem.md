# 精读材料: MissileLaunchingItem
> 源文件: asm/toolStruct/MissileLaunchingItem.kt  总行数: 598

## 类声明
```
public open class MissileLaunchingItem : Serializable, Cloneable, ILaunchingItemGuiInfo<MissileId> {
public final val missileId: MissileId

public open var phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Add
```

## 算法密集方法（6个，建议逐行精读）

### `private final get() {`  (行 113-127, 15行)
```kotlin
      private final get() {
         var var10000: MissileTargetEntity = this.target
         if (this.target !is MissileTargetEntity) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            return var10000.getTarget()
         } else {
            throw IllegalStateException(
               "target is not entity".toString()
            ) as java.lang.Throwable
         }
      }
```

### `public open fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {`  (行 189-265, 77行)
```kotlin
   public open fun setWorldSwap(tileSC: TileUYK43_CD): MissileLaunchingItem {
      val var9: MissileTarget
      if (this.target is MissileTargetPosition) {
         var9 = this.target
      } else {
         if (this.target !is MissileTargetEntity) {
            throw NoWhenBranchMatchedException()
         }

         if (tileSC.func_145831_w().field_72995_K
            )
          {
            val newTargetData: ClientRadarEntityData = ModAegisSystem.Companion.getProxy().getRadarData().getEntityDataFromTrack(this.target as MissileTargetEntity.getTarget().getTrNo())
            if (newTargetData != null) {
               var9 = MissileTargetEntityClient(newTargetData)
            } else {
               var9 = this.target
            }
         } else {
            val var10000: MissileTargetEntityServer = MissileTargetEntityServer
            val var10002: ServerRadarEntityData = tileSC.getErAccess().getEntityDataFromTrack(this.target as MissileTargetEntity.getTarget().getTrNo())
            if (var10002 == null) {
               Intrinsics.throwNpe()
            }

            var10000./* $VF: Unable to resugar constructor */<init>(var10002)
            var9 = var10000
         }
      }

      val var10: MissileLaunchingItem = if (this is MissileLaunchingItemTcTM)
         MissileLaunchingItemTcTM(
            var9,
            this.missileId,
            tileSC.func_145831_w().field_72995_K,
            null
         )
         else
         MissileLaunchingItem(
            var9,
            this.missileId,
            tileSC.func_145831_w().field_72995_K,
            null
         )
         if (var10.target is MissileTargetPosition) {
         if (Intrinsics.areEqual(var10.target, this.target) xor true) {
            throw IllegalStateException(
               StringBuilder().append("there is difference between MissileLaunchingItem#").append(MissileId.toString-impl(this.missileId)).append(" target on uyk43 C&D and from client.").toString().toString()
            ) as java.lang.Throwable
         }
      } else if (var10.target is MissileTargetEntity
         && (
            this.target !is MissileTargetEntity
               || var10.target as MissileTargetEntity.getTarget().getTrNo()
                  != this.target as MissileTargetEntity.getTarget().getTrNo()
         )) {
         throw IllegalStateException(
            StringBuilder().append("there is difference between LaunchingItem#").append(MissileId.toString-impl(this.missileId)).append(" target on uyk43 C&D and from client.").toString().toString()
         ) as java.lang.Throwable
      }

      var10.setPhase(this.getPhase())
      var10.targetEntityAllyBuff = this.targetEntityAllyBuff
      var10.setLaunchingItemWeaponType(this.getLaunchingItemWeaponType())
      var10.setEntityMissileId(this.getEntityMissileId())
      var10.isRecommendingFire = this.isRecommendingFire
      if (var10 is MissileLaunchingItemTcTM) {
         val var17: MissileLaunchingItemTcTM = var10 as MissileLaunchingItemTcTM
         if (this == null) {
            throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.MissileLaunchingItemTcTM")
         }

         var17.setWaypoints(this as MissileLaunchingItemTcTM.getWaypoints())
      }

      return var10
   }
```

### `public open fun destroy() {`  (行 318-337, 20行)
```kotlin
   public open fun destroy() {
      if (this.missile != null) {
         if (ASMDebug.INSTANCE.getMissileChatLogEnabled()) {
            val var10000: Tool = Tool.INSTANCE
            val var10001: StringBuilder = StringBuilder().append("MissileItem")
            if (this.missile == null) {
               Intrinsics.throwNpe()
            }

            var10000.sendChatMessage(var10001.append(MissileId.toString-impl(this.missile.getMissileID())).append(" Manual destroy!").toString())
         }

         if (this.missile == null) {
            Intrinsics.throwNpe()
         }

         this.missile.explodeAndDeadDestroy()
         this.missile = null as EntityMissile
      }
   }
```

### `public open fun serverTick(cd: TileUYK43_CD) {`  (行 379-412, 34行)
```kotlin
   public open fun serverTick(cd: TileUYK43_CD) {
      val isRecommendingFireOld: Boolean = this.isRecommendingFire
      val phaseOld: MissileLaunchItemPhase = this.getPhase()
      if (this.getPhase() === MissileLaunchItemPhase.Standby
         && this.target is MissileTargetEntityServer
         && this.getMissileType() is LaunchableMissileType
         && this.target as MissileTargetEntityServer.getTarget().getAlly() === Ally.Enemy
         && this.target as MissileTargetEntityServer.getTarget().getStatus().isVisibleFromRadar()) {
         val missile: ServerRadarEntityData = this.target as MissileTargetEntityServer.getTarget()
         this.checkRecommendFireTickRunner.getOrInit(TickRunnerKt.TickRunner({
                     return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
                  } as Function2)) as ITickRunner.doTick()
      } else {
         this.checkRecommendFireTickRunner.reset()
         this.isRecommendingFire = false
      }

      val var7: EntityMissile = this.missile
      if (SetsKt.setOf(arrayOf(MissileLaunchItemPhase.Flying, MissileLaunchItemPhase.Hidden)).contains(this.getPhase())
         && var7 != null) {
         val var8: SingleServerRadarEntityData = cd.getErAccess().getEntityDataFromEntity(var7.func_145782_y(), false)
         if (var8 == null) {
            this.setLost()
         } else if (!var8.getVisibleSystems().contains(KotlinUtil.getVec(cd))) {
            this.setHidden()
         }
      }

      if (isRecommendingFireOld != this.isRecommendingFire
         || phaseOld
            != this.getPhase()) {
         cd.upLLI(this)
      }
   }
```

### `public fun readData(input: DataInput): MissileLaunchingItem {`  (行 556-574, 19行)
```kotlin
      public fun readData(input: DataInput): MissileLaunchingItem {
         val tag: Int = input.readByte()
         val var10000: MissileLaunchingItem
         if (tag == 0) {
            var10000 = MissileLaunchingItem.Companion.readDataMain(input)
         } else if (tag == 1) {
            var10000 = MissileLaunchingItemTcTM.Companion.readDataMain(input)
         } else {
            if (tag != 2) {
               throw IllegalStateException(
                  StringBuilder().append("invalid tag: ").append(tag).toString().toString()
               ) as java.lang.Throwable
            }

            var10000 = MissileLaunchingItemViewOfGunLI.Companion.readDataMain(input)
         }

         return var10000
      }
```

### `public fun readDataMain(input: DataInput): MissileLaunchingItem {`  (行 576-595, 20行)
```kotlin
      public fun readDataMain(input: DataInput): MissileLaunchingItem {
         val type: LaunchingItemWeaponType = LaunchingItemWeaponType.Companion.getType(input.readInt())
         val id: Int = InlineTypesKt.readMissileId(input)
         val phase: MissileLaunchItemPhase = MissileLaunchItemPhase.Companion.getType(input.readByte())
         val targetEntityAllyBuff: Ally = Ally.Companion.getFFFromInt(input.readByte())
         val entityMissileId: Int = input.readInt()
         val isRecommendingFire: Boolean = input.readBoolean()
         val var9: MissileLaunchingItem = MissileLaunchingItem(
            MissileTarget.Companion.readData(input),
            id,
            true,
            null
         )
         var9.setPhase(phase)
         var9.setTargetEntityAllyBuff(targetEntityAllyBuff)
         var9.setLaunchingItemWeaponType(type)
         var9.setEntityMissileId(entityMissileId)
         var9.setRecommendingFire(isRecommendingFire)
         return var9
      }
```

## 简单方法（42个，getter/setter/短方法，折叠）
- `protected open set(value) {` (行46)
- `protected final set(<set-?>) {` (行65)
- `protected open set(<set-?>) {` (行71)
- `protected final set(<set-?>) {` (行88)
- `public MissileLaunchingItem.Companion Companion = MissileLaunchingItem.Companion(null);` (行104)
- `public final get() {` (行131)
- `public fun getMissileTrNo(erAccess: ServerEntityRadarAccess): Int {` (行144)
- `public final get() {` (行153)
- `public final get() {` (行160)
- `public final get() {` (行166)
- `private inline fun printMk() {` (行182)
- `public fun setTab(ally: Ally) {` (行267)
- `public open fun setWeapon(launchingItemWeaponType: LaunchingItemWeaponType) {` (行271)
- `public open fun setMissile(msType: LaunchableMissileType) {` (行280)
- `public open fun setMissile(EM1: EntityMissile) {` (行284)
- `public open fun unsetMissile() {` (行288)
- `public open fun setLaunching() {` (行293)
- `public open fun setLaunched(EM: EntityMissile) {` (行297)
- `public open fun setSTARE() {` (行307)
- `public open fun updateToLI(toLI: MissileLaunchingItem): MissileLaunchingItem {` (行311)
- `public open fun setPhaseDestroy() {` (行339)
- `public open fun sePhaseHit() {` (行343)
- `public open fun setLost() {` (行349)
- `public open fun setHidden() {` (行353)
- `public fun isTracking(): Boolean {` (行357)
- `public override fun hashCode(): Int {` (行372)
- `public override operator fun equals(other: Any?): Boolean {` (行414)
- `public override fun toString(): String {` (行422)
- `private fun writeObject(out: ObjectOutputStream) {` (行427)
- `public open fun writeData(out: DataOutput) {` (行441)
- `public open fun toStringWithHash(): String {` (行456)
- `public open fun idAndHash(): String {` (行460)
- `public open fun salvoClone(missileId: MissileId): MissileLaunchingItem {` (行464)
- `public open get() {` (行476)
- `public open get() {` (行482)
- `public open get() {` (行488)
- `fun MissileLaunchingItem(targetEntity: ServerRadarEntityData, launchingId: Int, isRemote: Boolean) {` (行493)
- `fun MissileLaunchingItem(targetEntity: ClientRadarEntityData, launchingId: Int, isRemote: Boolean) {` (行505)
- `fun MissileLaunchingItem(target: MissileTarget, missileId: Int, isRemote: Boolean) {` (行517)
- `fun MissileLaunchingItem(TargetPos: Vec3D, missileId: Int, isRemote: Boolean) {` (行528)
- `public constructor(launchingItem: MissileLaunchingItem) : Intrinsics.checkParameterIsNotNull(launchingItem, "launchingItem") {` (行539)
- `override fun clone() {` (行551)
