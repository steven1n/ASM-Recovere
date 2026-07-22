package com.gitlab.minecraft_defense_force.asm.radarEntity

import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointData
import com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint.DebugPointInfo
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.util.ArrayList
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap
import kotlin.jvm.internal.Intrinsics

public abstract class CommonEntityRadarAccess {
   private final val debugPointMap: ConcurrentHashMap<String, DebugPointInfo> = ConcurrentHashMap()
   private final val debugPointUpdates: MutableSet<String> = Collections.newSetFromMap(ConcurrentHashMap())

   public fun setDebugPoint(id: String, pos: Vec3D, name: String) {
      if (id.length() <= 0) {
         throw IllegalArgumentException(
            "id must not empty".toString()
         ) as java.lang.Throwable
      } else if (name.length() <= 0) {
         throw IllegalArgumentException(
            "name must not empty".toString()
         ) as java.lang.Throwable
      } else {
         val var11: DebugPointInfo = DebugPointInfo(this, name, id)
         var var10000: DebugPointInfo = this.debugPointMap.putIfAbsent(id, var11) as DebugPointInfo
         if (var10000 == null) {
            var10000 = var11
         }

         var10000.setName(name)
         var10000.setPos(pos)
      }
   }

   public fun getAllDebugPoint(): Collection<DebugPointInfo> {
      val var10000: java.util.Collection = this.debugPointMap.values()
      return var10000
   }

   public fun removeDebugPoint(id: String) {
      if (this.debugPointMap.remove(id)
         != null) {
         this.updateDebugPoint$ASM__1_7_10_(id)
      }
   }

   internal fun updateDebugPoint(id: String) {
      this.debugPointUpdates.add(id)
   }

   protected fun setDebugPoints(debugPoints: List<DebugPointData>) {
      this.debugPointMap.clear()
      val var3: java.util.Iterator = debugPoints.iterator()

      while (var3.hasNext()) {
         val debugPoint: DebugPointData = var3.next() as DebugPointData
         this.debugPointMap.put(debugPoint.getId(), DebugPointInfo(this, debugPoint))
      }
   }

   protected open fun getUpdateMap(): Map<String, DebugPointData?> {
      val var10000: java.util.Set = this.debugPointUpdates
      val `destination$iv$iv`: java.util.Collection = ArrayList(
         CollectionsKt.collectionSizeOrDefault(var10000, 10)
      )
      val var6: java.util.Iterator = var10000.iterator()

      while (var6.hasNext()) {
         val it: java.lang.String = var6.next() as java.lang.String
         var var19: java.lang.String = it
         val var10001: DebugPointInfo = this.debugPointMap.get(it) as DebugPointInfo
         val var20: DebugPointData
         if (var10001 != null) {
            val var16: DebugPointData = DebugPointData(var10001)
            var19 = it
            var20 = var16
         } else {
            var20 = null
         }

         `destination$iv$iv`.add(TuplesKt.to(var19, var20))
      }

      return MapsKt.toMap(`destination$iv$iv` as java.util.List)
   }
}
