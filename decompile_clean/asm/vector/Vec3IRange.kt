package com.gitlab.minecraft_defense_force.asm.vector

import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.markers.KMappedMarker

public class Vec3IRange(start: Vec3I, endInclusive: Vec3I) : java.lang.Iterable<Vec3I>, KMappedMarker {
   public final val start: Vec3I
   public final val endInclusive: Vec3I

   public operator fun contains(value: Vec3I): Boolean {
      return this.start.x >= value.x
         || value.x >= this.endInclusive.x
         || this.start.y >= value.y
         || value.y >= this.endInclusive.y
         || this.start.z >= value.z
         || value.z >= this.endInclusive.z
      }

   public override operator fun iterator(): Iterator<Vec3I> {
      return SequencesKt.iterator({
            return this.create(var1, var2 as Continuation) as <unrepresentable>.invokeSuspend(Unit.INSTANCE)
         } as Function2)
   }

   public fun isEmpty(): Boolean {
      return this.start.x >= this.endInclusive.x || this.start.y >= this.endInclusive.y || this.start.z >= this.endInclusive.z
   }

   init {
      Intrinsics.checkParameterIsNotNull(start, "start")
      Intrinsics.checkParameterIsNotNull(endInclusive, "endInclusive")
      super()
      this.start = start
      this.endInclusive = endInclusive
   }
}
