# 精读材料: PositionSoundMessage
> 源文件: asm/network/other/PositionSoundMessage.kt  总行数: 112

## 类声明
```
public class PositionSoundMessage : IMessage {
private final lateinit var sound: String

private final var x: Int by Delegates.INSTANCE.notNull()
```

## 算法密集方法（2个，建议逐行精读）

### `public open fun fromBytes(buf: ByteBuf) {`  (行 51-69, 19行)
```kotlin
   public open fun fromBytes(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var11: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataInputStream = var11 as DataInputStream
         this.x = var11 as DataInputStream.readInt()
         this.y = it.readInt()
         this.z = it.readInt()
         val var10001: java.lang.String = it.readUTF()
         this.sound = var10001
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var11, var4)
      }
   }
```

### `public open fun toBytes(buf: ByteBuf) {`  (行 71-87, 17行)
```kotlin
   public open fun toBytes(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val it: DataOutputStream = var2 as DataOutputStream
         var2 as DataOutputStream.writeInt(this.x)
         it.writeInt(this.y)
         it.writeInt(this.z)
         it.writeUTF(this.sound)
      } catch (var9: java.lang.Throwable) {
         var4 = var9
         throw var9
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }
```

## 简单方法（8个，getter/setter/短方法，折叠）
- `private final var x: Int by Delegates.INSTANCE.notNull()` (行21)
- `private final set(<set-?>) {` (行26)
- `private final var y: Int by Delegates.INSTANCE.notNull()` (行31)
- `private final set(<set-?>) {` (行36)
- `private final var z: Int by Delegates.INSTANCE.notNull()` (行41)
- `private final set(<set-?>) {` (行46)
- `public constructor(sound: String, x: Int, y: Int, z: Int) : Intrinsics.checkParameterIsNotNull(sound, "sound") {` (行89)
- `public open fun onMessage(message: PositionSoundMessage, ctx: MessageContext): IMessage? {` (行101)
