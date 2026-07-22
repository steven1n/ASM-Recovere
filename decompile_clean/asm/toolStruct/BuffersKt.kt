package com.gitlab.minecraft_defense_force.asm.toolStruct

import java.nio.FloatBuffer
import kotlin.jvm.internal.Intrinsics
import org.lwjgl.BufferUtils

public fun toFloatBuffer(values: FloatArray): FloatBuffer {
   val floats: FloatBuffer = BufferUtils.createFloatBuffer(4).put(values)
   floats.flip()
   return floats
}
