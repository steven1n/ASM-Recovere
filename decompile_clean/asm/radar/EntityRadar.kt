package com.gitlab.minecraft_defense_force.asm.radar

import com.gitlab.minecraft_defense_force.asm.ASMConfigCore
import com.gitlab.minecraft_defense_force.asm.ASMProxy
import com.gitlab.minecraft_defense_force.asm.CommonVars
import com.gitlab.minecraft_defense_force.asm.Logger
import com.gitlab.minecraft_defense_force.asm.ModAegisSystem
import com.gitlab.minecraft_defense_force.asm.block.seat.EntitySeat
import com.gitlab.minecraft_defense_force.asm.datalink.BmdExtraRadarInfo
import com.gitlab.minecraft_defense_force.asm.datalink.RadarSystemInfo
import com.gitlab.minecraft_defense_force.asm.machineI.uyk43.TileUYK43_CD
import com.gitlab.minecraft_defense_force.asm.network.PacketHandlerASM
import com.gitlab.minecraft_defense_force.asm.network.radar.RadarDataUpdateMessage
import com.gitlab.minecraft_defense_force.asm.observer.Observable
import com.gitlab.minecraft_defense_force.asm.observer.Observer
import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import com.gitlab.minecraft_defense_force.asm.radarEntity.RadarEntityStatus
import com.gitlab.minecraft_defense_force.asm.radarEntity.recording.RadarDataRecorder
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ComplexServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SREDUpdateConfig
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.SingleServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.AngleRange
import com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo
import com.gitlab.minecraft_defense_force.asm.toolStruct.IFriendIdentification
import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import com.gitlab.minecraft_defense_force.asm.toolStruct.Tool
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntity
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.WeaponRadarEntityData
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon
import com.gitlab.minecraft_defense_force.asm.weapon.TileAutoWeapon.TargetLongPair
import com.gitlab.minecraft_defense_force.asm.weapon.ciwsBlock1B.bulletCIWS.EntityBulletCIWS
import com.gitlab.minecraft_defense_force.asm.weapon.otoM127mm.bullet127.EntityBullet127mm
import java.util.ArrayList
import java.util.Collections
import java.util.HashMap
import java.util.HashSet
import java.util.LinkedHashSet
import java.util.Map.Entry
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import net.minecraft.entity.Entity
import net.minecraft.entity.EntityHanging
import net.minecraft.entity.EntityList
import net.minecraft.entity.item.EntityItem
import net.minecraft.entity.player.EntityPlayer
import net.minecraft.entity.player.EntityPlayerMP
import net.minecraft.util.MovingObjectPosition
import net.minecraft.util.Vec3
import net.minecraft.world.World

public object EntityRadar {
   private const val ThresholdDistSum: Int = 10000
   private const val ThresholdNumOfUnits: Int = 5
   private final var radarSearchPositionX: Int
   private final var radarSearchPositionY: Int
   private final var radarSearchPositionZ: Int
   public const val SendPacketInterval: Int = 10
   @JvmStatic
   public EntityRadar INSTANCE = EntityRadar();

