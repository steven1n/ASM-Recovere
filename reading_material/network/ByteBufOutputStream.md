# 精读材料: ByteBufOutputStream
> 源文件: asm/network/ByteBufOutputStream.kt  总行数: 24

## 算法密集方法（1个，建议逐行精读）

### `private class ByteBufOutputStream(buf: ByteBuf) : OutputStream {`  (行 7-23, 17行)
```kotlin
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
```

## 简单方法（0个，getter/setter/短方法，折叠）
