package com.gitlab.minecraft_defense_force.asm.network

import io.netty.buffer.ByteBuf
import java.io.OutputStream
import kotlin.jvm.internal.Intrinsics

private class ByteBufOutputStream(buf: ByteBuf) : OutputStream {
   public final val buf: ByteBuf

   public override fun write(b: Int) {
      this.buf.writeByte(b)
   }

   public override fun write(b: ByteArray, off: Int, len: Int) {
      this.buf.writeBytes(b, off, len)
   }

   init {
      Intrinsics.checkParameterIsNotNull(buf, "buf")
      super()
      this.buf = buf
   }
}
