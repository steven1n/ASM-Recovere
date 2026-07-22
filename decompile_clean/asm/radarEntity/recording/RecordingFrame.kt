package com.gitlab.minecraft_defense_force.asm.radarEntity.recording

import kotlin.jvm.internal.Intrinsics

public data class RecordingFrame(removeEntities: List<Int>,
   removePoints: List<String>,
   addEntities: List<RecordingRadarEntity>,
   updateEntities: List<RecordingRadarEntity>,
   updatePoints: List<RecordingPoint>
) {
   public final val removeEntities: List<Int>
   public final val removePoints: List<String>
   public final val addEntities: List<RecordingRadarEntity>
   public final val updateEntities: List<RecordingRadarEntity>
   public final val updatePoints: List<RecordingPoint>

   init {
      Intrinsics.checkParameterIsNotNull(removeEntities, "removeEntities")
      Intrinsics.checkParameterIsNotNull(removePoints, "removePoints")
      Intrinsics.checkParameterIsNotNull(addEntities, "addEntities")
      Intrinsics.checkParameterIsNotNull(updateEntities, "updateEntities")
      Intrinsics.checkParameterIsNotNull(updatePoints, "updatePoints")
      super()
      this.removeEntities = removeEntities
      this.removePoints = removePoints
      this.addEntities = addEntities
      this.updateEntities = updateEntities
      this.updatePoints = updatePoints
   }

   public operator fun component1(): List<Int> {
      return this.removeEntities
   }

   public operator fun component2(): List<String> {
      return this.removePoints
   }

   public operator fun component3(): List<RecordingRadarEntity> {
      return this.addEntities
   }

   public operator fun component4(): List<RecordingRadarEntity> {
      return this.updateEntities
   }

   public operator fun component5(): List<RecordingPoint> {
      return this.updatePoints
   }

   public fun copy(
      removeEntities: List<Int> = this.removeEntities,
      removePoints: List<String> = this.removePoints,
      addEntities: List<RecordingRadarEntity> = this.addEntities,
      updateEntities: List<RecordingRadarEntity> = this.updateEntities,
      updatePoints: List<RecordingPoint> = this.updatePoints
   ): RecordingFrame {
      return RecordingFrame(removeEntities, removePoints, addEntities, updateEntities, updatePoints)
   }

   public override fun toString(): String {
      return StringBuilder().append("RecordingFrame(removeEntities=").append(this.removeEntities).append(", removePoints=").append(this.removePoints).append(", addEntities=").append(this.addEntities).append(", updateEntities=").append(this.updateEntities).append(", updatePoints=").append(this.updatePoints).append(")").toString()
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          if (this.removeEntities != null)
                                             this.removeEntities.hashCode()
                                             else
                                             0
                                       )
                                       * 31
                                    + (
                                       if (this.removePoints != null)
                                          this.removePoints.hashCode()
                                          else
                                          0
                                    )
                              )
                              * 31
                           + (
                              if (this.addEntities != null)
                                 this.addEntities.hashCode()
                                 else
                                 0
                           )
                     )
                     * 31
                  + (
                     if (this.updateEntities != null)
                        this.updateEntities.hashCode()
                        else
                        0
                  )
            )
            * 31
         + (if (this.updatePoints != null) this.updatePoints.hashCode() else 0)
      }

   public override operator fun equals(other: Any?): Boolean {
      label29@
      if (this != var1) {
         return var1 is RecordingFrame
            && Intrinsics.areEqual(this.removeEntities, (var1 as RecordingFrame).removeEntities)
            && Intrinsics.areEqual(this.removePoints, (var1 as RecordingFrame).removePoints)
            && Intrinsics.areEqual(this.addEntities, (var1 as RecordingFrame).addEntities)
            && Intrinsics.areEqual(this.updateEntities, (var1 as RecordingFrame).updateEntities)
            && Intrinsics.areEqual(this.updatePoints, (var1 as RecordingFrame).updatePoints)
         } else {
         return true
      }
   }
}
