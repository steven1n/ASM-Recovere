package com.gitlab.minecraft_defense_force.asm.toolStruct

import io.netty.buffer.ByteBuf
import java.io.DataInput
import java.io.DataOutput
import kotlin.jvm.internal.Intrinsics

public fun DataInput.readMissileId(): MissileId {
   return MissileId.constructor-impl(`$this$readMissileId`.readInt())
}

public fun DataOutput.writeMissileId(missileId: MissileId) {
   `$this$writeMissileId`.writeInt(missileId)
}

public fun ByteBuf.readMissileId(): MissileId {
   return MissileId.constructor-impl(`$this$readMissileId`.readInt())
}

public fun ByteBuf.writeMissileId(missileId: MissileId): ByteBuf {
   val var10000: ByteBuf = `$this$writeMissileId`.writeInt(missileId)
   return var10000
}

public fun DataInput.readGunLIId(): GunLIId {
   return GunLIId.constructor-impl(`$this$readGunLIId`.readInt())
}

public fun DataOutput.writeGunLIId(GunLIId: GunLIId) {
   `$this$writeGunLIId`.writeInt(GunLIId)
}

public fun ByteBuf.readGunLIId(): GunLIId {
   return GunLIId.constructor-impl(`$this$readGunLIId`.readInt())
}

public fun ByteBuf.writeGunLIId(GunLIId: GunLIId): ByteBuf {
   val var10000: ByteBuf = `$this$writeGunLIId`.writeInt(GunLIId)
   return var10000
}
