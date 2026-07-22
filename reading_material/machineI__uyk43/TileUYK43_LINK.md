# 精读材料: TileUYK43_LINK
> 源文件: asm/machineI/uyk43/TileUYK43_LINK.kt  总行数: 136

## 类声明
```
public class TileUYK43_LINK : TileUYK43(UYK43Type.LINK), ICableUpdateTile {
public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray, SignalKind.White))
public open val portContainer: PortsContainer = PortsContainer()
public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_LINK> = ConnectionKt.SlavePort(this)
public final val uyk44Port: SlavePort<TileUYK44DataLINK11, TileUYK43_LINK> = ConnectionKt.SlavePort(this)
@JvmStatic
private SignalKind signalWithUyk41Cd = SignalKind.Gray;
@JvmStatic
```

## 算法密集方法（1个，建议逐行精读）

### `public class TileUYK43_LINK : TileUYK43(UYK43Type.LINK), ICableUpdateTile {`  (行 20-135, 116行)
```kotlin
public class TileUYK43_LINK : TileUYK43(UYK43Type.LINK), ICableUpdateTile {
   public open val info: CableConnectableInfo = CableConnectableInfo(SetsKt.setOf(SignalKind.Gray, SignalKind.White))
   public open val portContainer: PortsContainer = PortsContainer()
   public final val cdPort: SlavePort<TileUYK43_CD, TileUYK43_LINK> = ConnectionKt.SlavePort(this)
   public final val uyk44Port: SlavePort<TileUYK44DataLINK11, TileUYK43_LINK> = ConnectionKt.SlavePort(this)
   @JvmStatic
   private SignalKind signalWithUyk41Cd = SignalKind.Gray;
   @JvmStatic
   public TileUYK43_LINK.Companion Companion = TileUYK43_LINK.Companion(null);

   private final val tileCD: TileUYK43_CD?
      private final get() {
         return this.cdPort.getOtherPeer() as TileUYK43_CD
      }


   public final val tileUSC42: TileUSC42?
      public final get() {
         val var10000: TileUYK44DataLINK11 = this.uyk44Port.getOtherPeer() as TileUYK44DataLINK11
         if (var10000 != null) {
            val var1: SlavePort = var10000.getUsc42Port()
            if (var1 != null) {
               return var1.getOtherPeer() as TileUSC42
            }
         }

         return null
      }


   public final val usc42Enabled: Boolean
      public final get() {
         val var10000: TileUSC42 = this.getTileUSC42()
         return var10000 != null && var10000.getPower()
      }


   public fun getLink11Mode(): Link11Mode {
      if (this.tileCD != null) {
         val var10000: TileUYK43_CD = this.tileCD
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return var10000.getLink11mode()
      } else {
         return Link11Mode.NotConnect
      }
   }

   public fun getLink11Channel(): Int? {
      if (this.tileCD != null) {
         val var10000: TileUYK43_CD = this.tileCD
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         return Integer.valueOf(var10000.getLink11ChannelNum())
      } else {
         throw IllegalStateException(
            "tileCD == null TileUYK43_LINK getLink11Channel()".toString()
         ) as java.lang.Throwable
      }
   }

   public fun isConnectToCD(): Boolean {
      return this.tileCD != null
   }

   public fun setLink11Setting(mode: Link11Mode, num: Int) {
      if (this.tileCD == null) {
         throw IllegalStateException(
            "tileCD == null TileUYK43_LINK setLink11Setting()".toString()
         ) as java.lang.Throwable
      } else {
         if (mode != Link11Mode.Single && !this.getUsc42Enabled()) {
            ToastAlert.INSTANCE.addToast(TemplateToasts.ToastUSC42isNotConnected)
         } else {
            var var10000: TileUYK43_CD = this.tileCD
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            DefaultImpls.setLink11SettingWithChannelProcess$default(var10000, mode, num, null, false, 12, null)
            if (this.field_145850_b.field_72995_K) {
               val `this_$iv`: SetLink11SettingMessage.Companion = SetLink11SettingMessage.Companion
               var10000 = this.tileCD
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               PacketHandlerASM.sendPacketServer(SetLink11SettingMessage(var10000 as ILink11Member, mode, num, 1))
            }
         }
      }
   }

   public override fun initEntity() {
      TickEventManager.INSTANCE.registerCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdate()
   }

   fun func_145843_s() {
      TickEventManager.INSTANCE.unRegisterCableTickUpdate(this)
      TickEventManager.INSTANCE.setUpdateAuto(this.field_145850_b.field_72995_K)
      super.func_145843_s()
   }

   override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
   }

   public companion object {
      public final val signalWithUyk41Cd: SignalKind
   }
}
```

## 简单方法（0个，getter/setter/短方法，折叠）