   public fun updateRadar(ERA: ServerEntityRadarAccess, radarSysteminfos: Array<RadarSystemInfo>, worldTime: Long, worldObj: World) {
      radarSearchPositionX = ERA.getRadarSearchPosition()
         .x
      radarSearchPositionY = ERA.getRadarSearchPosition()
         .y
      radarSearchPositionZ = ERA.getRadarSearchPosition()
         .z
      val asmEntityList: java.util.List = CollectionsKt.toList(ERA.getEntityList())
      val addedEntityList: ArrayList = ERA.getAddedEntityList$ASM__1_7_10_()
      val updateEntityList: ArrayList = ERA.getUpdateEntityList$ASM__1_7_10_()
      val delEntityList: ArrayList = ERA.getDelEntityList$ASM__1_7_10_()
      val addUpIdTr: HashMap = ModAegisSystem.Companion.getProxy().getDataAddUPIDTr()
      val allActiveEntities: java.util.List = KotlinUtil.getLoadedEntitiesList(worldObj)
      val sredUpdateConfig: SREDUpdateConfig = this.makeSREDUpdateConfigFromRadarSystemInfos(radarSysteminfos)

      try {
         ERA.setUpdateAllEntityListCnt$ASM__1_7_10_(ERA.getUpdateAllEntityListCnt$ASM__1_7_10_() + 1)
         if (ERA.getUpdateAllEntityListCnt$ASM__1_7_10_()
               >= ASMConfigCore.INSTANCE.getRsUptime()
            && (
               ERA.isUpdatedAllEntities$ASM__1_7_10_()
                  || allActiveEntities.isEmpty()
            )) {
            ERA.setUpdateAllEntityListCnt$ASM__1_7_10_(0)
            ERA.setUpdateI$ASM__1_7_10_(0)
            ERA.setUpdatedAllEntities$ASM__1_7_10_(false)
            val var23: java.util.Iterator = CollectionsKt.toList(ERA.getListRMED()).iterator()

            while (var23.hasNext()) {
               var23.next() as ComplexServerRadarEntityData.checkIsSpited(EntityRadar$updateRadar$4$1$1(ERA))
            }

            val var70: java.util.Iterator = ERA.getListRMED().iterator()

            while (var70.hasNext()) {
               val var78: ComplexServerRadarEntityData = var70.next() as ComplexServerRadarEntityData
               if (var78.isValidComplex()) {
                  var78.update(worldTime, sredUpdateConfig)
               }
            }

            updateEntityList.addAll(ERA.getListRMED())
            val var65: java.util.Iterator = asmEntityList.iterator()

            while (var65.hasNext()) {
               val var59: ServerRadarEntityData = var65.next() as ServerRadarEntityData
               val var71: RadarEntityStatus = var59.getStatus()
               if (var59.getTrNo() == -1
                  || var59.upLost(worldObj.func_82737_E())
                     >= ASMConfigCore.INSTANCE.getRsLost()) {
                  ERA.lostRadarEntity(var59)
               } else if (var71
                  != var59.getStatus()) {
                  updateEntityList.add(var59)
               }
            }
         }

         if (!ERA.isUpdatedAllEntities$ASM__1_7_10_()) {
            var var60: Int = 0

            for (var66 in ASMConfigCore.INSTANCE.getRsUpdateCount()..var60) {
               if (ERA.getUpdateI$ASM__1_7_10_()
                  >= allActiveEntities.size()) {
                  ERA.setUpdatedAllEntities$ASM__1_7_10_(true)
                  ERA.setUpdateI$ASM__1_7_10_(0)
                  break
               }

               var var72: Any = allActiveEntities.get(ERA.getUpdateI$ASM__1_7_10_()) as Entity
               val var79: ArrayList = ArrayList()

               while (((Entity)var72).field_70154_o != null) {
                  if (!ASMConfigCore.INSTANCE.getNoneLookType().contains(EntityList.func_75621_b(((Entity)var72).field_70154_o))) {
                     var var85: EntityBasicInfo = ERA.getEntityBasicInfo((Entity)var72.func_145782_y())
                     if (var85 == null) {
                        var85 = INSTANCE.createTrackNoAndAlly((Entity)var72)
                        addUpIdTr.put(Integer.valueOf((Entity)var72.func_145782_y()), var85)
                        ERA.setEntityBasicInfo((Entity)var72.func_145782_y(), var85)
                     }

                     var79.add(var85)
                     if (var72 is EntityPlayer) {
                        break
                     }
                  }

                  val var10000: Entity = ((Entity)var72).field_70154_o
                  var72 = var10000
               }

               val var105: EntityRadar = INSTANCE
               var var148: Any = var72
               if (var72 !is EntityPlayer) {
                  var148 = null
               }

               if ((var148 as EntityPlayer == null || (var148 as EntityPlayer).field_71075_bZ == null || !(var148 as EntityPlayer).field_71075_bZ.field_75102_a)
                  && var72 !is EntityItem
                  && var72 !is EntityHanging
                  && !ASMConfigCore.INSTANCE.getNoneLookType().contains(EntityList.func_75621_b((Entity)var72))) {
                  val var117: java.util.List = var105.getEntityVisibleRadarSystems((Entity)var72, radarSysteminfos)
                  if (!var117.isEmpty()) {
                     val var121: Int = (Entity)var72.func_145782_y()
                     val info: java.lang.String = var105.getEntityNameForAssign((Entity)var72)
                     val `element$iv$iv$iv`: Vec3D = KotlinUtil.getPos((Entity)var72)
                     var `element$iv$iv`: SingleServerRadarEntityData = ERA.getEntityDataFromEntity(var121, false)
                     var var30: Boolean = false
                     if (`element$iv$iv` == null) {
                        var it: EntityBasicInfo = ERA.getEntityBasicInfo(var121)
                        if (it == null) {
                           val `item$iv`: Array<Any> = radarSysteminfos
                           val itx: Int = radarSysteminfos.length
                           var `it$iv$iv`: Int = 0

                           while (true) {
                              if (`it$iv$iv` >= itx) {
                                 var152 = false
                                 break
                              }

                              if (((RadarSystemInfo)`item$iv`[`it$iv$iv`]).iff.isFriend((Entity)var72)) {
                                 var152 = true
                                 break
                              }

                              `it$iv$iv`++
                           }

                           it = EntityBasicInfo(
                              CommonVars.INSTANCE.getTrackNo(var105.getEntityNameForAssign((Entity)var72)),
                              if (var152) Ally.Friend else Ally.Unknown,
                              null
                           )
                           var30 = true
                        }

                        `element$iv$iv` = SingleServerRadarEntityData(it, var79, (Entity)var72, ERA, info)
                        ERA.addRadarEntity(`element$iv$iv`)
                        Logger.trace(StringBuilder().append("add entity #").append(`element$iv$iv`.getTrNo()).append(" for ").append(var121).toString())
                     } else {
                        `element$iv$iv`.updateRiders(var79, worldTime)
                        `element$iv$iv`.update(`element$iv$iv$iv`, worldTime, sredUpdateConfig)
                        updateEntityList.add(`element$iv$iv`)
                     }

                     val var129: java.lang.Iterable = var117
                     val var144: java.util.Collection = LinkedHashSet()
                     val var134: java.util.Iterator = var129.iterator()

                     while (var134.hasNext()) {
                        var144.add(KotlinUtil.getVec((var134.next() as RadarSystemInfo)
                                 .tileCD))
                     }

                     `element$iv$iv`.setVisibleSystems(var144 as java.util.Set)
                     `element$iv$iv`.checkCanInComplex(ERA, var30, EntityRadar$updateRadar$4$3$2(ERA))
                  }
               }

               ERA.setUpdateI$ASM__1_7_10_(ERA.getUpdateI$ASM__1_7_10_() + 1)
               if (ERA.getUpdateI$ASM__1_7_10_()
                  >= allActiveEntities.size()) {
                  ERA.setUpdatedAllEntities$ASM__1_7_10_(true)
                  ERA.setUpdateI$ASM__1_7_10_(0)
                  break
               }
            }
         }

         val var94: java.util.Collection = ArrayList()
         val var118: Array<Any> = radarSysteminfos
         val var122: Int = radarSysteminfos.length

         repeat(var122) { var124 ->
            val var130: RadarSystemInfo = (RadarSystemInfo)var118[var124]
            if (((RadarSystemInfo)var118[var124]).bmdExtraRadarInfo != null) {
               var94.add(var130.bmdExtraRadarInfo)
            }
         }

         val var67: java.util.Iterator = var94 as java.util.List.iterator()

         while (var67.hasNext()) {
            val var61: BmdExtraRadarInfo = var67.next() as BmdExtraRadarInfo
            val var81: java.util.Iterator = var61.bmdTargetEntityIds.iterator()

            while (var81.hasNext()) {
               val var74: Int = var81.next() as java.lang.Number.intValue()
               val var153: SingleServerRadarEntityData = ServerEntityRadarAccess.getEntityDataFromEntity$default(ERA, var74, false, 2, null)
               if (var153 != null) {
                  val var154: Entity = worldObj.func_73045_a(var74)
                  if (var154 != null) {
                     var var95: Entity = var154
                     if (var61.bmdRadar.canSeeEntityAt(KotlinUtil.getPos(var154), var154)) {
                        val var101: java.util.List = ArrayList()

                        while (var95.field_70154_o != null) {
                           if (!ASMConfigCore.INSTANCE.getNoneLookType().contains(EntityList.func_75621_b(var95.field_70154_o))) {
                              var var108: EntityBasicInfo = ERA.getEntityBasicInfo(var95.func_145782_y())
                              if (var108 == null) {
                                 var108 = INSTANCE.createTrackNoAndAlly(var95)
                                 addUpIdTr.put(Integer.valueOf(var95.func_145782_y()), var108)
                                 ERA.setEntityBasicInfo(var95.func_145782_y(), var108)
                              }

                              var101.add(var108)
                              if (var95 is EntityPlayer) {
                                 break
                              }
                           }

                           val var155: Entity = var95.field_70154_o
                           var95 = var155
                        }

                        val var109: Vec3D = KotlinUtil.getPos(var95)
                        var153.updateRiders(var101, worldTime)
                        var153.update(var109, worldTime, sredUpdateConfig)
                        updateEntityList.add(var153)
                     }
                  }
               }
            }
         }
      } finally {
         val var47: Array<Any> = arrayOf(
            ERA.getOnAddEntity().invoke({ it: ServerRadarEntityData ->
                  addedEntityList.add(it)
               } as Function1),
            ERA.getOnRemoveEntity().invoke({ it: ServerRadarEntityData ->
                  delEntityList.add(it)
               } as Function1),
            ERA.getOnModificationEntity().invoke({ it: ServerRadarEntityData ->
                  updateEntityList.add(it)
               } as Function1)
         )
         val var48: Int = var47.length

         repeat(var48) { `element$iv$ivx` ->
            (Observer)var47[`element$iv$ivx`].unsubscribe()
         }
      }

      if (worldObj.func_72820_D() % 10 == 0L) {
         var var89: java.util.Iterator = addUpIdTr.entrySet().iterator()

         while (var89.hasNext()) {
            val var102: Entry = var89.next() as Entry
            ERA.setEntityBasicInfo(var102.getKey() as java.lang.Number.intValue(), var102.getValue() as EntityBasicInfo)
         }

         val var63: java.util.Map = ERA.getUpdateMap()
         if (!addedEntityList.isEmpty()
            || !updateEntityList.isEmpty()
            || !delEntityList.isEmpty()
            || !var63.isEmpty()) {
            val var69: RadarDataUpdateMessage = RadarDataUpdateMessage(addedEntityList, updateEntityList, delEntityList, var63)
            var89 = ERA.getShareRequestedEDP().iterator()

            while (var89.hasNext()) {
               PacketHandlerASM.sendPacketEPM(var69, var89.next() as EntityPlayerMP)
            }

            var89 = ERA.getRecorders().iterator()

            while (var89.hasNext()) {
               var89.next() as RadarDataRecorder.onSendPacket(ERA, addedEntityList, updateEntityList, delEntityList, var63)
            }

            addUpIdTr.clear()
            addedEntityList.clear()
            updateEntityList.clear()
            delEntityList.clear()
         }
      }
   }

