package com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint

import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import com.gitlab.minecraft_defense_force.asm.vector.Vec3D
import java.io.DataInput
import java.io.DataOutput
import kotlin.jvm.internal.Intrinsics

public data class DebugPointData(id: String, name: String, pos: Vec3D) {
   public final val id: String
   public final val name: String
   public final val pos: Vec3D

   public fun writeData(dos: DataOutput) {
      dos.writeUTF(this.id)
      dos.writeUTF(this.name)
      UtilKt.writeVec3D(dos, this.pos)
   }

   init {
      Intrinsics.checkParameterIsNotNull(id, "id")
      Intrinsics.checkParameterIsNotNull(name, "name")
      Intrinsics.checkParameterIsNotNull(pos, "pos")
      super()
      this.id = id
      this.name = name
      this.pos = pos
   }

   public constructor(info: DebugPointInfo) : Intrinsics.checkParameterIsNotNull(info, "info") {
      this(info.id, info.name, info.pos)
   }

   public operator fun component1(): String {
      return this.id
   }

   public operator fun component2(): String {
      return this.name
   }

   public operator fun component3(): Vec3D {
      return this.pos
   }

   public fun copy(id: String = this.id, name: String = this.name, pos: Vec3D = this.pos): DebugPointData {
      return DebugPointData(id, name, pos)
   }

   public override fun toString(): String {
      return StringBuilder().append("DebugPointData(id=").append(this.id).append(", name=").append(this.name).append(", pos=").append(this.pos).append(")").toString()
   }

   public override fun hashCode(): Int {
      return (
               (if (this.id != null) this.id.hashCode() else 0) * 31
                  + (if (this.name != null) this.name.hashCode() else 0)
            )
            * 31
         + (if (this.pos != null) this.pos.hashCode() else 0)
      }

   public override operator fun equals(other: Any?): Boolean {
      label25@
      if (this != var1) {
         return var1 is DebugPointData
            && Intrinsics.areEqual(this.id, (var1 as DebugPointData).id)
            && Intrinsics.areEqual(this.name, (var1 as DebugPointData).name)
            && Intrinsics.areEqual(this.pos, (var1 as DebugPointData).pos)
         } else {
         return true
      }
   }

   public companion object {
      public fun readData(dis: DataInput): DebugPointData {
         val id: java.lang.String = dis.readUTF()
         val name: java.lang.String = dis.readUTF()
         val pos: Vec3D = UtilKt.readVec3D(dis)
         return DebugPointData(id, name, pos)
      }

      public fun readUpdateData(dis: DataInput): Pair<String, DebugPointData?> {
         val id: java.lang.String = dis.readUTF()
         val name: java.lang.String = dis.readUTF()
         if (Intrinsics.areEqual(name, DebugPointDataKt.access$getRESERVED_NAME$p())) {
            return TuplesKt.to(id, null)
         } else {
            val pos: Vec3D = UtilKt.readVec3D(dis)
            return TuplesKt.to(id, DebugPointData(id, name, pos))
         }
      }
   }
}
