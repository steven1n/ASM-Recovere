package com.gitlab.minecraft_defense_force.asm.radarEntity.recording

import kotlin.jvm.internal.Intrinsics

public data class RecordingData(frames: List<RecordingFrame?>, intervalTick: Int) {
   public final val frames: List<RecordingFrame?>
   public final val intervalTick: Int

   init {
      Intrinsics.checkParameterIsNotNull(frames, "frames")
      super()
      this.frames = frames
      this.intervalTick = intervalTick
   }

   public operator fun component1(): List<RecordingFrame?> {
      return this.frames
   }

   public operator fun component2(): Int {
      return this.intervalTick
   }

   public fun copy(frames: List<RecordingFrame?> = this.frames, intervalTick: Int = this.intervalTick): RecordingData {
      return RecordingData(frames, intervalTick)
   }

   public override fun toString(): String {
      return StringBuilder().append("RecordingData(frames=").append(this.frames).append(", intervalTick=").append(this.intervalTick).append(")").toString()
   }

   public override fun hashCode(): Int {
      return (if (this.frames != null) this.frames.hashCode() else 0) * 31
         + this.intervalTick
      }

   public override operator fun equals(other: Any?): Boolean {
      label23@
      if (this != var1) {
         return var1 is RecordingData
            && Intrinsics.areEqual(this.frames, (var1 as RecordingData).frames)
            && this.intervalTick == (var1 as RecordingData).intervalTick
         } else {
         return true
      }
   }
}