   public fun makeSREDUpdateConfigFromRadarSystemInfos(radarSysteminfos: Array<RadarSystemInfo>): SREDUpdateConfig {
      val var5: Array<Any> = radarSysteminfos
      val var6: Int = radarSysteminfos.length
      var var7: Int = 0

      var var10000: Boolean
      while (true) {
         if (var7 >= var6) {
            var10000 = false
            break
         }

         if (((RadarSystemInfo)var5[var7]).surveillanceMaxHeight) {
            var10000 = true
            break
         }

         var7++
      }

      return SREDUpdateConfig(var10000)
   }

   public fun getEntityNameForAssign(entity: Entity): String {
      var name: java.lang.String = entity.func_70005_c_()
      if (StringsKt.startsWith$default(name, "entity.", false, 2, null)
         && StringsKt.endsWith$default(name, ".name", false, 2, null)) {
         var var10000: java.lang.String = EntityList.func_75621_b(entity)
         if (var10000 == null) {
            var10000 = name
         }

         name = var10000
      }

      return name
   }

   private fun createTrackNoAndAlly(entity: Entity): EntityBasicInfo {
      val var10000: EntityBasicInfo
      if (ModAegisSystem.Companion.getProxy().getNoneAssignEntityType().contains(this.getEntityNameForAssign(entity))) {
         var10000 = EntityBasicInfo(-1, null)
      } else {
         val var2: Int
         CommonVars.INSTANCE.setTrNoMax((var2 = CommonVars.INSTANCE.getTrNoMax()) + 1)
         var10000 = EntityBasicInfo(var2, null)
      }

      return var10000
   }

