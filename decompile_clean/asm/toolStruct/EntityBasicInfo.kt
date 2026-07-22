package com.gitlab.minecraft_defense_force.asm.toolStruct

import com.gitlab.minecraft_defense_force.asm.radarEntity.Ally
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

public data class EntityBasicInfo(trackNo: Int, ally: Ally, complexTrackNo: Int?) : Serializable {
   public final val trackNo: Int

   public final var ally: Ally
      internal set

   public final var complexTrackNo: Int?
      internal set

   @JvmStatic
   private long serialVersionUID = 0L;
   @JvmStatic
   public EntityBasicInfo.Companion Companion = EntityBasicInfo.Companion(null);

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true
      } else if (Intrinsics.areEqual(this.getClass(), if (other != null) other.getClass() else null) xor true) {
         return false
      } else if (other == null) {
         throw TypeCastException("null cannot be cast to non-null type com.gitlab.minecraft_defense_force.asm.toolStruct.EntityBasicInfo")
      } else {
         return this.trackNo == (other as EntityBasicInfo).trackNo
      }
   }

   public override fun hashCode(): Int {
      return this.trackNo
   }

   init {
      Intrinsics.checkParameterIsNotNull(ally, "ally")
      super()
      this.trackNo = trackNo
      this.ally = ally
      this.complexTrackNo = complexTrackNo
   }

   public constructor(TrNo: Int, complexTrackNo: Int?) : this(TrNo, Ally.Unknown, complexTrackNo)
   public operator fun component1(): Int {
      return this.trackNo
   }

   public operator fun component2(): Ally {
      return this.ally
   }

   public operator fun component3(): Int? {
      return this.complexTrackNo
   }

   public fun copy(trackNo: Int = this.trackNo, ally: Ally = this.ally, complexTrackNo: Int? = this.complexTrackNo): EntityBasicInfo {
      return EntityBasicInfo(trackNo, ally, complexTrackNo)
   }

   public override fun toString(): String {
      return StringBuilder().append("EntityBasicInfo(trackNo=").append(this.trackNo).append(", ally=").append(this.ally).append(", complexTrackNo=").append(this.complexTrackNo).append(")").toString()
   }

   public companion object
}
