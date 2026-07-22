package com.gitlab.minecraft_defense_force.asm.weapon

import com.gitlab.minecraft_defense_force.asm.EntityHitEventHandler
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.TickEventManager
import com.gitlab.minecraft_defense_force.asm.acts.IGunNetwork
import com.gitlab.minecraft_defense_force.asm.cable.MasterPort
import com.gitlab.minecraft_defense_force.asm.cable.PortsContainer
import com.gitlab.minecraft_defense_force.asm.cable.SignalKind
import com.gitlab.minecraft_defense_force.asm.enums.GunLaunchItemPhase
import com.gitlab.minecraft_defense_force.asm.enums.PowerCategory
import com.gitlab.minecraft_defense_force.asm.exception.PowerCantChangeException
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.GunLIController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.LIContainer
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.PosSpeed
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.IGunController
import com.gitlab.minecraft_defense_force.asm.machineI.uyk44.TileUYK44GunFCS
import com.gitlab.minecraft_defense_force.asm.machineO.TileGunFCSBase
import com.gitlab.minecraft_defense_force.asm.missile.MissileTarget
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityClient
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetEntityServer
import com.gitlab.minecraft_defense_force.asm.missile.MissileTargetPosition
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.tileSync.GunMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.PowerMessage
import com.gitlab.minecraft_defense_force.asm.network.tileSync.RequestNBTDataMessage
import com.gitlab.minecraft_defense_force.asm.radar.EntityRadar
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLIId
import com.gitlab.minecraft_defense_force.asm.toolStruct.GunLaunchingItem
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPitchRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.IPowerControlledByUser
import com.gitlab.minecraft_defense_force.asm.toolStruct.IYawRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair
import com.gitlab.minecraft_defense_force.asm.weapon.base.EntityWeaponBase
import cpw.mods.fml.relauncher.Side
import cpw.mods.fml.relauncher.SideOnly
import java.io.Closeable
import java.util.ArrayList
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.item.Item
import net.minecraft.nbt.NBTTagCompound
import net.minecraft.network.NetworkManager
import net.minecraft.network.play.server.S35PacketUpdateTileEntity
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.IChatComponent
import net.minecraft.util.Vec3
import net.minecraft.world.World

public abstract class TileNavalGun : TileAutoWeapon, IPowerControlledByUser, IYawRange, IPitchRange {
   public final var gunNetwork: IGunNetwork
      internal set

   public final var gunLong: Double
      protected final set(<set-?>) {
         this.gunLong = var1
      }


   public final var fireTime: Int
      protected final set(<set-?>) {
         this.fireTime = var1
      }


   protected final var reloading: Boolean = true
      internal set

   public final var actsTileUYK43CD: TileUYK43_CD?
      internal set

   protected open var targetLongPair: TargetLongPair<WeaponRadarEntityData> = TileAutoWeapon.TargetLongPair(null, 0, 3, null)
      public open set(<set-?>) {
         this.targetLongPair = var1
      }


   public final var operatingMode: com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun.OperatingMode = TileNavalGun.OperatingMode.ManualTarget
      internal set

