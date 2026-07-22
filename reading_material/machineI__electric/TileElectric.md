# 精读材料: TileElectric
> 源文件: asm/machineI/electric/TileElectric.kt  总行数: 154

## 类声明
```
public class TileElectric : CustomTileEntity, ISeat {
private final var checkWCS: Int

public final var tileUYK43CD: TileUYK43_CD?
private set

private final var isRemote: Boolean

```

## 算法密集方法（3个，建议逐行精读）

### `public open set(seat) {`  (行 26-40, 15行)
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

### `override fun func_145845_h() {`  (行 43-112, 70行)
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
               val var4: EntitySeat = this.getSeat()
               if (var4 == null) {
                  Intrinsics.throwNpe()
               }

               var4.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 + 1.2)
               break
            }
            1 -> {
               val var3: EntitySeat = this.getSeat()
               if (var3 == null) {
                  Intrinsics.throwNpe()
               }

               var3.func_70107_b((double)this.field_145851_c + 0.5 - 1.2, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
               break
            }
            2 -> {
               val var2: EntitySeat = this.getSeat()
               if (var2 == null) {
                  Intrinsics.throwNpe()
               }

               var2.func_70107_b((double)this.field_145851_c + 0.5, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5 - 1.2)
               break
            }
            3 -> {
               val var10000: EntitySeat = this.getSeat()
               if (var10000 == null) {
                  Intrinsics.throwNpe()
               }

               var10000.func_70107_b((double)this.field_145851_c + 0.5 + 1.2, (double)this.field_145848_d - 0.25, (double)this.field_145849_e + 0.5)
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

      val bCheck: Int = TickEventManager.INSTANCE.getBCheck(this.isRemote)
      if (TickEventManager.INSTANCE.canBCheck(this.isRemote)
         && bCheck > 0
         && this.checkWCS != 0
         && this.checkWCS < bCheck) {
         this.checkWCS = 0
         this.tileUYK43CD = null as TileUYK43_CD
      }
   }
```

### `public override fun setSeat(id: Int, seat: EntitySeat) {`  (行 138-152, 15行)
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

## 简单方法（4个，getter/setter/短方法，折叠）
- `public fun setWCSData(theWorld: World, check: Int, tileSC: TileUYK43_CD) {` (行114)
- `public open fun getRenderBoundingBox(): AxisAlignedBB {` (行121)
- `public open get() {` (行127)
- `public open get() {` (行133)
