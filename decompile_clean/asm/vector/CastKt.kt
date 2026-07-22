package com.gitlab.minecraft_defense_force.asm.vector

import kotlin.jvm.internal.Intrinsics

public fun Vec3D.toVec3I(): Vec3I {
   return Vec3I((int)`$this$toVec3I`.x, (int)`$this$toVec3I`.y, (int)`$this$toVec3I`.z)
}

public fun Vec3D.floor(): Vec3D {
   return Vec3D(
      Math.floor(`$this$floor`.x),
      Math.floor(`$this$floor`.y),
      Math.floor(`$this$floor`.z)
   )
}

public fun Vec3D.ceil(): Vec3D {
   return Vec3D(
      Math.ceil(`$this$ceil`.x),
      Math.ceil(`$this$ceil`.y),
      Math.ceil(`$this$ceil`.z)
   )
}

public fun Vec3I.toVec3D(): Vec3D {
   return Vec3D((double)`$this$toVec3D`.x, (double)`$this$toVec3D`.y, (double)`$this$toVec3D`.z)
}
