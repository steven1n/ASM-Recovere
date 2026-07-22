package com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint

import com.gitlab.minecraft_defense_force.asm.radarEntity.CommonEntityRadarAccess
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import kotlin.jvm.internal.Intrinsics

public class DebugPointInfo(era: CommonEntityRadarAccess, name: String, id: String) {
   private final lateinit var _pos: Vec3D
   private final val era: CommonEntityRadarAccess

   public final var name: String
      internal set

   public final val id: String

   public final var pos: Vec3D
      public final get() {
         return this._pos
      }

      public final set(value) {
         run label21@{
            if (this._pos != null) {
               if (!(
                  Intrinsics.areEqual(this._pos, value) xor true
               )) {
                  return@label21
               }
            }

            this.era.updateDebugPoint$ASM__1_7_10_(this.id)
         }

         this._pos = value
      }


   public operator fun component1(): String {
      return this.id
   }

   public operator fun component2(): Vec3D {
      return this.getPos()
   }

   public operator fun component3(): String {
      return this.name
   }

   init {
      Intrinsics.checkParameterIsNotNull(era, "era")
      Intrinsics.checkParameterIsNotNull(name, "name")
      Intrinsics.checkParameterIsNotNull(id, "id")
      super()
      this.era = era
      this.name = name
      this.id = id
   }

   public constructor(era: CommonEntityRadarAccess, debugPoint: DebugPointData) : Intrinsics.checkParameterIsNotNull(era, "era") {
      Intrinsics.checkParameterIsNotNull(debugPoint, "debugPoint")
      this(era, debugPoint.name, debugPoint.id)
      this._pos = debugPoint.pos
   }
}
