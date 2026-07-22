# 精读材料: TileNavalGun
> 源文件: asm/weapon/TileNavalGun.kt  总行数: 703

## 类声明
```
public abstract class TileNavalGun : TileAutoWeapon, IPowerControlledByUser, IYawRange, IPitchRange {
public final var gunNetwork: IGunNetwork
internal set

public final var gunLong: Double
```

## 算法密集方法（6个，建议逐行精读）

### `public open set(power) {`  (行 104-123, 20行)
```kotlin
      public open set(power) {
         if (this.field_145850_b.field_72995_K) {
            this.power = power
         } else {
            if (!power) {
               this.power = power
            } else {
               if (!this.isConectedGunFCS()) {
                  this.power = false
                  throw PowerCantChangeException(
                     StringBuilder().append("Please Connect ").append(this.getFcsType()).append('!').toString()
                  ) as java.lang.Throwable
               }

               this.power = power
            }

            PacketHandlerASM.sendPacketAll(PowerMessage(this, this.getPower()))
         }
      }
```

### `private final get() {`  (行 178-192, 15行)
```kotlin
      private final get() {
         if (this.actsTileUYK43CD != null) {
            return this.actsTileUYK43CD
         } else {
            val var10000: TileUYK44GunFCS = this.uykPort.getOtherPeer() as TileUYK44GunFCS
            if (var10000 != null) {
               val var1: IGunController = var10000.getController()
               if (var1 != null) {
                  return var1.getUyk43Cd()
               }
            }

            return null
         }
      }
```

### `public final get() {`  (行 196-225, 30行)
```kotlin
      public final get() {
         if (this.gunLIId == null) {
            return null
         } else {
            var var5: GunLaunchingItem
            run label30@{
               val id: Int = this.gunLIId.unbox-impl()
               val var10000: TileUYK43_CD = this.tileUYK43CD
               if (var10000 != null) {
                  val var3: GunLIController = var10000.getGunLI()
                  if (var3 != null) {
                     val var4: LIContainer = var3.getContainer()
                     if (var4 != null) {
                        var5 = LIContainer.getLaunchingItemByItemId$default(var4, GunLIId.box-impl(id), false, 2, null) as GunLaunchingItem
                        return@label30
                     }
                  }
               }

               var5 = null
            }

            if (var5 == null) {
               this.setGunLIId-xJElf_c(null as GunLIId)
               return null
            } else {
               return var5
            }
         }
      }
```

