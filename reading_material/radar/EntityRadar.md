# 精读材料: EntityRadar
> 源文件: asm/radar/EntityRadar.kt  总行数: 830

## 算法密集方法（3个，建议逐行精读）

### `public EntityRadar INSTANCE = EntityRadar();`  (行 63-341, 279行)
```kotlin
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
```

### `public fun makeSREDUpdateConfigFromRadarSystemInfos(radarSysteminfos: Array<RadarSystemInfo>): SREDUpdateConfig {`  (行 343-364, 22行)
```kotlin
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
```

### `private fun getEntityVisibleRadarSystems(entity: Entity, radarSysteminfos: Array<RadarSystemInfo>): List<RadarSystemInfo> {`  (行 394-566, 173行)
```kotlin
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
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public fun getEntityNameForAssign(entity: Entity): String {` (行366)
- `private fun createTrackNoAndAlly(entity: Entity): EntityBasicInfo {` (行381)
