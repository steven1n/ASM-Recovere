# 精读材料: TileHitBox
> 源文件: asm/block/hitBox/TileHitBox.kt  总行数: 305

## 类声明
```
public class TileHitBox : CustomTileEntity, ICableConnectableTile {
private final var _centerBlock: Block?

public final var coreBlockPosNullable: Vec3I?
internal set

private final var _centerTile: TileEntity?

```

## 算法密集方法（7个，建议逐行精读）

### `public open get() {`  (行 34-49, 16行)
```kotlin
      public open get() {
         var var10000: TileEntity = this.getCenterTile()
         if (var10000 !is ICableConnectableTile) {
            var10000 = null
         }

         val var1: ICableConnectableTile = var10000 as ICableConnectableTile
         if (var10000 as ICableConnectableTile != null) {
            val var2: CableConnectableInfo = var1.getInfo()
            if (var2 != null) {
               return var2
            }
         }

         return CableConnectableInfo(SetsKt.emptySet())
      }
```

### `public open fun getRenderBoundingBox(): AxisAlignedBB {`  (行 86-100, 15行)
```kotlin
   public open fun getRenderBoundingBox(): AxisAlignedBB {
      val var10000: TileEntity = this.getCenterTile()
      if (var10000 != null) {
         val var1: AxisAlignedBB = var10000.getRenderBoundingBox()
         if (var1 != null) {
            return var1
         }
      }

      val var2: AxisAlignedBB = this.getCenterBlock().func_149633_g(this.field_145850_b, this.getCoreBlockPos()
            .x, this.getCoreBlockPos()
            .y, this.getCoreBlockPos()
            .z)
      return var2
   }
```

### `public final get() {`  (行 103-126, 24行)
```kotlin
      public final get() {
         if (this._centerTile != null) {
            if (this._centerTile == null) {
               Intrinsics.throwNpe()
            }

            if (!this._centerTile.func_145837_r()) {
               return this._centerTile
            }
         }

         val var10001: World = this.field_145850_b
         val var1: IBlockAccess = var10001 as IBlockAccess
         if (this.coreBlockPosNullable == null) {
            return null
         } else {
            this._centerTile = KotlinUtil.getTileEntity(var1, this.coreBlockPosNullable)
            if (this._centerTile is TileHitBox) {
               this._centerTile = null as TileEntity
            }

            return this._centerTile
         }
      }
```

### `public final get() {`  (行 130-152, 23行)
```kotlin
      public final get() {
         run label26@{
            if (this._centerBlock != null) {
               if (this._centerBlock == null) {
                  Intrinsics.throwNpe()
               }

               if (this._centerBlock.func_149688_o()
                  != Material.field_151579_a) {
                  return@label26
               }
            }

            val var10001: World = this.field_145850_b
            this._centerBlock = KotlinUtil.getBlock(var10001 as IBlockAccess, this.getCoreBlockPos())
         }

         if (this._centerBlock == null) {
            Intrinsics.throwNpe()
         }

         return this._centerBlock
      }
```

### `private final get() {`  (行 156-175, 20行)
```kotlin
      private final get() {
         if (this.coreBlockPosNullable == null) {
            return null
         } else {
            if (this._centerBlock != null) {
               if (this._centerBlock == null) {
                  Intrinsics.throwNpe()
               }

               if (this._centerBlock.func_149688_o()
                  != Material.field_151579_a) {
                  return this._centerBlock
               }
            }

            val var10001: World = this.field_145850_b
            this._centerBlock = KotlinUtil.getBlock(var10001 as IBlockAccess, this.getCoreBlockPos())
            return this._centerBlock
         }
      }
```

### `public fun getCollisionBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB? {`  (行 240-255, 16行)
```kotlin
   public fun getCollisionBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB? {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         return if (var10000 != null)
            var10000.func_149668_a(this.field_145850_b, this.getCoreBlockPos()
                  .x, this.getCoreBlockPos()
                  .y, this.getCoreBlockPos()
                  .z)
            else
            null
         }
   }
```

### `public fun getSelectedBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB {`  (行 258-278, 21行)
```kotlin
   public fun getSelectedBoundingBoxFromPool(inWorld: World, x: Int, y: Int, z: Int): AxisAlignedBB {
      if (!Intrinsics.areEqual(this.field_145850_b, inWorld)) {
         throw IllegalArgumentException(
            "the world must be this TE's worldObj".toString()
         ) as java.lang.Throwable
      } else {
         val var10000: Block = this.centerBlockNullable
         if (var10000 != null) {
            val var10: AxisAlignedBB = var10000.func_149633_g(this.field_145850_b, this.getCoreBlockPos()
                  .x, this.getCoreBlockPos()
                  .y, this.getCoreBlockPos()
                  .z)
            if (var10 != null) {
               return var10
            }
         }

         val var11: AxisAlignedBB = AxisAlignedBB.func_72330_a(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)
         return var11
      }
   }
```

## 简单方法（11个，getter/setter/短方法，折叠）
- `public override fun getCableExtendedLong(side: EnumFacing): Double {` (行52)
- `public final get() {` (行65)
- `public final set(value) {` (行75)
- `internal fun _setHitBoxSetting(coreBlockPos: Vec3I, block: Block) {` (行80)
- `public open fun shouldRenderInPass(pass: Int): Boolean {` (行178)
- `fun func_145839_a(par1NBTTagCompound: NBTTagCompound) {` (行182)
- `fun func_145841_b(par1NBTTagCompound: NBTTagCompound) {` (行191)
- `fun func_145844_m(): Packet {` (行201)
- `public open fun onDataPacket(net: NetworkManager?, pkt: S35PacketUpdateTileEntity?) {` (行207)
- `public fun setBlockBoundsBasedOnState(world: IBlockAccess) {` (行280)
- `public fun getItem(inWorld: World): Item? {` (行291)
