# 精读材料: RadarDataUpdateMessage
> 源文件: asm/network/radar/RadarDataUpdateMessage.kt  总行数: 257

## 类声明
```
public class RadarDataUpdateMessage : IMessage {
private final lateinit var addEntityList: List<ClientRadarEntityData>
private final lateinit var upEntityList: List<ClientRadarEntityData>
private final lateinit var delEntityList: List<Int>
private final lateinit var updateMap: Map<String, DebugPointData?>
@JvmStatic
private Logger logger = com.gitlab.minecraft_defense_force.asm.Logger.get();
@JvmStatic
```

## 算法密集方法（3个，建议逐行精读）

### `public RadarDataUpdateMessage.Companion Companion = RadarDataUpdateMessage.Companion(null);`  (行 37-86, 50行)
```kotlin
   public RadarDataUpdateMessage.Companion Companion = RadarDataUpdateMessage.Companion(null);

   public open fun toBytes(buf: ByteBuf) {
      val var2: Closeable = KotlinUtilKt.forData(KotlinUtilKt.gzip$default(KotlinUtilKt.outputStream(buf), 0, false, 3, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dos: DataOutputStream = var2 as DataOutputStream
         var `$this$writeCollection$iv`: DataOutput = var2 as DataOutputStream
         var `list$iv`: java.util.List = this.addEntityList
         `$this$writeCollection$iv`.writeInt(this.addEntityList.size())
         var it: java.util.Iterator = `list$iv`.iterator()

         while (it.hasNext()) {
            it.next() as ClientRadarEntityData.writeData(dos)
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.upEntityList
         `$this$writeCollection$iv`.writeInt(this.upEntityList.size())
         it = `list$iv`.iterator()

         while (it.hasNext()) {
            it.next() as ClientRadarEntityData.writeData(dos)
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.delEntityList
         `$this$writeCollection$iv`.writeInt(this.delEntityList.size())
         it = `list$iv`.iterator()

         while (it.hasNext()) {
            dos.writeInt(it.next() as java.lang.Number.intValue())
         }

         `$this$writeCollection$iv` = dos
         `list$iv` = this.updateMap.entrySet()
         `$this$writeCollection$iv`.writeInt(`list$iv`.size())
         val var33: java.util.Iterator = `list$iv`.iterator()

         while (var33.hasNext()) {
            DebugPointDataKt.writeUpdateData(var33.next() as Entry, dos)
         }
      } catch (var19: java.lang.Throwable) {
         var4 = var19
         throw var19
      } finally {
         CloseableKt.closeFinally(var2, var4)
      }
   }
```

### `public open fun fromBytes(buf: ByteBuf) {`  (行 88-141, 54行)
```kotlin
   public open fun fromBytes(buf: ByteBuf) {
      val var10000: ByteArray = buf.readBytes(buf.readableBytes()).array()
      val var27: Closeable = KotlinUtilKt.toData(KotlinUtilKt.gunzip$default(ByteArrayInputStream(var10000), 0, 1, null))
      var var4: java.lang.Throwable = null as java.lang.Throwable

      try {
         val dis: DataInputStream = var27 as DataInputStream
         var `$this$readList$iv`: DataInput = var27 as DataInputStream
         var `collection$iv$iv`: java.util.Collection = ArrayList()
         var `size$iv$iv`: Int = `$this$readList$iv`.readInt()
         var var54: Int = 0

         for (var16 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(ClientRadarEntityData.Companion.readData(dis))
         }

         this.addEntityList = `collection$iv$iv` as MutableList<ClientRadarEntityData>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var61 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(ClientRadarEntityData.Companion.readData(dis))
         }

         this.upEntityList = `collection$iv$iv` as MutableList<ClientRadarEntityData>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var62 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(Integer.valueOf(dis.readInt()))
         }

         this.delEntityList = `collection$iv$iv` as MutableList<Int>
         `$this$readList$iv` = dis
         `collection$iv$iv` = ArrayList()
         `size$iv$iv` = `$this$readList$iv`.readInt()
         var54 = 0

         for (var63 in `size$iv$iv`..var54) {
            `collection$iv$iv`.add(DebugPointData.Companion.readUpdateData(dis))
         }

         this.updateMap = MapsKt.toMap(`collection$iv$iv` as java.util.List)
      } catch (var25: java.lang.Throwable) {
         var4 = var25
         throw var25
      } finally {
         CloseableKt.closeFinally(var27, var4)
      }
   }
```

### `public open fun onMessage(message: RadarDataUpdateMessage, ctx: MessageContext): IMessage? {`  (行 201-254, 54行)
```kotlin
      public open fun onMessage(message: RadarDataUpdateMessage, ctx: MessageContext): IMessage? {
         val radarData: ClientEntityRadarAccess = ModAegisSystem.Companion.getProxy().getRadarData()
         if (!ModAegisSystem.Companion.getProxy()
            .dateInit) {
            val var14: IMessageHandler = this
            Logger.error(StringBuilder().append(Reflection.getOrCreateKotlinClass(RadarDataUpdateMessage.class).getSimpleName()).append(": ").append("ASM is not initialized").toString())
            return null as IMessage
         } else {
            RadarDataUpdateMessage.access$getLogger$cp().trace(StringBuilder().append("on Message: ").append(message).toString())
            var id: java.util.Iterator = RadarDataUpdateMessage.access$getAddEntityList$p(message).iterator()

            while (id.hasNext()) {
               radarData.addRadarEntity(id.next() as ClientRadarEntityData)
            }

            id = RadarDataUpdateMessage.access$getAddEntityList$p(message).iterator()

            while (id.hasNext()) {
               val var27: ClientRadarEntityData = id.next() as ClientRadarEntityData
               var27.update(var27)
            }

            var var16: java.util.Iterator = RadarDataUpdateMessage.access$getUpEntityList$p(message).iterator()

            while (var16.hasNext()) {
               val var11: ClientRadarEntityData = var16.next() as ClientRadarEntityData
               val var10000: ClientRadarEntityData = radarData.getEntityDataFromTrack(var11.getTrNo())
               if (var10000 != null) {
                  var10000.update(var11)
               }
            }

            var16 = RadarDataUpdateMessage.access$getDelEntityList$p(message).iterator()

            while (var16.hasNext()) {
               radarData.lostRadarEntityByTrack(var16.next() as java.lang.Number.intValue())
            }

            var16 = RadarDataUpdateMessage.access$getUpdateMap$p(message).entrySet().iterator()

            while (var16.hasNext()) {
               val var13: Entry = var16.next() as Entry
               val var22: java.lang.String = var13.getKey() as java.lang.String
               val var26: DebugPointData = var13.getValue() as DebugPointData
               if (var26 == null) {
                  radarData.removeDebugPoint(var22)
               } else {
                  radarData.setDebugPoint(var22, var26.getPos(), var26.getName())
               }
            }

            return null
         }
      }
```

## 简单方法（2个，getter/setter/短方法，折叠）
- `public override fun toString(): String {` (行143)
- `public constructor(addMEL: List<ClientRadarEntityData>, UpMEL: List<ClientRadarEntityData>, delMEL: List<Int>, updateMap: Map<String, DebugPointData?>) : Intrinsics.checkParameterIsNotNull(` (行187)
