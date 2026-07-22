# 精读材料: TileUYQ21
> 源文件: asm/machineI/uyq21/TileUYQ21.kt  总行数: 405

## 类声明
```
public class TileUYQ21 : CustomTileEntity, IPower, RadarViewer, ISeat, ICableUpdateTile {
public open var power: Boolean
internal final set

private final var init: Boolean = true

public open var viewRadarScale: Int = 6000
internal final set
```

## 算法密集方法（8个，建议逐行精读）

### `public open set(seat) {`  (行 53-67, 15行)
```kotlin
      public open set(seat) {
         if (this.getSeat()
               != null
            && this.getSeat()
               != seat) {
            val var10000: EntitySeat = this.getSeat()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var10000.func_70106_y()
         }

         this.seat = seat
      }
```

### `public open get() {`  (行 71-128, 58行)
```kotlin
      public open get() {
         val var10000: UYQ21Mode = this.getMode()
         var var10: TileUYK43_CD
         if (var10000 == null) {
            val var1: TileUYK43_ADS = this.adsPort.getOtherPeer() as TileUYK43_ADS
            if (var1 != null) {
               val var2: SlavePort = var1.getCdPort()
               if (var2 != null) {
                  val var3: TileUYK43_CD = var2.getOtherPeer() as TileUYK43_CD
                  if (var3 != null) {
                     return var3
                  }
               }
            }

            val var4: TileUYK43_WCS = this.wcsPort.getOtherPeer() as TileUYK43_WCS
            if (var4 != null) {
               val var5: MasterPort = var4.getCdPort()
               if (var5 != null) {
                  return var5.getOtherPeer() as TileUYK43_CD
               }
            }

            var10 = null
         } else {
            when (TileUYQ21$WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
               1 -> {
                  val var8: TileUYK43_ADS = this.adsPort.getOtherPeer() as TileUYK43_ADS
                  if (var8 != null) {
                     val var9: SlavePort = var8.getCdPort()
                     if (var9 != null) {
                        var10 = var9.getOtherPeer() as TileUYK43_CD
                        break
                     }
                  }

                  var10 = null
                  break
               }
               2 -> {
                  val var6: TileUYK43_WCS = this.wcsPort.getOtherPeer() as TileUYK43_WCS
                  if (var6 != null) {
                     val var7: MasterPort = var6.getCdPort()
                     if (var7 != null) {
                        var10 = var7.getOtherPeer() as TileUYK43_CD
                        break
                     }
                  }

                  var10 = null
                  break
               }
               else -> throw NoWhenBranchMatchedException()
            }
         }

         return var10
      }
```

### `public open get() {`  (行 132-147, 16行)
```kotlin
      public open get() {
         val var1: Boolean
         if (this.getTileCD()
            != null) {
            val var10000: TileUYK43_CD = this.getTileCD()
            if (var10000 == null) {
               Intrinsics.throwNpe()
            }

            var1 = var10000.getRadarEnabled()
         } else {
            var1 = false
         }

         return var1
      }
```

### `public final set(value) {`  (行 155-178, 24行)
```kotlin
      public final set(value) {
         this._mode = value
         if (value == null) {
            this.adsPort.setAccept(true)
            this.wcsPort.setAccept(true)
         } else {
            when (TileUYQ21$WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
               1 -> {
                  this.adsPort.setAccept(true)
                  this.wcsPort.setAccept(false)
               }
               2 -> {
                  this.adsPort.setAccept(false)
                  this.wcsPort.setAccept(true)
               }
               else -> {}
            }
         }

         TickEventManager.INSTANCE.setUpdate()
         if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_147471_g(this.field_145851_c, this.field_145848_d, this.field_145849_e)
         }
      }
```