   public final var gunLIId: GunLIId?
      public final set(value) {
         this.gunLIId = value
         if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
         }
      }


   private final var targetUpdateCnt: Int

   public open var power: Boolean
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


   public open val portContainer: PortsContainer
   public final val uykPort: MasterPort<TileNavalGun, TileUYK44GunFCS>

   public abstract fun makeBulletEntity(limit: Int): EntityWeaponBase {
   }

   public abstract fun makeCartridge(): EntityWeaponBase {
   }

   public abstract fun canChargeType(item: Item): Boolean {
   }

   public abstract fun getSenderName(): IChatComponent {
   }

   public abstract val bulletSpeed: Double

   public abstract val maxTime: Int

   public abstract val maxStackSize: Int

   public abstract val yawMaxMin: Double

   public abstract val yawRange: AngleRange

   public abstract val pitchRange: AngleRange

   public abstract val fcsType: com.gitlab.minecraft_defense_force.asm.weapon.TileNavalGun.FCSType

   public abstract val thisWeaponType: WeaponType

   public abstract val defaultCoolingTime: Int

   public final val tileFCSBase: TileGunFCSBase?
      public final get() {
         return this.gunNetwork.getTileFCSBase()
      }


   public open val yawRangeReal: AngleRange
      public open get() {
         return this.getYawRange().plus(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
      }


   public open val yawRangeStandard: AngleRange
      public open get() {
         return this.getYawRange()
      }


   private final val tileUYK43CD: TileUYK43_CD?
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


   public final val li: GunLaunchingItem?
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


   public final val manualTarget: MissileTarget?
      public final get() {
         val var10000: GunLaunchingItem = this.getLi()
         return if (var10000 != null)
            var10000.getTarget()
            else
            null
         }


   open fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      this.setTangYaw(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()))
      this.setAngYaw(this.getTangYaw())
      TickEventManager.INSTANCE.setUpdate()
      if (this.field_145850_b.field_72995_K) {
         PacketHandlerASM.sendPacketServer(RequestNBTDataMessage(this))
      }

      super.func_145829_t()
   }

   private fun initTarget() {
      val var10000: TileGunFCSBase = this.getTileFCSBase()
      if (var10000 != null) {
         var10000.removeTargetEntity()
      }

      this.getTargetLongPair()
         .target = (Data)(null as WeaponEntityData)
      if (!this.setTYP(Tool.INSTANCE.getAngFromMeta_Math(this.func_145832_p()), 5.0)) {
         this.setRotateONOFFSer(true)
      }
   }

   public open val canPass180Degrees: Boolean
      public open get() {
         return false
      }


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

   public abstract fun canLaunching(): Boolean {
   }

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

   public abstract fun spawnCoolingWaterParticle() {
   }

   public abstract override fun fire() {
   }

   public override fun canChangePower(): Boolean {
      val var10000: TileUYK43_CD = this.tileUYK43CD
      return (
            if (var10000 != null)
               var10000.getOperatingMode()
               else
               null
         )
         != com.gitlab.minecraft_defense_force.asm.machineI.uyk43.OperatingMode.BMD
      }

   public open val powerCategory: PowerCategory
      public open get() {
         return PowerCategory.WeaponGun
      }


   public final val isConectedGunFCS: Boolean
      public final get() {
         return this.getTileFCSBase()
            != null
         }


   @SideOnly(Side.CLIENT)
   public abstract fun getRenderBoundingBox(): AxisAlignedBB {
   }

   public fun isDataConnectMeta(meta: Int): Boolean {
      return meta == 0 || meta == 2
   }

   override fun func_145839_a(compound: NBTTagCompound) {
      super.func_145839_a(compound)
      val p: Boolean = compound.func_74767_n("power")
      if (this.getPower() != p) {
         this.setPower(p)
         PacketHandlerASM.sendPacketAll(PowerMessage(this, p))
      }
   }

   override fun func_145841_b(compound: NBTTagCompound) {
      super.func_145841_b(compound)
      compound.func_74757_a("power", this.getPower())
   }

   public open fun getDescriptionPacket(): S35PacketUpdateTileEntity {
      val var10000: Int = this.field_145851_c
      val var10001: Int = this.field_145848_d
      val var10002: Int = this.field_145849_e
      val var1: NBTTagCompound = NBTTagCompound()
      var1.func_74768_a("gunLIId", if (this.gunLIId != null) this.gunLIId.unbox-impl() else -1)
      return S35PacketUpdateTileEntity(var10000, var10001, var10002, -1, var1)
   }

   public open fun onDataPacket(net: NetworkManager, pkt: S35PacketUpdateTileEntity) {
      super.onDataPacket(net, pkt)
      val var4: GunLIId = GunLIId.box-impl(GunLIId.constructor-impl(pkt.func_148857_g().func_74762_e("gunLIId")))
      this.setGunLIId-xJElf_c(if (var4.unbox-impl() != -1) var4 else null)
   }

   open fun TileNavalGun() {
      this.setAngPitch(0.0)
      this.setTangPitch(0.0)
      this.setAngleSPD(2.0F)
      this.gunNetwork = NormalGunNetwork(this)
      this.portContainer = PortsContainer()
      this.uykPort = MasterPort<>(this, TileUYK44GunFCS::class.java, SignalKind.White, TileNavalGun$uykPort$1.INSTANCE /* FIXME: 匿名类名被混淆成数字，需人工确认实际类型 */)
   }

   override fun getPowerName(): java.lang.String {
      DefaultImpls.getPowerName(this)
   }

   public enum class FCSType(_name: String) {
      TileFCS2,
      TileSPQ9;

      private final val _name: String

      public override fun toString(): String {
         return this._name
      }

      init {
         this._name = _name
      }
   }

   public enum class OperatingMode {
      FullAuto,
      ManualTarget,
      Manual;
   }
}
