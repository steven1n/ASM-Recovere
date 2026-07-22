package com.gitlab.minecraft_defense_force.asm.radarEntity.debugPoint

import com.gitlab.minecraft_defense_force.asm.vector.UtilKt
import java.io.DataOutput
import kotlin.collections.Map.Entry
import kotlin.jvm.internal.Intrinsics

private final val RESERVED_NAME: String = "\u0001\u0001\u0001\u0001"

public fun Entry<String, DebugPointData?>.writeUpdateData(dos: DataOutput) {
   dos.writeUTF(`$this$writeUpdateData`.getKey() as java.lang.String)
   val value: DebugPointData = `$this$writeUpdateData`.getValue() as DebugPointData
   if (value == null) {
      dos.writeUTF(RESERVED_NAME)
   } else {
      dos.writeUTF(value.getName())
      UtilKt.writeVec3D(dos, value.getPos())
   }
}
