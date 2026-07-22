package com.gitlab.minecraft_defense_force.asm.radarEntity.recording

import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointInfo
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.radarEntity.server.ServerRadarEntityData
import com.gitlab.minecraft_defense_force.asm.toolStruct.NextOp
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics

public class RadarDataRecorder {
   private final var currentTime: Int = -1
   private final var removeEntities: MutableList<Int> = ArrayList() as java.util.List
   private final var removePoints: MutableList<String> = ArrayList() as java.util.List
   private final var addEntities: MutableList<RecordingRadarEntity> = ArrayList() as java.util.List
   private final var updateEntities: MutableList<RecordingRadarEntity> = ArrayList() as java.util.List
   private final var updatePoints: MutableList<RecordingPoint> = ArrayList() as java.util.List
   private final val frames: MutableList<RecordingFrame?> = ArrayList() as java.util.List
   @JvmStatic
   public int RecordInterval = 50;
   @JvmStatic
   public int MaxRecordTicks = 50000;
   @JvmStatic
   public int MaxRecordFrames = 1000;
   @JvmStatic
   public RadarDataRecorder.Companion Companion = RadarDataRecorder.Companion(null);

   public fun onSendPacket(
      era: ServerEntityRadarAccess,
      addMEL: List<ServerRadarEntityData>,
      upMEL: List<ServerRadarEntityData>,
      delMEL: List<ServerRadarEntityData>,
      updateMap: Map<String, DebugPointData?>
   ) {
      if (!this.shouldSaveRecordingData()) {
         if (this.currentTime == -1) {
            var var10000: java.util.List = this.addEntities
            var `$this$map$iv`: java.lang.Iterable = era.getEntityList()
            var `destination$iv$iv`: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
            )
            var var11: java.util.Iterator = `$this$map$iv`.iterator()

            while (var11.hasNext()) {
               `destination$iv$iv`.add(RecordingRadarEntity(
                     var11.next() as ServerRadarEntityData
                  ))
            }

            var10000.addAll(`destination$iv$iv` as java.util.List)
            var10000 = this.updatePoints
            `$this$map$iv` = era.getAllDebugPoint()
            `destination$iv$iv` = ArrayList(
               CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10)
            )
            var11 = `$this$map$iv`.iterator()

            while (var11.hasNext()) {
               val var69: DebugPointInfo = var11.next() as DebugPointInfo
               `destination$iv$iv`.add(RecordingPoint(
                     var69.getId(),
                     var69.getPos()
                        .x,
                     var69.getPos()
                        .z,
                     var69.getName()
                  ))
            }

            var10000.addAll(`destination$iv$iv` as java.util.List)
            this.currentTime = 0
            this.saveFrame()
            this.resetData()
         } else {
            this.currentTime += 10
            var var21: java.lang.Iterable = delMEL
            var var84: java.util.List = this.removeEntities
            var var42: java.util.Collection = ArrayList(
               CollectionsKt.collectionSizeOrDefault(var21, 10)
            )
            var var56: java.util.Iterator = var21.iterator()

            while (var56.hasNext()) {
               var42.add(Integer.valueOf(var56.next() as ServerRadarEntityData.getTrNo()))
            }

            var84.addAll(var42 as java.util.List)
            var21 = addMEL
            var84 = this.addEntities
            var42 = ArrayList(
               CollectionsKt.collectionSizeOrDefault(var21, 10)
            )
            var56 = var21.iterator()

            while (var56.hasNext()) {
               var42.add(RecordingRadarEntity(
                     var56.next() as ServerRadarEntityData
                  ))
            }

            var84.addAll(var42 as java.util.List)
            var21 = upMEL
            var84 = this.updateEntities
            var42 = ArrayList(
               CollectionsKt.collectionSizeOrDefault(var21, 10)
            )
            var56 = var21.iterator()

            while (var56.hasNext()) {
               var42.add(RecordingRadarEntity(
                     var56.next() as ServerRadarEntityData
                  ))
            }

            var84.addAll(var42 as java.util.List)
            val var111: java.util.List = this.updatePoints
            var21 = CollectionsKt.filterNotNull(updateMap.values())
            var42 = ArrayList(
               CollectionsKt.collectionSizeOrDefault(var21, 10)
            )
            var56 = var21.iterator()

            while (var56.hasNext()) {
               var42.add(RecordingPoint(
                     var56.next() as DebugPointData
                  ))
            }

            var111.addAll(var42 as java.util.List)
            var84 = this.removePoints
            val var39: LinkedHashMap = LinkedHashMap()
            var56 = updateMap.entrySet().iterator()

            while (var56.hasNext()) {
               val var67: Entry = var56.next() as Entry
               if (var67.getValue() as DebugPointData == null) {
                  var39.put(var67.getKey(), var67.getValue())
               }
            }

            var42 = ArrayList(var39.size())
            val var75: java.util.Iterator = var39.entrySet().iterator()

            while (var75.hasNext()) {
               var42.add(var75.next() as Entry.getKey() as java.lang.String)
            }

            var84.addAll(var42 as java.util.List)

            while (this.currentTime >= 50) {
               this.currentTime -= 50
               this.removeDuplicates()
               this.saveFrame()
               this.resetData()
               if (this.shouldSaveRecordingData()) {
                  return
               }
            }
         }
      }
   }

   public fun shouldSaveRecordingData(): Boolean {
      return this.frames.size() >= 1000
   }

   public fun saveRecordingData(): RecordingData {
      return RecordingData(
         CollectionsKt.toList(this.frames), 50
      )
   }

   private fun removeDuplicates() {
      this.addEntities.removeIf({ it: RecordingRadarEntity ->
            return RadarDataRecorder.access$getRemoveEntities$p(RadarDataRecorder.this).contains(Integer.valueOf(it.getTrackNo()))
         })
      this.updateEntities.removeIf({ it: RecordingRadarEntity ->
            return RadarDataRecorder.access$getRemoveEntities$p(RadarDataRecorder.this).contains(Integer.valueOf(it.getTrackNo()))
         })
      this.updatePoints.removeIf({ it: RecordingPoint ->
            return RadarDataRecorder.access$getRemovePoints$p(RadarDataRecorder.this).contains(it.getPointId())
         })
      val updateEntities: java.lang.Iterable = this.updatePoints
      val `nextOp$iv`: java.util.Map = LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(this.updatePoints, 10)), 16)
      )
      val entity: java.util.Iterator = updateEntities.iterator()

      while (entity.hasNext()) {
         val `$this$forEachWithOperator`: Any = entity.next()
         `nextOp$iv`.put(`$this$forEachWithOperator` as RecordingPoint.getPointId(), `$this$forEachWithOperator`)
      }

      this.updatePoints = CollectionsKt.toMutableList(`nextOp$iv`.values())
      val var15: java.lang.Iterable = this.updateEntities
      val var18: java.util.Map = LinkedHashMap()
      val var22: java.util.Iterator = var15.iterator()

      while (var22.hasNext()) {
         val var24: Any = var22.next()
         var18.put(Integer.valueOf(var24 as RecordingRadarEntity.getTrackNo()), var24)
      }

      val var14: java.util.Map = var18
      var var23: NextOp = NextOp.Next

      // $VF: Unable to resugar Kotlin loop from Java for loop
      val var25: java.util.ListIterator = this.addEntities.listIterator(0)
      while (true) {
         if (var23.has(var25)) break
         val var27: RecordingRadarEntity = var23.get(var25) as RecordingRadarEntity
         val var31: RecordingRadarEntity = var14.get(Integer.valueOf(var27.getTrackNo())) as RecordingRadarEntity
         if (var31 != null) {
            var25.set(var31)
            var14.remove(Integer.valueOf(var27.getTrackNo()))
         }

         var23 = NextOp.Next
      }

      this.updateEntities = CollectionsKt.toMutableList(var14.values())
   }

   private fun saveFrame() {
      if (this.removeEntities.isEmpty()
         && this.removePoints.isEmpty()
         && this.addEntities.isEmpty()
         && this.updateEntities.isEmpty()
         && this.updatePoints.isEmpty()) {
         this.frames.add(null)
      } else {
         this.frames.add(RecordingFrame(this.removeEntities, this.removePoints, this.addEntities, this.updateEntities, this.updatePoints))
      }
   }

   private fun resetData() {
      this.removeEntities = ArrayList<>()
      this.removePoints = ArrayList<>()
      this.addEntities = ArrayList<>()
      this.updateEntities = ArrayList<>()
      this.updatePoints = ArrayList<>()
   }

   public companion object
}
