package com.gitlab.minecraft_defense_force.asm.vector

import com.gitlab.minecraft_defense_force.asm.toolStruct.KotlinUtil
import io.netty.buffer.ByteBuf
import java.io.DataInput
import java.io.DataOutput
import java.util.UUID
import kotlin.jvm.internal.Intrinsics
import net.minecraft.util.AxisAlignedBB
import net.minecraft.util.EnumFacing

private final val Vec3IOrgin: Vec3I = Vec3I(0, 0, 0)

public fun List<Vec3D>.average(): Vec3D {
   var totalX: Double = 0.0
   var totalY: Double = 0.0
   var totalZ: Double = 0.0
   val thisSize: Int = `$this$average`.size()
   val var9: java.util.Iterator = `$this$average`.iterator()

   while (var9.hasNext()) {
      val pos: Vec3D = var9.next() as Vec3D
      totalX += pos.x / thisSize
      totalY += pos.y / thisSize
      totalZ += pos.z / thisSize
   }

   return Vec3D(totalX, totalY, totalZ)
}

public fun Vec3D.rotateFromSouthAroundBlockCenter(fetching: EnumFacing): Vec3D {
   when (UtilKt$WhenMappings.$EnumSwitchMapping$0[fetching.ordinal()]) {
      1 -> return Vec3D(`$this$rotateFromSouthAroundBlockCenter`.x, 1 - `$this$rotateFromSouthAroundBlockCenter`.z, `$this$rotateFromSouthAroundBlockCenter`.y)
      2 -> return Vec3D(`$this$rotateFromSouthAroundBlockCenter`.x, `$this$rotateFromSouthAroundBlockCenter`.z, 1 - `$this$rotateFromSouthAroundBlockCenter`.y)
      3 -> return Vec3D(
            1 - `$this$rotateFromSouthAroundBlockCenter`.x, `$this$rotateFromSouthAroundBlockCenter`.y, 1 - `$this$rotateFromSouthAroundBlockCenter`.z
         )
      4 -> return Vec3D(`$this$rotateFromSouthAroundBlockCenter`.x, `$this$rotateFromSouthAroundBlockCenter`.y, `$this$rotateFromSouthAroundBlockCenter`.z)
      5 -> return Vec3D(1 - `$this$rotateFromSouthAroundBlockCenter`.z, `$this$rotateFromSouthAroundBlockCenter`.y, `$this$rotateFromSouthAroundBlockCenter`.x)
      6 -> return Vec3D(`$this$rotateFromSouthAroundBlockCenter`.z, `$this$rotateFromSouthAroundBlockCenter`.y, 1 - `$this$rotateFromSouthAroundBlockCenter`.x)
      else -> throw NoWhenBranchMatchedException()
   }
}

public final val xzVec: Vec2D
   public final get() {
      return Vec2D(`$this$xzVec`.x, `$this$xzVec`.z)
   }


public fun Vec3I.up(): Vec3I {
   return Vec3I(`$this$up`.x, `$this$up`.y + 1, `$this$up`.z)
}

public fun Vec3I.down(): Vec3I {
   return Vec3I(`$this$down`.x, `$this$down`.y - 1, `$this$down`.z)
}

public fun Vec3I.south(): Vec3I {
   return Vec3I(`$this$south`.x, `$this$south`.y, `$this$south`.z + 1)
}

public fun Vec3I.north(): Vec3I {
   return Vec3I(`$this$north`.x, `$this$north`.y, `$this$north`.z - 1)
}

public fun Vec3I.east(): Vec3I {
   return Vec3I(`$this$east`.x + 1, `$this$east`.y, `$this$east`.z)
}

public fun Vec3I.west(): Vec3I {
   return Vec3I(`$this$west`.x - 1, `$this$west`.y, `$this$west`.z)
}

public final val orgin: Vec3I
   public final get() {
      return Vec3IOrgin
   }


public operator fun AxisAlignedBB.plus(other: Vec3I): AxisAlignedBB {
   return KotlinUtil.AxisAlignedBB(KotlinUtil.getMin(`$this$plus`).plus(other), KotlinUtil.getMax(`$this$plus`).plus(other))
}

public operator fun AxisAlignedBB.plus(other: Vec3D): AxisAlignedBB {
   return KotlinUtil.AxisAlignedBB(KotlinUtil.getMin(`$this$plus`).plus(other), KotlinUtil.getMax(`$this$plus`).plus(other))
}

public operator fun Vec3I.plus(other: AxisAlignedBB): AxisAlignedBB {
   return UtilKt.plus(other, `$this$plus`)
}

public operator fun Vec3D.plus(other: AxisAlignedBB): AxisAlignedBB {
   return UtilKt.plus(other, `$this$plus`)
}

public fun DataInput.readVec3D(): Vec3D {
   return Vec3D(
      `$this$readVec3D`.readDouble(),
      `$this$readVec3D`.readDouble(),
      `$this$readVec3D`.readDouble()
   )
}

public fun DataOutput.writeVec3D(vec: Vec3D) {
   `$this$writeVec3D`.writeDouble(vec.x)
   `$this$writeVec3D`.writeDouble(vec.y)
   `$this$writeVec3D`.writeDouble(vec.z)
}

public fun DataInput.readVec3I(): Vec3I {
   return Vec3I(
      `$this$readVec3I`.readInt(),
      `$this$readVec3I`.readInt(),
      `$this$readVec3I`.readInt()
   )
}

public fun DataOutput.writeVec3I(vec: Vec3I) {
   `$this$writeVec3I`.writeInt(vec.x)
   `$this$writeVec3I`.writeInt(vec.y)
   `$this$writeVec3I`.writeInt(vec.z)
}

public fun ByteBuf.readVec3D(): Vec3D {
   return Vec3D(
      `$this$readVec3D`.readDouble(),
      `$this$readVec3D`.readDouble(),
      `$this$readVec3D`.readDouble()
   )
}

public fun ByteBuf.writeVec3D(vec: Vec3D) {
   `$this$writeVec3D`.writeDouble(vec.x)
   `$this$writeVec3D`.writeDouble(vec.y)
   `$this$writeVec3D`.writeDouble(vec.z)
}

public fun ByteBuf.readVec3I(): Vec3I {
   return Vec3I(
      `$this$readVec3I`.readInt(),
      `$this$readVec3I`.readInt(),
      `$this$readVec3I`.readInt()
   )
}

public fun ByteBuf.writeVec3I(vec: Vec3I) {
   `$this$writeVec3I`.writeInt(vec.x)
   `$this$writeVec3I`.writeInt(vec.y)
   `$this$writeVec3I`.writeInt(vec.z)
}

public fun ByteBuf.readUUID(): UUID {
   return UUID(
      `$this$readUUID`.readLong(),
      `$this$readUUID`.readLong()
   )
}

public fun ByteBuf.writeUUID(vec: UUID) {
   `$this$writeUUID`.writeLong(vec.getMostSignificantBits())
   `$this$writeUUID`.writeLong(vec.getLeastSignificantBits())
}