### `override fun func_145845_h() {`  (行 210-278, 69行)
```kotlin
   override fun func_145845_h() {
      super.func_145845_h()
      if (this.getSeat()
            == null
         && !this.field_145850_b.field_72995_K) {
         val var10003: World = this.field_145850_b
this.setSeat(EntitySeat(var10003, this))
         when (this.func_145832_p()) {
            0 -> {
               val var3: EntitySeat = this.getSeat()
               if (var3 == null) {
                  Intrinsics.throwNpe()
               }

               var3.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 + 0.8)
               break
            }
            1 -> {
               val var2: EntitySeat = this.getSeat()
               if (var2 == null) {
                  Intrinsics.throwNpe()
               }

               var2.func_70107_b((double)this.field_145851_c + 0.5 - 0.8, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
               break
            }
            2 -> {
               val var1: EntitySeat = this.getSeat()
               if (var1 == null) {
                  Intrinsics.throwNpe()
               }

               var1.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 - 0.8)
               break
            }
            3 -> {
               val var10000: EntitySeat = this.getSeat()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.func_70107_b((double)this.field_145851_c + 0.5 + 0.8, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
            }
            else -> {}
         }

         this.field_145850_b.func_72838_d(this.getSeat())
         val var10001: PacketHandlerASM = PacketHandlerASM.INSTANCE
         val var10002: MSetSeat = MSetSeat
         val var10004: ISeat = this
         val var10005: EntitySeat = this.getSeat()
         if (var10005 == null) {
            Intrinsics.throwNpe()
         }

         var10002./* $VF: Unable to resugar constructor */<init>(
            var10004, var10005.func_145782_y()
         )
         this.sendToLoadingPlayers(var10001, var10002)
      }

      if (this.init) {
         if (this.field_145850_b.field_72995_K) {
            PacketHandlerASM.sendPacketServer(RPowerMessage(this))
         }

         this.init = false
      }
   }
```

### `public override fun setSeat(id: Int, seat: EntitySeat) {`  (行 309-323, 15行)
```kotlin
   public override fun setSeat(id: Int, seat: EntitySeat) {
      if (this.getSeat()
            != null
         && this.getSeat()
            != seat) {
         val var10000: EntitySeat = this.getSeat()
         if (var10000 == null) {
            Intrinsics.throwNpe()
         }

         var10000.func_70106_y()
      }

      this.setSeat(seat)
   }
```

### `public override fun doSomethingPhase() {`  (行 357-375, 19行)
```kotlin
   public override fun doSomethingPhase() {
      DefaultImpls.doSomethingPhase(this)
      val var10000: UYQ21Mode = this.getMode()
      if (var10000 != null) {
         when (TileUYQ21$WhenMappings.$EnumSwitchMapping$2[var10000.ordinal()]) {
            1 -> {
               if (!this.adsPort.getHasConnection()) {
                  this.setMode(null as UYQ21Mode)
               }
            }
            2 -> {
               if (!this.wcsPort.getHasConnection()) {
                  this.setMode(null as UYQ21Mode)
               }
            }
            else -> {}
         }
      }
   }
```

### `public fun setModeWithConnecting(): Boolean {`  (行 377-391, 15行)
```kotlin
   public fun setModeWithConnecting(): Boolean {
      if (this.adsPort.getHasConnection()) {
         if (this.wcsPort.getHasConnection()) {
            return false
         } else {
            this.setMode(UYQ21Mode.Missile)
            return true
         }
      } else if (this.wcsPort.getHasConnection()) {
         this.setMode(UYQ21Mode.Gun)
         return true
      } else {
         return false
      }
   }
```

## 简单方法（16个，getter/setter/短方法，折叠）
- `public final get() {` (行151)
- `public open get() {` (行182)
- `public override fun initEntity() {` (行187)
- `fun func_145843_s() {` (行192)
- `fun func_145834_a(p_145834_1_: World) {` (行197)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行281)
- `public open get() {` (行287)
- `public open get() {` (行298)
- `public open get() {` (行304)
- `fun func_145839_a(nbt: NBTTagCompound) {` (行325)
- `fun func_145841_b(nbt: NBTTagCompound) {` (行336)
- `public open fun getDescriptionPacket(): S35PacketUpdateTileEntity {` (行343)
- `public open fun onDataPacket(net: NetworkManager, pkt: S35PacketUpdateTileEntity) {` (行353)
- `override fun getViewCenterX(): Double {` (行393)
- `override fun getViewCenterZ(): Double {` (行397)
- `override fun getCableExtendedLong(side: EnumFacing): Double {` (行401)