### `override fun func_145845_h() {`  (行 275-467, 193行)
```kotlin
   override fun func_145845_h() {
      this.tryInitEntity()
      this.operatingMode = TileNavalGun.OperatingMode.ManualTarget
      if (this.gunLong > 0) {
         this.gunLong -= 0.04
         if (this.gunLong < 0.3 && this.reloading) {
            this.field_145850_b.func_72908_a((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5, "aegissystemmod:oto_reload", 4.0F, 1.0F)
            if (!this.field_145850_b.field_72995_K) {
               this.field_145850_b.func_72838_d(this.makeCartridge())
            }

            this.reloading = false
         }
      }

      if (this.field_145850_b.field_72995_K) {
         if (this.getPower()) {
            this.spawnCoolingWaterParticle()
         }
      } else {
         val tileUYK43CD: TileUYK43_CD = this.tileUYK43CD
         if (this.getPower()
            && tileUYK43CD != null
            && this.getTileFCSBase()
               != null) {
            when (TileNavalGun$WhenMappings.$EnumSwitchMapping$0[this.operatingMode.ordinal()]) {
               1 -> {
                  if (this.getPower()
                     && this.getTileFCSBase()
                        != null
                     && tileUYK43CD.getRadarEnabled()) {
                     val var58: EntityRadar = EntityRadar.INSTANCE
                     val var10002: TileAutoWeapon = this
                     val var59: WeaponRadarEntityData = this.getTargetLongPair()
                        .target as WeaponRadarEntityData
                     val var10004: Double = this.getBulletSpeed()
                     val var10005: Int = this.getMaxTime()
                     val var10006: AngleRange = this.getPitchRange()
                     val var10007: AngleRange = this.getYawRangeReal()
                     val var10008: Boolean = this.targetUpdateCnt >= 5
                     val var32: java.lang.Iterable = tileUYK43CD.getErAccess().getEntityList()
                     val var43: java.util.Collection = ArrayList()
                     val var49: java.util.Iterator = var32.iterator()

                     while (var49.hasNext()) {
                        val var50: Any = var49.next()
                        if (var50 is SingleServerRadarEntityData) {
                           var43.add(var50)
                        }
                     }

                     this.setTargetLongPair(var58.autoWeaponRadarForOto(var10002, var59, var10004, var10005, var10006, var10007, var10008, var43 as java.util.List))
                     if (this.targetUpdateCnt++ >= 5) {
                        this.targetUpdateCnt = 0
                     }

                     val var54: WeaponRadarEntityData = this.getTargetLongPair()
                        .target as WeaponRadarEntityData
                     if (var54 != null) {
                        val var55: TileGunFCSBase = this.getTileFCSBase()
                        if ((
                              if (var55 != null)
                                 Boolean.valueOf(var55.addTerm(var54))
                                 else
                                 null
                           )
                           != null) {
                           break
                        }
                     }

                     this.initTarget()
                  } else {
                     this.initTarget()
                  }
               }
               2 -> {
                  if (this.getTileFCSBase()
                     == null) {
                     this.initTarget()
                     this.setPower(false)
                  } else {
                     val var31: MissileTarget = this.getManualTarget()
                     if (var31 == null) {
                        this.initTarget()
                     } else if (var31 is MissileTargetEntityServer) {
                        val manualTargetPosition: ServerRadarEntityData = var31.asServer().getTarget()
                        if (manualTargetPosition.getStatus().isVisibleFromRadar()) {
                           val tX: Pair = tileUYK43CD.updateGunTargetPoint(this, manualTargetPosition)
                           if (tX != null) {
                              val posSpeed: PosSpeed = tX.component1() as PosSpeed
                              val tY: Int = tX.component2() as java.lang.Number.intValue()
                              val var10000: TileAutoWeapon.TargetLongPair = this.getTargetLongPair()
                              val var10001: WeaponRadarEntityData = WeaponRadarEntityData
                              val var10003: ServerRadarEntityData = tileUYK43CD.getErAccess().getEntityDataFromTrack(manualTargetPosition.getTrNo())
                              if (var10003 == null) {
                                 Intrinsics.throwNpe()
                              }

                              var10001./* $VF: Unable to resugar constructor */<init>(var10003)
                              var10000.target = (Data)(var10001 as WeaponEntityData)
                              this.getTargetLongPair()
                                 .Long = tY + 20
                              val var48: Double = posSpeed.getTargetPosX()
                                 - (this.field_145851_c + 0.5)
                                 val tYx: Double = posSpeed.getTargetPosY()
                                 - (
                                    this.field_145848_d
                                       + this.getGunHeight()
                                 )
                                 val tZ: Double = posSpeed.getTargetPosZ()
                                 - (this.field_145849_e + 0.5)
                                 if (!this.setTYP(Math.toDegrees(Math.atan2(tZ, var48)), Math.toDegrees(Math.atan2(tYx, Math.sqrt(var48 * var48 + tZ * tZ))))) {
                                 this.setRotateONOFFSer(true)
                              }

                              val var51: TileGunFCSBase = this.getTileFCSBase()
                              if (var51 != null) {
                                 val var56: WeaponEntityData = this.getTargetLongPair()
                                    .target
                                 if (var56 == null) {
                                    Intrinsics.throwNpe()
                                 }

                                 var51.addTerm(var56)
                              }
                           } else {
                              val var52: TileGunFCSBase = this.getTileFCSBase()
                              if (var52 != null) {
                                 var52.removeTargetEntity()
                              }
                           }
                        } else {
                           val var53: LIContainer = tileUYK43CD.getGunLI().getContainer()
                           val var57: GunLaunchingItem = this.getLi()
                           if (var57 == null) {
                              Intrinsics.throwNpe()
                           }

                           LIContainer.replaseLaunchingItem$default(var53, var57.setHidden(), false, 2, null)
                           this.setGunLIId-xJElf_c(null as GunLIId)
                        }
                     } else if (var31 is MissileTargetPosition) {
                        val var35: Vec3D = var31.asPosition().getTarget()
                        this.getTargetLongPair()
                           .Long = this.getMaxTime()
                        val var39: Double = var35.x - (this.field_145851_c + 0.5)
                        if (!this.setTYP(Math.toDegrees(Math.atan2(var35.z - ((double)this.field_145849_e + 0.5), var35.x - ((double)this.field_145851_c + 0.5))), Math.toDegrees(Math.atan2(var35.y
                                    - (
                                       (double)this.field_145848_d
                                          + this.getGunHeight()
                                    ), Math.sqrt(var39 * var39 + (var35.z - ((double)this.field_145849_e + 0.5)) * (var35.z - ((double)this.field_145849_e + 0.5))))))) {
                           this.setRotateONOFFSer(true)
                        }
                     } else if (var31 is MissileTargetEntityClient) {
                        throw IllegalStateException(
                           "invalid path".toString()
                        ) as java.lang.Throwable
                     }
                  }
               }
               3 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
               else -> {}
            }
         } else {
            this.initTarget()
            if (this.getPower()) {
               this.setPower(false)
            }
         }
      }

      super.func_145845_h()
      if (this.getPower()
         && !this.field_145850_b.field_72995_K
         && this.canLaunching()
         && this.canHitLaunch()) {
         if (this.getTargetLongPair()
                  .target
               != null
            || this.getManualTarget()
               != null) {
            this.tryFire()
         } else if (this.getRotateONOFF()) {
            this.setRotateONOFFSer(false)
         }
      }

      if (this.fireTime > 0) {
         val var30: Int = this.fireTime
         this.fireTime += -1
      }
   }
```

