# 精读材料: LSDOperationMessage
> 源文件: asm/network/tileSync/LSDOperationMessage.kt  总行数: 215

## 类声明
```
public class LSDOperationMessage : TileEntityMessage {
private final lateinit var op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation
@JvmStatic
public LSDOperationMessage.Companion Companion = LSDOperationMessage.Companion(null);

```

## 算法密集方法（2个，建议逐行精读）

### `public open fun onMessage(message: LSDOperationMessage, ctx: MessageContext): IMessage? {`  (行 33-49, 17行)
```kotlin
      public open fun onMessage(message: LSDOperationMessage, ctx: MessageContext): IMessage? {
         var var10000: TileLSD = LSDOperationMessage.access$getTileEntity(message, ctx)
         if (var10000 !is TileLSD) {
            var10000 = null
         }

         var10000 = var10000
         if (var10000 != null) {
            Logger.info(StringBuilder().append("received LSD operation: ").append(LSDOperationMessage.access$getOp$p(message).getClass().getSimpleName()).toString())
            LSDOperationMessage.access$getOp$p(message).run(var10000)
            return null
         } else {
            val `$this$packetErrorLog$iv`: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(LSDOperationMessage.class).getSimpleName()).append(": ").append(StringBuilder().append(LSDOperationMessage.access$getPos$p(message)).append(" is not TileLSD").toString()).toString())
            return null as IMessage
         }
      }
```

### `private sealed class Operation private constructor() {`  (行 80-213, 134行)
```kotlin
   private sealed class Operation private constructor() {
      @JvmStatic
      public LSDOperationMessage.Operation.Companion Companion = LSDOperationMessage.Operation.Companion(null);

      public abstract fun write(buf: ByteBuf) {
      }

      public abstract fun run(lsd: TileLSD) {
      }

      public companion object {
         public fun read(buf: ByteBuf): com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation {
var var10000: LSDOperationMessage.Operation
            when (buf.readByte()) {
               0 -> var10000 = LSDOperationMessage.Operation.Pause.INSTANCE
               1 -> var10000 = LSDOperationMessage.Operation.Restart.INSTANCE
               2 -> var10000 = LSDOperationMessage.Operation.Speed(buf.readInt())
               3 -> var10000 = LSDOperationMessage.Operation.OpenShowRadarOnly.INSTANCE
               4 -> var10000 = LSDOperationMessage.Operation.OpenRecordingRadar.INSTANCE
               5 -> {
                  val var10: java.lang.String = ByteBufUtils.readUTF8String(buf)
                  var10000 = LSDOperationMessage.Operation.OpenRecordedRadar(var10)
               }
               6 -> var10000 = LSDOperationMessage.Operation.ShowRecordedDataNames.INSTANCE
               else -> throw IllegalStateException(
                     "unsupported operation tag".toString()
                  ) as java.lang.Throwable
            }

            return var10000
         }
      }

      public class OpenRecordedRadar(name: String) : LSDOperationMessage.Operation {
         public final val name: String

         public override fun write(buf: ByteBuf) {
            buf.writeByte(5)
            ByteBufUtils.writeUTF8String(buf, this.name)
         }

         public override fun run(lsd: TileLSD) {
            lsd.recordedRadar(this.name)
         }

         init {
            Intrinsics.checkParameterIsNotNull(name, "name")
            super(null)
            this.name = name
         }
      }

      public object OpenRecordingRadar : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.OpenRecordingRadar INSTANCE = LSDOperationMessage.Operation.OpenRecordingRadar();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(4)
         }

         public override fun run(lsd: TileLSD) {
            lsd.recordingRadar()
         }
      }

      public object OpenShowRadarOnly : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.OpenShowRadarOnly INSTANCE = LSDOperationMessage.Operation.OpenShowRadarOnly();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(3)
         }

         public override fun run(lsd: TileLSD) {
            lsd.showRadarOnly()
         }
      }

      public object Pause : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.Pause INSTANCE = LSDOperationMessage.Operation.Pause();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(0)
         }

         public override fun run(lsd: TileLSD) {
            lsd.pause()
         }
      }

      public object Restart : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.Restart INSTANCE = LSDOperationMessage.Operation.Restart();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(1)
         }

         public override fun run(lsd: TileLSD) {
            lsd.restart()
         }
      }

      public object ShowRecordedDataNames : LSDOperationMessage.Operation() {
         @JvmStatic
         public LSDOperationMessage.Operation.ShowRecordedDataNames INSTANCE = LSDOperationMessage.Operation.ShowRecordedDataNames();

         public override fun write(buf: ByteBuf) {
            buf.writeByte(6)
         }

         public override fun run(lsd: TileLSD) {
            lsd.showRecordedDataNames()
         }
      }

      public class Speed(speed: Int) : LSDOperationMessage.Operation() {
         public final val speed: Int

         public override fun write(buf: ByteBuf) {
            buf.writeByte(2)
            buf.writeInt(this.speed)
         }

         public override fun run(lsd: TileLSD) {
            lsd.playingSpeed(this.speed)
         }

         init {
            this.speed = speed
         }
      }
   }
```

## 简单方法（10个，getter/setter/短方法，折叠）
- `public LSDOperationMessage.Companion Companion = LSDOperationMessage.Companion(null);` (行18)
- `protected override fun read(buf: ByteBuf) {` (行24)
- `private constructor(lsd: TileLSD, op: com.gitlab.minecraft_defense_force.asm.network.tileSync.LSDOperationMessage.Operation) : super(lsd) {` (行28)
- `public fun pause(lsd: TileLSD): LSDOperationMessage {` (行51)
- `public fun restart(lsd: TileLSD): LSDOperationMessage {` (行55)
- `public fun speed(lsd: TileLSD, speed: Int): LSDOperationMessage {` (行59)
- `public fun showRadarOnly(tile: TileLSD): LSDOperationMessage {` (行63)
- `public fun recordingRadar(tile: TileLSD): LSDOperationMessage {` (行67)
- `public fun recordedRadar(tile: TileLSD, name: String): LSDOperationMessage {` (行71)
- `public fun showRecordedDataNames(tile: TileLSD): LSDOperationMessage {` (行75)