   private fun getEntityVisibleRadarSystems(entity: Entity, radarSysteminfos: Array<RadarSystemInfo>): List<RadarSystemInfo> {
      val `$this$filter$iv`: java.util.Collection = ArrayList()
      val `$this$filterTo$iv$iv`: Array<Any> = radarSysteminfos
      val `destination$iv$iv`: Int = radarSysteminfos.length

      repeat(`destination$iv$iv`) { `$i$f$filterTo` ->
         val `$i$f$filterTox`: Any = `$this$filterTo$iv$iv`[`$i$f$filterTo`]
         if (((RadarSystemInfo)`$this$filterTo$iv$iv`[`$i$f$filterTo`]).tileCD.getThisRadarEnabled()) {
            `$this$filter$iv`.add(`$i$f$filterTox`)
         }
      }

      val `destination$iv$ivx`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(`$this$filter$iv` as java.util.List, 10)
      )
      val var52: java.util.Iterator = `$this$filter$iv` as java.util.List.iterator()

      while (var52.hasNext()) {
         `destination$iv$ivx`.add((var52.next() as RadarSystemInfo).tileCD)
      }

      val tileCDs: java.util.List = `destination$iv$ivx` as java.util.List
      if (`destination$iv$ivx` as java.util.List.isEmpty()) {
         return CollectionsKt.emptyList()
      } else {
         var var140: Boolean
         if (5 <= tileCDs.size()) {
            val `destination$iv$ivxx`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(tileCDs, 10)
            )
            var var83: java.util.Iterator = tileCDs.iterator()

            while (var83.hasNext()) {
               `destination$iv$ivxx`.add(Integer.valueOf((var83.next() as TileUYK43_CD).field_145851_c))
            }

            var140 = (boolean)Collections.max(`destination$iv$ivxx` as java.util.List) as java.lang.Number.intValue()
            val `destination$iv$ivxxx`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(tileCDs, 10)
            )
            var83 = tileCDs.iterator()