### `public fun tryFire() {`  (行 469-558, 90行)
```kotlin
   public fun tryFire() {
      if (!(
            Math.abs(this.getTangPitch()
                     - this.getAngPitch())
               >= 15.0
         )
         && !(
            Math.abs(this.getTangYaw()
                     - this.getAngYaw())
               >= 15.0
         )) {
         var var10000: GunLaunchingItem = this.getLi()
         if ((
               if (var10000 != null)
                  var10000.getPhase()
                  else
                  null
            )
            != GunLaunchItemPhase.Ready) {
            var10000 = this.getLi()
            if ((
                  if (var10000 != null)
                     var10000.getPhase()
                     else
                     null
               )
               != GunLaunchItemPhase.ManualReady) {
               val var9: EntityWeaponBase = this.makeBulletEntity(this.getTargetLongPair()
                     .Long)
               val it: MissileTarget = this.getManualTarget()
               var var15: MissileTarget = it
               if (it !is MissileTargetEntityServer) {
                  var15 = null
               }

               run label63@{
                  val var16: MissileTargetEntityServer = var15 as MissileTargetEntityServer
                  if (var15 as MissileTargetEntityServer != null) {
                     val var17: ServerRadarEntityData = var16.getTarget()
                     if (var17 != null) {
                        val var10001: World = this.field_145850_b
                        val var18: java.util.List = var17.realEntities(var10001)
                        if (var18 != null) {
                           var19 = CollectionsKt.toSet(var18)
                           return@label63
                        }
                     }
                  }

                  var19 = null
               }

               if (var19 != null) {
                  val var20: TileUYK43_CD = this.tileUYK43CD
                  if (var20 == null) {
                     Intrinsics.throwNpe()
                  }

                  if (this.gunLIId == null) {
                     Intrinsics.throwNpe()
                  }

                  val var13: Int = this.gunLIId.unbox-impl()
                  EntityHitEventHandler.INSTANCE.addHandler(var9, { target: Entity ->
                        Logger.info(StringBuilder().append("EntityHitEventHandler called for: ").append(target).toString())
                        if (targetEntities.contains(target)) {
                           val var10000: GunLaunchingItem = LIContainer.getLaunchingItemByItemId$default(tileUYK43CD.getGunLI().getContainer(), GunLIId.box-impl(gunLIId), false, 2, null) as GunLaunchingItem
                           if (var10000 == null) {
                              `$this$addHandler`.close()
                              return
                           }

                           LIContainer.replaseLaunchingItem$default(tileUYK43CD.getGunLI().getContainer(), var10000.setPhaseHit(), false, 2, null)
                           `$this$addHandler`.close()
                        }
                     } as Function2)
               }

               this.field_145850_b.func_72838_d(var9)
               var9.firstUpdate(3)
               this.fire()
               this.field_145850_b.func_72908_a((double)this.field_145851_c + 0.5, (double)this.field_145848_d + 0.5, (double)this.field_145849_e + 0.5, "aegissystemmod:oto_launch", 7.0F, 1.0F)
               this.sendToLoadingPlayers(PacketHandlerASM.INSTANCE, GunMessage(this))
               return
            }
         }

         return
      }
   }
```