            while (var83.hasNext()) {
               `destination$iv$ivxxx`.add(Integer.valueOf((var83.next() as TileUYK43_CD).field_145851_c))
            }

            val var10001: Any = Collections.min(`destination$iv$ivxxx` as java.util.List)
            var140 = (boolean)(var140
               - var10001 as java.lang.Number.intValue())
            val `destination$iv$ivxxxx`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(tileCDs, 10)
            )
            var83 = tileCDs.iterator()

            while (var83.hasNext()) {
               `destination$iv$ivxxxx`.add(Integer.valueOf((var83.next() as TileUYK43_CD).field_145849_e))
            }

            val var144: Int = Collections.max(`destination$iv$ivxxxx` as java.util.List) as java.lang.Number.intValue()
            val `destination$iv$ivxxxxx`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(tileCDs, 10)
            )
            var83 = tileCDs.iterator()

            while (var83.hasNext()) {
               `destination$iv$ivxxxxx`.add(Integer.valueOf((var83.next() as TileUYK43_CD).field_145849_e))
            }

            val var10002: Any = Collections.min(`destination$iv$ivxxxxx` as java.util.List)
            var140 = 10000
               <= var140
                  + (var144 - var10002 as java.lang.Number.intValue())
               } else {
            var140 = (boolean)0
         }

         val var33: Vec3D = Vec3D(entity.field_70165_t, entity.field_70163_u + entity.field_70131_O / 2, entity.field_70161_v)
         val var142: java.util.List
         if (var140) {
            var `destination$iv$ivxx`: java.util.Collection = ArrayList()
            val var96: Array<Any> = radarSysteminfos
            val var104: Int = radarSysteminfos.length

            repeat(var104) { var111 ->
               val `$this$any$iv`: Any = var96[var111]
               if (((RadarSystemInfo)var96[var111]).tileCD.getThisRadarEnabled()) {
                  `destination$iv$ivxx`.add(`$this$any$iv`)
               }
            }

            val var69: java.lang.Iterable = CollectionsKt.sortedWith(`destination$iv$ivxx` as java.util.List, EntityRadar$getEntityVisibleRadarSystems$$inlined$sortedBy$1(entity))
            `destination$iv$ivxx` = ArrayList()
            val var97: java.util.Iterator = var69.iterator()

            while (var97.hasNext()) {
               val var105: Any = var97.next()
               val var118: java.lang.Iterable = (var105 as RadarSystemInfo).radarAntennas
               var var141: Boolean
               if ((var105 as RadarSystemInfo).radarAntennas is java.util.Collection
                  && (var105 as RadarSystemInfo).radarAntennas.isEmpty()) {
                  var141 = false
               } else {
                  val `element$iv`: java.util.Iterator = var118.iterator()

                  while (true) {
                     if (!`element$iv`.hasNext()) {
                        var141 = false
                        break
                     }

                     if (`element$iv`.next() as IRadarAntenna.canSeeEntityAt(var33, entity)) {
                        var141 = true
                        break
                     }
                  }
               }

               if (var141) {
                  `destination$iv$ivxx`.add(var105)
               }
            }

            var142 = `destination$iv$ivxx` as java.util.List
         } else {
            val `destination$iv$ivxx`: java.util.Collection = ArrayList()
            val var90: Array<Any> = radarSysteminfos
            val var98: Int = radarSysteminfos.length

            repeat(var98) { var106 ->
               val var113: Any = var90[var106]
               if (((RadarSystemInfo)var90[var106]).tileCD.getThisRadarEnabled()) {
                  `destination$iv$ivxx`.add(var113)
               }
            }

            val var61: java.lang.Iterable = `destination$iv$ivxx` as java.util.List
            val `destination$iv$ivxxx`: java.util.Collection = ArrayList()
            val var91: java.util.Iterator = var61.iterator()

            while (var91.hasNext()) {
               val var99: Any = var91.next()
               val var117: java.lang.Iterable = (var99 as RadarSystemInfo).radarAntennas
               var var143: Boolean
               if ((var99 as RadarSystemInfo).radarAntennas is java.util.Collection
                  && (var99 as RadarSystemInfo).radarAntennas.isEmpty()) {
                  var143 = false
               } else {
                  val var122: java.util.Iterator = var117.iterator()

                  while (true) {
                     if (!var122.hasNext()) {
                        var143 = false
                        break
                     }

                     if (var122.next() as IRadarAntenna.canSeeEntityAt(var33, entity)) {
                        var143 = true
                        break
                     }
                  }
               }

               if (var143) {
                  `destination$iv$ivxxx`.add(var99)
               }
            }

            var142 = `destination$iv$ivxxx` as java.util.List
         }

         return var142
      }
   }

   public fun autoWeaponRadarForOto(
      tileAW: TileAutoWeapon,
      target: WeaponRadarEntityData?,
      BulletSPD: Double,
      maxTime: Int,
      pitchRange: AngleRange,
      yawRangeReal: AngleRange,
      fUP: Boolean,
      entities: Iterable<SingleServerRadarEntityData>
   ): TargetLongPair<WeaponRadarEntityData> {
      val var12: TileAutoWeapon.TargetLongPair = this.autoWeaponRadarInternal(tileAW, target, BulletSPD, maxTime, pitchRange, yawRangeReal, fUP, EntityRadar$autoWeaponRadarForOto$$inlined$Iterable$1(entities))
      return TileAutoWeapon.TargetLongPair<>(
         var12.component1() as WeaponRadarEntityData,
         var12.component2()
      )
   }

   public fun autoWeaponRadar(
      tileAW: TileAutoWeapon,
      target: WeaponEntity?,
      BulletSPD: Double,
      maxTime: Int,
      pitchRange: AngleRange,
      yawRange: AngleRange,
      fUP: Boolean,
      entities: Iterable<Entity>
   ): TargetLongPair<WeaponEntity> {
      val var12: TileAutoWeapon.TargetLongPair = this.autoWeaponRadarInternal(tileAW, target, BulletSPD, maxTime, pitchRange, yawRange, fUP, SequencesKt.toList(SequencesKt.map(SequencesKt.filterNot(SequencesKt.filterNot(SequencesKt.filterNot(SequencesKt.filterNot(SequencesKt.filterNot(SequencesKt.filterNot(SequencesKt.filterNot(CollectionsKt.asSequence(entities), { it ->
                                       it is EntityItem
                                    }),
                                 { it ->
                                    it is EntityHanging
                                 }),
                              { it ->
                                 it is EntityBulletCIWS
                              }),
                           { it ->
                              it is EntityBullet127mm
                           }),
                        { it ->
                           it is EntitySeat
                        }),
                     { it ->
                        it is EntitySeat
                     }),
                  { it ->
                     it is EntityPlayer && (it as EntityPlayer).field_71075_bZ.field_75102_a
                  }),
               { it ->
                  WeaponEntity(it)
               })))
      return TileAutoWeapon.TargetLongPair<>(
         var12.component1() as WeaponEntity,
         var12.component2()
      )
   }

   public fun <T : WeaponEntityData> autoWeaponRadarInternal(
      tileAW: TileAutoWeapon,
      target: T?,
      BulletSPD: Double,
      maxTime: Int,
      pitchRange: AngleRange,
      yawRangeReal: AngleRange,
      fUP: Boolean,
      entities: Iterable<T>
   ): TargetLongPair<T> {
      var tmpTarget: WeaponEntityData = target
      val world: World = tileAW.func_145831_w()
      var maxRisk: Double = java.lang.Double.NEGATIVE_INFINITY
      var pitchAtCurrentTarget: Double = 0.0
      var yawAtCurrentTarget: Double = 0.0
      var currentTarget: WeaponEntityData = null as WeaponEntityData
      var timeToCurrentTarget: Int = 0
      if (tileAW.getBulletStack() > 0) {
         if (!fUP && target != null) {
            var entity: Vec3 = Vec3.func_72443_a((double)tileAW.field_145851_c + 0.5, (double)tileAW.field_145848_d + tileAW.getGunHeight(), (double)tileAW.field_145849_e + 0.5)
            var termY: Double = target.getPosY()
               + target.getHeight() / 2
               var mop: MovingObjectPosition = world.func_72933_a(entity, Vec3.func_72443_a(target.getPosX(), termY, target.getPosZ()))
            if (mop != null) {
               entity = Vec3.func_72443_a((double)tileAW.field_145851_c + 0.5, (double)tileAW.field_145848_d + tileAW.getGunHeight(), (double)tileAW.field_145849_e + 0.5)
               termY = target.getPosY()
                  + target.getHeight() * 5 / 6
                  mop = world.func_72933_a(entity, Vec3.func_72443_a(target.getPosX(), termY, target.getPosZ()))
            }

            if (mop != null) {
               tmpTarget = null as WeaponEntityData
            } else {
               val risk: Double = target.getPosZ()
               var termX: Double = target.getPosX()
                  - (tileAW.field_145851_c + 0.5)
                  var termZ: Double = termY
                  - (tileAW.field_145848_d + tileAW.getGunHeight())
                  var tX: Double = risk - (tileAW.field_145849_e + 0.5)
               var tY: Double = termX * termX + termZ * termZ + (risk - (tileAW.field_145849_e + 0.5)) * (risk - (tileAW.field_145849_e + 0.5))
               var tZ: Boolean = false
               var time: Int = 0

               for (squareOfLong in maxTime..time) {
                  if (tY <= BulletSPD * time * (BulletSPD * time)) {
                     val pitchTmp: Double = Math.toDegrees(Math.atan2(termZ, Math.sqrt(termX * termX + tX * tX)))
                     val yaw: Double = Math.toDegrees(Math.atan2(tX, termX))
                     if (pitchRange.contains(pitchTmp)
                        && yawRangeReal.contains(yaw)) {
                        maxRisk = 0.0
                        pitchAtCurrentTarget = pitchTmp
                        yawAtCurrentTarget = yaw
                        currentTarget = tmpTarget
                        timeToCurrentTarget = time + 1
                        tZ = true
                        break
                     }
                  }

                  termX += tmpTarget.getPosX()
                     - tmpTarget.getPrevPosX()
                     termZ += tmpTarget.getPosY()
                     - tmpTarget.getPrevPosY()
                     tX += tmpTarget.getPosZ()
                     - tmpTarget.getPrevPosZ()
                     tY = termX * termX + termZ * termZ + tX * tX
               }

               if (!tZ) {
                  tmpTarget = null as WeaponEntityData
               }
            }
         }

         if (fUP || tmpTarget == null) {
            tmpTarget = null as WeaponEntityData
            val var51: java.util.Iterator = entities.iterator()

            label151@ while (var51.hasNext()) {
               val var50: WeaponEntityData = var51.next() as WeaponEntityData
               if (var50.canAttackWithItem()
                  && !ASMConfigCore.INSTANCE.getNoneLookType().contains(var50.getEntityString())) {
                  var from: Vec3 = Vec3.func_72443_a((double)tileAW.field_145851_c + 0.5, (double)tileAW.field_145848_d
                        + tileAW.getGunHeight(), (double)tileAW.field_145849_e + 0.5)
                  var var54: Double = var50.getPosY()
                     + var50.getHeight() / 2
                     var mopx: MovingObjectPosition = world.func_72933_a(from, Vec3.func_72443_a(var50.getPosX(), var54, var50.getPosZ()))
                  if (mopx != null) {
                     from = Vec3.func_72443_a((double)tileAW.field_145851_c + 0.5, (double)tileAW.field_145848_d
                           + tileAW.getGunHeight(), (double)tileAW.field_145849_e + 0.5)
                     var54 = var50.getPosY()
                        + var50.getHeight() * 5 / 6
                        mopx = world.func_72933_a(from, Vec3.func_72443_a(var50.getPosX(), var54, var50.getPosZ()))
                  }

                  if (mopx == null) {
                     val var57: Double = this.calculateRisk(
                        var50.getLastTickPosX(),
                        var50.getLastTickPosY(),
                        var50.getLastTickPosZ(),
                        var50.getPosX(),
                        var50.getPosY(),
                        var50.getPosZ(),
                        (double)tileAW.field_145851_c,
                        (double)tileAW.field_145848_d,
                        (double)tileAW.field_145849_e,
                        tileAW.getAngYaw(),
                        tileAW.getAngPitch()
                     )
                     if (var57 > maxRisk) {
                        val var59: Double = var50.getPosZ()
                        var var60: Double = var50.getPosX()
                           - (tileAW.field_145851_c + 0.5)
                           var var61: Double = var54
                           - (
                              tileAW.field_145848_d
                                 + tileAW.getGunHeight()
                           )
                           var var62: Double = var59 - (tileAW.field_145849_e + 0.5)
                        var var63: Double = var60 * var60 + var61 * var61 + (var59 - (tileAW.field_145849_e + 0.5)) * (var59 - (tileAW.field_145849_e + 0.5))
                        var timex: Int = 0

                        for (var64 in maxTime..timex) {
                           if (var63 <= BulletSPD * timex * BulletSPD * timex) {
                              val pitch: Double = Math.toDegrees(Math.atan2(var61, Math.sqrt(var60 * var60 + var62 * var62)))
                              val yawx: Double = Math.toDegrees(Math.atan2(var62, var60))
                              if (pitchRange.contains(pitch)
                                 && yawRangeReal.contains(yawx)) {
                                 tmpTarget = var50
                                 maxRisk = var57
                                 pitchAtCurrentTarget = pitch
                                 yawAtCurrentTarget = yawx
                                 currentTarget = var50
                                 timeToCurrentTarget = timex + 1
                                 continue@label151
                              }
                           }

                           var60 += var50.getPosX()
                              - var50.getPrevPosX()
                              var61 += var50.getPosY()
                              - var50.getPrevPosY()
                              var62 += var50.getPosZ()
                              - var50.getPrevPosZ()
                              var63 = var60 * var60 + var61 * var61 + var62 * var62
                        }
                     }
                  }
               }
            }
         }
      } else {
         tmpTarget = null as WeaponEntityData
         currentTarget = null as WeaponEntityData
      }

      if (tmpTarget == null) {
         if (tileAW.getNullTime() > 20) {
            if (!tileAW.setTYP(Tool.INSTANCE.getAngFromMeta_Math(tileAW.func_145832_p()), 0.0)) {
               tileAW.setRotateONOFFSer(true)
            }
         } else {
            tileAW.nullTileUP()
         }
      } else {
         tileAW.setNullTime(0)
         if (!tileAW.setTYP(yawAtCurrentTarget, pitchAtCurrentTarget)
            )
          {
            tileAW.setRotateONOFFSer(true)
         }
      }

      return (TileAutoWeapon.TargetLongPair<T>)TileAutoWeapon.TargetLongPair<>(currentTarget, timeToCurrentTarget)
   }

   private fun calculateRisk(
      preX: Double,
      preY: Double,
      preZ: Double,
      nowX: Double,
      nowY: Double,
      nowZ: Double,
      X: Double,
      Y: Double,
      Z: Double,
      angYaw: Double,
      angPitch: Double
   ): Double {
      val lpLong: Double = Math.sqrt((preX - X) * (preX - X) + (preY - Y) * (preY - Y) + (preZ - Z) * (preZ - Z))
      val lnX: Double = nowX - X
      val lnY: Double = nowY - Y
      val lnZ: Double = nowZ - Z
      val lnLong: Double = Math.sqrt(lnX * lnX + lnY * lnY + (nowZ - Z) * (nowZ - Z))
      val emptyZone: Double = lpLong - lnLong
      val f: Double = Math.sqrt(lnX * lnX + lnZ * lnZ)
      val tangYaw: Double = Math.toDegrees(Math.atan2(lnZ, lnX))
      val tangPitch: Double = Math.toDegrees(Math.atan2(lnY, f))
      return -lnLong
         + emptyZone * 100
         - Math.sqrt((tangYaw - angYaw) * (tangYaw - angYaw) + (tangPitch - angPitch) * (tangPitch - angPitch))
            * 0.1
         + 100
      }
}