### `public fun canHitLaunch(): Boolean {`  (行 563-600, 38行)
```kotlin
   public fun canHitLaunch(): Boolean {
      if (this.isAngOK()) {
         when (TileNavalGun$WhenMappings.$EnumSwitchMapping$1[this.operatingMode.ordinal()]) {
            1 -> return true
            2 -> {
               val var8: MissileTarget = this.getManualTarget()
               if (var8 is MissileTargetEntityServer) {
                  val var10: ServerRadarEntityData = var8.asServer().getTarget()
                  return this.field_145850_b.func_72933_a(Vec3.func_72443_a((double)this.field_145851_c + 0.5, (double)this.field_145848_d
                              + this.getGunHeight(), (double)this.field_145849_e + 0.5), Vec3.func_72443_a(var10.getEntityX(), var10.getEntityY()
                              + (double)(
                                 var10.getEntityHeight()
                                    / (float)2
                              ), var10.getEntityZ()))
                     == null
                  }

               if (var8 is MissileTargetPosition) {
                  return this.field_145850_b.func_72933_a(Vec3.func_72443_a((double)this.field_145851_c + 0.5, (double)this.field_145848_d
                              + this.getGunHeight(), (double)this.field_145849_e + 0.5), var8.asPosition().getTarget().toVec3())
                     == null
                  }

               if (var8 is MissileTargetEntityClient) {
                  throw IllegalStateException(
                     "illegal path".toString()
                  ) as java.lang.Throwable
               }

               break
            }
            3 -> throw NotImplementedError(null, 1, null) as java.lang.Throwable
            else -> {}
         }
      }

      return false
   }
```

## 简单方法（31个，getter/setter/短方法，折叠）
- `protected final set(<set-?>) {` (行66)
- `protected final set(<set-?>) {` (行72)
- `protected open var targetLongPair: TargetLongPair<WeaponRadarEntityData> = TileAutoWeapon.TargetLongPair(null, 0, 3, null)` (行83)
- `public final set(value) {` (行93)
- `public abstract fun makeBulletEntity(limit: Int): EntityWeaponBase {` (行129)
- `public abstract fun makeCartridge(): EntityWeaponBase {` (行132)
- `public abstract fun canChargeType(item: Item): Boolean {` (行135)
- `public abstract fun getSenderName(): IChatComponent {` (行138)
- `public final get() {` (行160)
- `public open get() {` (行166)
- `public open get() {` (行172)
- `public final get() {` (行229)
- `open fun func_145843_s() {` (行238)
- `public override fun initEntity() {` (行244)
- `private fun initTarget() {` (行256)
- `public open get() {` (行270)
- `public abstract fun canLaunching(): Boolean {` (行560)
- `public abstract fun spawnCoolingWaterParticle() {` (行602)
- `public abstract override fun fire() {` (行605)
- `public override fun canChangePower(): Boolean {` (行608)
- `public open get() {` (行620)
- `public final get() {` (行626)
- `public abstract fun getRenderBoundingBox(): AxisAlignedBB {` (行633)
- `public fun isDataConnectMeta(meta: Int): Boolean {` (行636)
- `override fun func_145839_a(compound: NBTTagCompound) {` (行640)
- `override fun func_145841_b(compound: NBTTagCompound) {` (行649)
- `public open fun getDescriptionPacket(): S35PacketUpdateTileEntity {` (行654)
- `public open fun onDataPacket(net: NetworkManager, pkt: S35PacketUpdateTileEntity) {` (行663)
- `open fun TileNavalGun() {` (行669)
- `override fun getPowerName(): java.lang.String {` (行678)
- `public enum class FCSType(_name: String) {` (行682)
